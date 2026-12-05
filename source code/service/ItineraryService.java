
package travelplanner.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import travelplanner.model.Trip;
import travelplanner.model.Visit;

public final class ItineraryService {

    public Trip createTrip(String id, String name,
                           LocalDate start, LocalDate end) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID tidak boleh kosong.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama perjalanan tidak boleh kosong.");
        }

        Objects.requireNonNull(start, "Tanggal mulai harus diisi.");
        Objects.requireNonNull(end, "Tanggal selesai harus diisi.");

        if (end.isBefore(start)) {
            throw new IllegalArgumentException(
                    "Tanggal selesai tidak boleh sebelum tanggal mulai."
            );
        }

        return new Trip(id, name.trim(), start, end, List.of());
    }

    public Trip addVisit(Trip trip, Visit visit) {

        Objects.requireNonNull(trip, "Trip tidak boleh null.");
        Objects.requireNonNull(visit, "Visit tidak boleh null.");

        if (visit.date() == null || visit.start() == null
                || visit.end() == null || visit.destination() == null) {
            throw new IllegalArgumentException("Data kunjungan belum lengkap.");
        }

        if (visit.date().isBefore(trip.start())
                || visit.date().isAfter(trip.end())) {
            throw new IllegalArgumentException(
                    "Tanggal kunjungan harus berada dalam rentang perjalanan."
            );
        }

        if (!visit.start().isBefore(visit.end())) {
            throw new IllegalArgumentException(
                    "Jam mulai harus lebih awal dari jam selesai."
            );
        }

        List<Visit> updatedVisits = new ArrayList<>(trip.visits());

        for (Visit existing : updatedVisits) {
            if (existing.date().equals(visit.date())) {

                boolean overlap =
                        existing.start().isBefore(visit.end())
                        && visit.start().isBefore(existing.end());

                if (overlap) {
                    throw new IllegalArgumentException(
                            "Jadwal kunjungan bertabrakan."
                    );
                }
            }
        }

        updatedVisits.add(visit);

        updatedVisits.sort(
                Comparator.comparing(Visit::date)
                        .thenComparing(Visit::start)
        );

        return new Trip(
                trip.id(),
                trip.name(),
                trip.start(),
                trip.end(),
                updatedVisits
        );
    }

    public Trip removeVisit(Trip trip, int index) {

        Objects.requireNonNull(trip, "Trip tidak boleh null.");

        List<Visit> updatedVisits = new ArrayList<>(trip.visits());

        if (index < 0 || index >= updatedVisits.size()) {
            throw new IllegalArgumentException(
                    "Indeks kunjungan tidak valid."
            );
        }

        updatedVisits.remove(index);

        return new Trip(
                trip.id(),
                trip.name(),
                trip.start(),
                trip.end(),
                updatedVisits
        );
    }
}

