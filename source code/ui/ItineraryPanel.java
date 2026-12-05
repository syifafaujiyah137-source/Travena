
package travelplanner.ui;

import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import travelplanner.model.Destination;
import travelplanner.model.Trip;
import travelplanner.model.Visit;
import travelplanner.service.ItineraryService;
import travelplanner.repository.LocalTripRepository;

public final class ItineraryPanel extends JPanel {

    private final JTextField name = new JTextField(18);
    private final JTextField startDate = new JTextField(10);
    private final JTextField endDate = new JTextField(10);
    private final JTextField visitDate = new JTextField(10);
    private final JTextField startTime = new JTextField("08:00", 5);
    private final JTextField endTime = new JTextField("10:00", 5);

    private final JComboBox<String> destination;

    private final DefaultTableModel rows =
            Ui.model("Tanggal", "Mulai", "Selesai", "Destinasi");

    private final JTable visits = new JTable(rows);

    private final TripSession session;
    private final List<Destination> catalog;
    private final ItineraryService service = new ItineraryService();

    private final LocalTripRepository repository =
            new LocalTripRepository(Path.of("data-local"));

    public ItineraryPanel(TripSession session, List<Destination> catalog) {
        super(new BorderLayout());

        this.session = session;
        this.catalog = catalog;

        destination = new JComboBox<>(
                catalog.stream()
                        .map(Destination::name)
                        .toArray(String[]::new)
        );

        JButton createButton = new JButton("Buat Trip");
        JButton addButton = new JButton("Tambah Kunjungan");
        JButton removeButton = new JButton("Hapus Kunjungan");
        JButton saveButton = new JButton("Simpan");
        JButton openButton = new JButton("Buka Trip");

        createButton.addActionListener(event -> createTrip());
        addButton.addActionListener(event -> addVisit());
        removeButton.addActionListener(event -> removeVisit());
        saveButton.addActionListener(event -> saveTrip());
        openButton.addActionListener(event -> openTrip());

        JPanel controls = new JPanel(new java.awt.GridLayout(0, 1));

        controls.add(Ui.form(
                "Nama", name,
                "Mulai", startDate,
                "Selesai", endDate,
                createButton,
                saveButton,
                openButton
        ));

        controls.add(Ui.form(
                "Tujuan", destination,
                "Tanggal", visitDate,
                "Jam", startTime,
                endTime,
                addButton,
                removeButton
        ));

        add(Ui.page("Rencana Perjalanan", controls, visits));

        session.onChange(event -> refresh());
        refresh();
    }

    private void createTrip() {
        try {
            Trip trip = service.createTrip(
                    "TR" + System.currentTimeMillis() % 100000,
                    name.getText().trim(),
                    LocalDate.parse(startDate.getText().trim()),
                    LocalDate.parse(endDate.getText().trim())
            );

            session.replace(trip);

            JOptionPane.showMessageDialog(
                    this,
                    "Perjalanan berhasil dibuat."
            );

        } catch (DateTimeParseException e) {
            showError("Format tanggal harus yyyy-MM-dd.");
        } catch (RuntimeException e) {
            showError(e.getMessage());
        }
    }

    private void addVisit() {
        try {
            String selectedName =
                    (String) destination.getSelectedItem();

            Destination selectedDestination = catalog.stream()
                    .filter(item -> item.name().equals(selectedName))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Pilih destinasi terlebih dahulu."
                            )
                    );

            Visit visit = new Visit(
                    selectedDestination,
                    LocalDate.parse(visitDate.getText().trim()),
                    LocalTime.parse(startTime.getText().trim()),
                    LocalTime.parse(endTime.getText().trim())
            );

            Trip updated = service.addVisit(
                    session.current(),
                    visit
            );

            session.replace(updated);

            JOptionPane.showMessageDialog(
                    this,
                    "Kunjungan berhasil ditambahkan."
            );

        } catch (DateTimeParseException e) {
            showError("Format tanggal yyyy-MM-dd dan jam HH:mm.");
        } catch (RuntimeException e) {
            showError(e.getMessage());
        }
    }

    private void removeVisit() {
        int selectedRow = visits.getSelectedRow();

        if (selectedRow < 0) {
            showError("Pilih kunjungan yang ingin dihapus.");
            return;
        }

        try {
            Trip updated = service.removeVisit(
                    session.current(),
                    visits.convertRowIndexToModel(selectedRow)
            );

            session.replace(updated);

            JOptionPane.showMessageDialog(
                    this,
                    "Kunjungan berhasil dihapus."
            );

        } catch (RuntimeException e) {
            showError(e.getMessage());
        }
    }

    private void saveTrip() {
        try {
            Trip currentTrip = session.current();

            repository.save(currentTrip);

            JOptionPane.showMessageDialog(
                    this,
                    "Perjalanan berhasil disimpan.\n"
                    + "ID Trip: " + currentTrip.id()
                    + "\nSimpan ID tersebut untuk membuka perjalanan kembali."
            );

        } catch (IOException | RuntimeException e) {
            showError("Gagal menyimpan perjalanan: " + e.getMessage());
        }
    }

    private void openTrip() {
        String id = JOptionPane.showInputDialog(
                this,
                "Masukkan ID Trip yang ingin dibuka:"
        );

        if (id == null) {
            return;
        }

        id = id.trim();

        if (id.isEmpty()) {
            showError("ID Trip tidak boleh kosong.");
            return;
        }

        try {
            Optional<Trip> savedTrip = repository.find(id);

            if (savedTrip.isEmpty()) {
                showError("Data perjalanan dengan ID tersebut tidak ditemukan.");
                return;
            }

            session.replace(savedTrip.get());

            JOptionPane.showMessageDialog(
                    this,
                    "Perjalanan berhasil dibuka."
            );

        } catch (IOException | RuntimeException e) {
            showError("Gagal membuka perjalanan: " + e.getMessage());
        }
    }

    private void refresh() {
        Trip trip = session.current();

        name.setText(trip.name());
        startDate.setText(trip.start().toString());
        endDate.setText(trip.end().toString());
        visitDate.setText(trip.start().toString());

        rows.setRowCount(0);

        for (Visit visit : trip.visits()) {
            rows.addRow(new Object[]{
                    visit.date(),
                    visit.start(),
                    visit.end(),
                    visit.destination().name()
            });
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

