
package travelplanner.service;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import travelplanner.model.Destination;
import travelplanner.model.Preference;
import travelplanner.model.Trip;
import travelplanner.model.Visit;

public final class RecommendationService {

    public List<Destination> recommend(
            List<Destination> catalog,
            Preference preference) {

        Objects.requireNonNull(catalog, "Katalog destinasi tidak boleh kosong.");
        Objects.requireNonNull(preference, "Preferensi tidak boleh kosong.");

        if (preference.category() == null) {
            throw new IllegalArgumentException("Kategori harus dipilih.");
        }

        if (preference.maxTicketIdr() < 0) {
            throw new IllegalArgumentException("Batas tiket tidak boleh negatif.");
        }

        return catalog.stream()
                .filter(Objects::nonNull)
                .filter(item -> item.category() == preference.category())
                .filter(item -> item.ticketIdr() >= 0)
                .filter(item -> item.ticketIdr() <= preference.maxTicketIdr())
                .sorted(
                        Comparator.comparingLong(Destination::ticketIdr)
                                .thenComparing(Destination::name)
                )
                .toList();
    }

    public List<Destination> alternatives(
            List<Destination> catalog,
            Trip trip,
            Visit disrupted,
            Preference preference) {

        Objects.requireNonNull(catalog, "Katalog destinasi tidak boleh kosong.");
        Objects.requireNonNull(trip, "Trip tidak boleh kosong.");
        Objects.requireNonNull(disrupted, "Kunjungan terganggu harus dipilih.");
        Objects.requireNonNull(preference, "Preferensi tidak boleh kosong.");

        if (preference.category() == null) {
            throw new IllegalArgumentException("Kategori harus dipilih.");
        }

        if (preference.maxTicketIdr() < 0) {
            throw new IllegalArgumentException("Batas tiket tidak boleh negatif.");
        }

        Set<String> usedDestinationIds = new HashSet<>();

        for (Visit visit : trip.visits()) {
            usedDestinationIds.add(visit.destination().id());
        }

        return catalog.stream()
                .filter(Objects::nonNull)
                .filter(item -> !usedDestinationIds.contains(item.id()))
                .filter(item -> item.category() == preference.category())
                .filter(item -> item.ticketIdr() >= 0)
                .filter(item -> item.ticketIdr() <= preference.maxTicketIdr())
                .sorted(
                        Comparator.comparingLong(Destination::ticketIdr)
                                .thenComparing(Destination::name)
                )
                .toList();
    }
}

