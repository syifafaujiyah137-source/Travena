package travelplanner.model;

public final class UnitExpense extends Expense {
    private final long priceIdr;
    private final int quantity;

    public UnitExpense(String label, long priceIdr, int quantity) {
        super(label);
        this.priceIdr = priceIdr;
        this.quantity = quantity;
    }

    @Override
    public long totalIdr() {
        return Math.multiplyExact(priceIdr, quantity);
    }
}
