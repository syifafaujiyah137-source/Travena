
package travelplanner.ui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import travelplanner.model.BudgetSummary;
import travelplanner.model.Expense;
import travelplanner.model.FixedExpense;
import travelplanner.service.BudgetService;

public final class BudgetPanel extends JPanel {

    private final JTextField limit = new JTextField("750000", 10);
    private final JSpinner travelers =
            new JSpinner(new SpinnerNumberModel(2, 1, 100, 1));

    private final JTextField label = new JTextField(13);
    private final JTextField nominal = new JTextField(9);

    private final JLabel tripName = new JLabel();
    private final JLabel summary = new JLabel(
            "Total dan sisa anggaran tampil setelah perhitungan."
    );

    private final javax.swing.table.DefaultTableModel rows =
            Ui.model("Komponen biaya", "Jenis", "Estimasi (Rp)");

    private final JTable table = new JTable(rows);
    private final BudgetService budgetService = new BudgetService();

    private final List<Expense> manualExpenses = new ArrayList<>();
    private List<Expense> ticketExpenses = new ArrayList<>();

    public BudgetPanel(TripSession session) {
        super(new BorderLayout());

    currentSession = session;   

        // Biaya transport contoh
        manualExpenses.add(new FixedExpense("Transport", 150000));

        JButton calculateButton = new JButton("Hitung");
        JButton addButton = new JButton("Tambah Biaya");
        JButton removeButton = new JButton("Hapus Biaya");

        calculateButton.addActionListener(event -> calculateBudget());
        addButton.addActionListener(event -> addExpense());
        removeButton.addActionListener(event -> removeExpense());

        JPanel controls = new JPanel(new java.awt.GridLayout(0, 1));

        controls.add(Ui.form(
                tripName,
                "Limit (Rp)", limit,
                "Orang", travelers,
                calculateButton
        ));

        controls.add(Ui.form(
                "Biaya tambahan", label,
                "Rp", nominal,
                addButton,
                removeButton,
                summary
        ));

        add(Ui.page(
                "Estimasi Biaya dan Anggaran",
                controls,
                table
        ));

        tripName.setText(session.current().name());

        session.onChange(event -> {
            tripName.setText(session.current().name());
            ticketExpenses = new ArrayList<>();
            refreshTable();
            summary.setText("Itinerary berubah. Hitung ulang anggaran.");
        });

        refreshTable();
    }

    private void calculateBudget() {
        try {
            long budgetLimit = Long.parseLong(limit.getText().trim());
            int totalTravelers = (Integer) travelers.getValue();

            ticketExpenses = budgetService.estimateTickets(
                    getCurrentTrip(),
                    totalTravelers
            );

            List<Expense> allExpenses = new ArrayList<>();
            allExpenses.addAll(ticketExpenses);
            allExpenses.addAll(manualExpenses);

            BudgetSummary result = budgetService.calculate(
                    budgetLimit,
                    allExpenses
            );

            refreshTable();

            String status = result.overBudget()
                    ? "Anggaran melebihi batas!"
                    : "Anggaran masih cukup.";

            summary.setText(
                    "Total: Rp " + result.totalIdr()
                    + " | Sisa: Rp " + result.balanceIdr()
                    + " | " + status
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Limit anggaran harus berupa angka."
            );
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Perhitungan gagal: " + e.getMessage()
            );
        }
    }

    private travelplanner.model.Trip getCurrentTrip() {
        return currentSession.current();
    }

    private TripSession currentSession;

    private void addExpense() {
        try {
            String expenseLabel = label.getText().trim();
            long amount = Long.parseLong(nominal.getText().trim());

            if (expenseLabel.isEmpty()) {
                throw new IllegalArgumentException(
                        "Nama biaya tidak boleh kosong."
                );
            }

            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Nominal biaya harus lebih dari 0."
                );
            }

            manualExpenses.add(
                    new FixedExpense(expenseLabel, amount)
            );

            label.setText("");
            nominal.setText("");

            refreshTable();
            summary.setText("Biaya ditambahkan. Tekan Hitung untuk memperbarui total.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nominal biaya harus berupa angka."
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void removeExpense() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih biaya yang ingin dihapus."
            );
            return;
        }

        if (selectedRow < ticketExpenses.size()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Biaya tiket berasal dari itinerary dan tidak dapat dihapus di sini."
            );
            return;
        }

        int manualIndex = selectedRow - ticketExpenses.size();

        if (manualIndex >= 0 && manualIndex < manualExpenses.size()) {
            manualExpenses.remove(manualIndex);
            refreshTable();
            summary.setText("Biaya dihapus. Tekan Hitung untuk memperbarui total.");
        }
    }

    private void refreshTable() {
        rows.setRowCount(0);

        for (Expense expense : ticketExpenses) {
            rows.addRow(new Object[]{
                    expense.label(),
                    "Tiket",
                    expense.totalIdr()
            });
        }

        for (Expense expense : manualExpenses) {
            rows.addRow(new Object[]{
                    expense.label(),
                    "Biaya tambahan",
                    expense.totalIdr()
            });
        }
    }
}

