package travelplanner.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record Visit(Destination destination, LocalDate date, LocalTime start, LocalTime end) {}

