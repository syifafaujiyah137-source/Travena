package travelplanner.model;

public abstract class Expense {
    private final String label;

    protected Expense(String label) {
        this.label = label;
    }

    public final String label() {
        return label;
    }

    public abstract long totalIdr();
}

