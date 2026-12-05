
package travelplanner.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import travelplanner.model.BudgetSummary;
import travelplanner.model.Expense;
import travelplanner.model.Trip;
import travelplanner.model.Visit;
import travelplanner.model.UnitExpense;

public final class BudgetService {

    public BudgetSummary calculate(long limitIdr, List<Expense> expenses) {

        if (limitIdr < 0) {
            throw new IllegalArgumentException("Batas anggaran tidak boleh negatif.");
        }

        Objects.requireNonNull(expenses, "Daftar pengeluaran tidak boleh null.");

        long total = 0;

        for (Expense expense : expenses) {
            Objects.requireNonNull(expense, "Data pengeluaran tidak boleh null.");

            long amount = expense.totalIdr();

            if (amount < 0) {
                throw new IllegalArgumentException("Nominal pengeluaran tidak boleh negatif.");
            }

            total = Math.addExact(total, amount);
        }

        long balance = Math.subtractExact(limitIdr, total);

        return new BudgetSummary(limitIdr, total, balance);
    }

    public List<Expense> estimateTickets(Trip trip, int travelers) {

        Objects.requireNonNull(trip, "Data perjalanan tidak boleh null.");

        if (travelers <= 0) {
            throw new IllegalArgumentException("Jumlah wisatawan harus lebih dari 0.");
        }

        List<Expense> ticketExpenses = new ArrayList<>();

        for (Visit visit : trip.visits()) {

            long ticketPrice = visit.destination().ticketIdr();

            if (ticketPrice < 0) {
                throw new IllegalArgumentException("Harga tiket tidak boleh negatif.");
            }

            UnitExpense expense = new UnitExpense(
                "Tiket " + visit.destination().name(),
                ticketPrice,
                travelers
            );

            ticketExpenses.add(expense);
        }

        return List.copyOf(ticketExpenses);
    }
}

