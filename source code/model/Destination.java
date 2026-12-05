package travelplanner.model;

public record Destination(String id, String name, String region, Category category, long ticketIdr) {
    public enum Category { ALAM, BUDAYA, KULINER }
}

