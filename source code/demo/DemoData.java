package travelplanner.demo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import travelplanner.model.Destination;
import travelplanner.model.Trip;
import travelplanner.model.Visit;

public final class DemoData {
    private DemoData() {}

    public static List<Destination> catalog() {
        return List.of(
            new Destination("D01", "Taman Hutan Kota", "Bandung", Destination.Category.ALAM, 25000),
            new Destination("D02", "Kebun Raya Contoh", "Bandung", Destination.Category.ALAM, 40000),
            new Destination("D03", "Galeri Kota", "Bandung", Destination.Category.BUDAYA, 30000),
            new Destination("D04", "Pasar Kuliner", "Bandung", Destination.Category.KULINER, 0),
            new Destination("D05", "Bukit Panorama", "Bandung", Destination.Category.ALAM, 60000)
        );
    }

    public static Trip trip() {
        LocalDate day = LocalDate.of(2026, 12, 12);
        List<Destination> catalog = catalog();
        return new Trip("TR01", "Akhir Pekan Bandung", day, day.plusDays(1), List.of(
            new Visit(catalog.get(0), day, LocalTime.of(8, 0), LocalTime.of(10, 0)),
            new Visit(catalog.get(2), day, LocalTime.of(11, 0), LocalTime.of(12, 0))
        ));
    }
}

