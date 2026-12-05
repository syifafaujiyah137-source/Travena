
package travelplanner.model;

import java.time.LocalDate;
import java.util.List;

public record Trip(String id, String name, LocalDate start, LocalDate end, List<Visit> visits) {
    public Trip {
        visits = List.copyOf(visits);
    }
}
