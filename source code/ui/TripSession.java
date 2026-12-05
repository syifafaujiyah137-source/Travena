package travelplanner.ui;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Objects;
import travelplanner.model.Trip;

public final class TripSession {
    private final PropertyChangeSupport changes = new PropertyChangeSupport(this);
    private Trip current;

    public TripSession(Trip initial) {
        current = Objects.requireNonNull(initial);
    }

    public Trip current() {
        return current;
    }

    public void replace(Trip updated) {
        Trip previous = current;
        current = Objects.requireNonNull(updated);
        changes.firePropertyChange("trip", previous, current);
    }

    public void onChange(PropertyChangeListener listener) {
        changes.addPropertyChangeListener("trip", listener);
    }
}

