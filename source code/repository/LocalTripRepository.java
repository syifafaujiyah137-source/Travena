
package travelplanner.repository;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import travelplanner.model.Destination;
import travelplanner.model.Trip;
import travelplanner.model.Visit;

public final class LocalTripRepository implements TripRepository {

    private final Path directory;

    public LocalTripRepository(Path directory) {
        this.directory = directory;
    }

    @Override
    public void save(Trip trip) throws IOException {

        if (trip == null) {
            throw new IllegalArgumentException("Trip tidak boleh null.");
        }

        validateId(trip.id());

        if (trip.name() == null || trip.name().isBlank()
                || trip.start() == null || trip.end() == null
                || trip.end().isBefore(trip.start())
                || trip.visits() == null) {
            throw new IllegalArgumentException("Data trip tidak valid.");
        }

        Properties data = new Properties();

        data.setProperty("format", "1");
        data.setProperty("trip.id", trip.id());
        data.setProperty("trip.name", trip.name());
        data.setProperty("trip.start", trip.start().toString());
        data.setProperty("trip.end", trip.end().toString());
        data.setProperty("visit.count", String.valueOf(trip.visits().size()));

        for (int i = 0; i < trip.visits().size(); i++) {

            Visit visit = trip.visits().get(i);
            Destination destination = visit.destination();

            if (destination == null || visit.date() == null
                    || visit.start() == null || visit.end() == null
                    || !visit.start().isBefore(visit.end())
                    || visit.date().isBefore(trip.start())
                    || visit.date().isAfter(trip.end())) {
                throw new IllegalArgumentException(
                        "Data kunjungan tidak valid."
                );
            }

            String prefix = "visit." + i + ".";

            data.setProperty(prefix + "date", visit.date().toString());
            data.setProperty(prefix + "start", visit.start().toString());
            data.setProperty(prefix + "end", visit.end().toString());
            data.setProperty(prefix + "destination.id", destination.id());
            data.setProperty(prefix + "destination.name", destination.name());
            data.setProperty(prefix + "destination.region", destination.region());
            data.setProperty(
                    prefix + "destination.category",
                    destination.category().name()
            );
            data.setProperty(
                    prefix + "destination.ticketIdr",
                    String.valueOf(destination.ticketIdr())
            );
        }

        Files.createDirectories(directory);

        Path target = directory.resolve(trip.id() + ".properties");
        Path temporary = Files.createTempFile(directory, "trip-", ".tmp");

        try {
            try (OutputStream output = Files.newOutputStream(temporary)) {
                data.store(output, "Smart Travel Planner - Itinerary");
            }

            try {
                Files.move(
                        temporary,
                        target,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING
                );
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(
                        temporary,
                        target,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    @Override
    public Optional<Trip> find(String id) throws IOException {

        validateId(id);

        Path file = directory.resolve(id + ".properties");

        if (!Files.exists(file)) {
            return Optional.empty();
        }

        try {
            Properties data = new Properties();

            try (InputStream input = Files.newInputStream(file)) {
                data.load(input);
            }

            if (!"1".equals(required(data, "format"))) {
                throw new IOException("Versi format file tidak didukung.");
            }

            String savedId = required(data, "trip.id");

            if (!savedId.equals(id)) {
                throw new IOException("ID trip dalam file tidak sesuai.");
            }

            String name = required(data, "trip.name");
            LocalDate start = LocalDate.parse(required(data, "trip.start"));
            LocalDate end = LocalDate.parse(required(data, "trip.end"));

            if (name.isBlank() || end.isBefore(start)) {
                throw new IOException("Data perjalanan tidak valid.");
            }

            int count = Integer.parseInt(required(data, "visit.count"));

            if (count < 0 || count > 10000) {
                throw new IOException("Jumlah kunjungan tidak valid.");
            }

            List<Visit> visits = new ArrayList<>();

            for (int i = 0; i < count; i++) {

                String prefix = "visit." + i + ".";

                LocalDate date = LocalDate.parse(
                        required(data, prefix + "date")
                );

                LocalTime visitStart = LocalTime.parse(
                        required(data, prefix + "start")
                );

                LocalTime visitEnd = LocalTime.parse(
                        required(data, prefix + "end")
                );

                if (date.isBefore(start) || date.isAfter(end)
                        || !visitStart.isBefore(visitEnd)) {
                    throw new IOException("Jadwal kunjungan tidak valid.");
                }

                Destination destination = new Destination(
                        required(data, prefix + "destination.id"),
                        required(data, prefix + "destination.name"),
                        required(data, prefix + "destination.region"),
                        Destination.Category.valueOf(
                                required(data, prefix + "destination.category")
                        ),
                        Long.parseLong(
                                required(data, prefix + "destination.ticketIdr")
                        )
                );

                if (destination.ticketIdr() < 0) {
                    throw new IOException("Harga tiket tidak valid.");
                }

                visits.add(new Visit(
                        destination,
                        date,
                        visitStart,
                        visitEnd
                ));
            }

            return Optional.of(
                    new Trip(id, name, start, end, visits)
            );

        } catch (IOException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new IOException("File itinerary rusak atau formatnya tidak valid.", e);
        }
    }

    private void validateId(String id) {

        if (id == null || !id.matches("[A-Za-z0-9_-]{1,40}")) {
            throw new IllegalArgumentException("Format ID trip tidak valid.");
        }
    }

    private String required(Properties data, String key) throws IOException {

        String value = data.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IOException("Data wajib tidak ditemukan: " + key);
        }

        return value;
    }
}

