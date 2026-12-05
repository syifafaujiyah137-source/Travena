
package travelplanner.ui;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;

import travelplanner.model.Destination;
import travelplanner.model.Preference;
import travelplanner.model.Visit;
import travelplanner.service.RecommendationService;

public final class RecommendationPanel extends JPanel {

    private final JComboBox<Destination.Category> category =
            new JComboBox<>(Destination.Category.values());

    private final JTextField maxTicket = new JTextField("50000", 8);

    private final JComboBox<String> disrupted = new JComboBox<>();

    private final javax.swing.table.DefaultTableModel rows =
            Ui.model("ID", "Destinasi", "Wilayah", "Kategori", "Tiket (Rp)");

    private final RecommendationService service =
            new RecommendationService();

    private final TripSession session;
    private final List<Destination> catalog;

    private final JLabel status = new JLabel("Pilih kategori dan batas tiket.");

    public RecommendationPanel(
            TripSession session,
            List<Destination> catalog) {

        super(new BorderLayout());

        this.session = session;
        this.catalog = catalog;

        for (Destination entry : catalog) {
            rows.addRow(new Object[]{
                    entry.id(),
                    entry.name(),
                    entry.region(),
                    entry.category(),
                    entry.ticketIdr()
            });
        }

        JButton recommendButton = new JButton("Rekomendasikan");
        JButton alternativeButton = new JButton("Cari Alternatif");

        recommendButton.addActionListener(event -> recommend());
        alternativeButton.addActionListener(event -> findAlternatives());

        JPanel controls = Ui.form(
                "Kategori", category,
                "Batas tiket (Rp)", maxTicket,
                recommendButton,
                "Kunjungan terganggu", disrupted,
                alternativeButton,
                status
        );

        add(Ui.page(
                "Katalog Demo dan Alternatif Destinasi",
                controls,
                new JTable(rows)
        ));

        refreshVisits();
        session.onChange(event -> refreshVisits());
    }

    private Preference getPreference() {
        Destination.Category selectedCategory =
                (Destination.Category) category.getSelectedItem();

        long maximumTicket;

        try {
            maximumTicket = Long.parseLong(maxTicket.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Batas tiket harus berupa angka."
            );
        }

        if (maximumTicket < 0) {
            throw new IllegalArgumentException(
                    "Batas tiket tidak boleh negatif."
            );
        }

        return new Preference(selectedCategory, maximumTicket);
    }

    private void recommend() {
        try {
            Preference preference = getPreference();

            List<Destination> results = service.recommend(
                    catalog,
                    preference
            );

            showResults(results, "Hasil rekomendasi");

        } catch (RuntimeException e) {
            showError(e.getMessage());
        }
    }

    private void findAlternatives() {
        try {
            int selectedIndex = disrupted.getSelectedIndex();

            if (selectedIndex < 0) {
                throw new IllegalArgumentException(
                        "Pilih kunjungan yang ingin diganti terlebih dahulu."
                );
            }

            Visit selectedVisit =
                    session.current().visits().get(selectedIndex);

            Preference preference = getPreference();

            List<Destination> results = service.alternatives(
                    catalog,
                    session.current(),
                    selectedVisit,
                    preference
            );

            showResults(results, "Hasil destinasi alternatif");

        } catch (RuntimeException e) {
            showError(e.getMessage());
        }
    }

    private void showResults(
            List<Destination> results,
            String message) {

        rows.setRowCount(0);

        for (Destination entry : results) {
            rows.addRow(new Object[]{
                    entry.id(),
                    entry.name(),
                    entry.region(),
                    entry.category(),
                    entry.ticketIdr()
            });
        }

        if (results.isEmpty()) {
            status.setText("Tidak ada destinasi yang sesuai.");
        } else {
            status.setText(message + ": " + results.size() + " destinasi ditemukan.");
        }
    }

    private void refreshVisits() {
        disrupted.removeAllItems();

        for (Visit visit : session.current().visits()) {
            disrupted.addItem(
                    visit.date() + " " + visit.start()
                    + " · " + visit.destination().name()
            );
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
        );
    }
}

