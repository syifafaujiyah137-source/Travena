package travelplanner.repository;

import java.io.IOException;
import java.util.Optional;
import travelplanner.model.Trip;

public interface TripRepository {
    void save(Trip trip) throws IOException;
    Optional<Trip> find(String id) throws IOException;
}

