package travelplanner.model;

public record BudgetSummary(long limitIdr, long totalIdr, long balanceIdr) {
    public boolean overBudget() {
        return balanceIdr < 0;
    }
}

