
package travelplanner.model;

public final class FixedExpense extends Expense {
    private final long amountIdr;

    public FixedExpense(String label, long amountIdr) {
        super(label);
        this.amountIdr = amountIdr;
    }

    @Override
    public long totalIdr() {
        return amountIdr;
    }
}
