
package travelplanner;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import travelplanner.demo.DemoData;
import travelplanner.ui.*;

public final class Main {

    private static final Color HIJAU_TUA =
            new Color(7, 72, 69);

    private static final Color KREM =
            new Color(245, 246, 243);

    private static final Color PUTIH =
            Color.WHITE;

    // Warna tombol navigasi
    private static final Color WARNA_TOMBOL =
            new Color(235, 238, 235);

    private static final Color WARNA_AKTIF =
            new Color(210, 225, 218);

    private JFrame window;
    private JPanel pnlContent;
    private CardLayout cardLayout;

    private JButton btnDashboard;
    private JButton btnItinerary;
    private JButton btnBudget;
    private JButton btnRekomendasi;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().tampilkan();
        });
    }

    private void tampilkan() {

        window = new JFrame("Travena");

        window.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        window.setSize(1200, 750);
        window.setMinimumSize(new Dimension(950, 600));
        window.setLocationRelativeTo(null);

        window.setContentPane(buatTampilan());

        window.setVisible(true);
    }

    private JPanel buatTampilan() {

        var catalog = DemoData.catalog();
        var session = new TripSession(DemoData.trip());

        JPanel pnlUtama = new JPanel(new BorderLayout());
        pnlUtama.setBackground(KREM);

        // =========================
        // HEADER
        // =========================

        JPanel pnlHeader = new JPanel(new BorderLayout());

        pnlHeader.setBackground(PUTIH);

        pnlHeader.setBorder(
                new EmptyBorder(15, 25, 15, 25)
        );

        JLabel lblHeader = new JLabel("TRAVENA");

        lblHeader.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        lblHeader.setForeground(HIJAU_TUA);

        JLabel lblInfo = new JLabel(
                "EXPLORE MORE, WORRY LESS!"
        );

        lblInfo.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        lblInfo.setForeground(Color.GRAY);

        JPanel pnlJudul = new JPanel(
                new GridLayout(2, 1, 0, 4)
        );

        pnlJudul.setOpaque(false);

        pnlJudul.add(lblHeader);
        pnlJudul.add(lblInfo);

        pnlHeader.add(
                pnlJudul,
                BorderLayout.WEST
        );

        // =========================
        // NAVIGASI HORIZONTAL
        // =========================

        JPanel pnlNavbar = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );

        pnlNavbar.setBackground(
                new Color(235, 238, 235)
        );

        pnlNavbar.setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 1, 0, Color.LIGHT_GRAY
                )
        );

        btnDashboard = new JButton("Dashboard");
        btnItinerary = new JButton("Itinerary");
        btnBudget = new JButton("Budget Management");
        btnRekomendasi = new JButton("Rekomendasi");

        JButton[] tombol = {
            btnDashboard,
            btnItinerary,
            btnBudget,
            btnRekomendasi
        };

        for (JButton button : tombol) {

            button.setFont(
                    new Font("Arial", Font.PLAIN, 13)
            );

            button.setForeground(Color.BLACK);
            button.setBackground(WARNA_TOMBOL);

            button.setFocusPainted(false);
            button.setOpaque(true);

            button.setBorder(
                    new EmptyBorder(9, 15, 9, 15)
            );

            button.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );
        }

        pnlNavbar.add(btnDashboard);
        pnlNavbar.add(btnItinerary);
        pnlNavbar.add(btnBudget);
        pnlNavbar.add(btnRekomendasi);

        // =========================
        // ISI HALAMAN
        // =========================

        cardLayout = new CardLayout();

        pnlContent = new JPanel(cardLayout);
        pnlContent.setBackground(KREM);

        pnlContent.add(
                new DashboardPanel(),
                "Dashboard"
        );

        pnlContent.add(
                new ItineraryPanel(session, catalog),
                "Itinerary"
        );

        pnlContent.add(
                new BudgetPanel(session),
                "Budget"
        );

        pnlContent.add(
                new RecommendationPanel(session, catalog),
                "Rekomendasi"
        );

        // =========================
        // AKSI TOMBOL
        // =========================

        btnDashboard.addActionListener(e ->
                bukaHalaman("Dashboard", btnDashboard)
        );

        btnItinerary.addActionListener(e ->
                bukaHalaman("Itinerary", btnItinerary)
        );

        btnBudget.addActionListener(e ->
                bukaHalaman("Budget", btnBudget)
        );

        btnRekomendasi.addActionListener(e ->
                bukaHalaman("Rekomendasi", btnRekomendasi)
        );

        // =========================
        // AREA KONTEN
        // =========================

        JPanel pnlNavigasiDanKonten = new JPanel(
                new BorderLayout()
        );

        pnlNavigasiDanKonten.add(
                pnlNavbar,
                BorderLayout.NORTH
        );

        pnlNavigasiDanKonten.add(
                pnlContent,
                BorderLayout.CENTER
        );

        pnlUtama.add(
                pnlHeader,
                BorderLayout.NORTH
        );

        pnlUtama.add(
                pnlNavigasiDanKonten,
                BorderLayout.CENTER
        );

        // TAMPILAN AWAL
        aturTombolAktif(btnDashboard);

        return pnlUtama;
    }

    // =========================
    // NAVIGASI HALAMAN
    // =========================

    private void bukaHalaman(
            String namaHalaman,
            JButton tombolAktif
    ) {

        cardLayout.show(
                pnlContent,
                namaHalaman
        );

        aturTombolAktif(tombolAktif);
    }

    // =========================
    // WARNA MENU AKTIF
    // =========================

    private void aturTombolAktif(
            JButton tombolAktif
    ) {

        JButton[] semuaTombol = {
            btnDashboard,
            btnItinerary,
            btnBudget,
            btnRekomendasi
        };

        for (JButton button : semuaTombol) {

            button.setForeground(Color.BLACK);

            if (button == tombolAktif) {

                button.setBackground(WARNA_AKTIF);

                button.setFont(
                        new Font("Arial", Font.BOLD, 13)
                );

            } else {

                button.setBackground(WARNA_TOMBOL);

                button.setFont(
                        new Font("Arial", Font.PLAIN, 13)
                );
            }
        }
    }
}

