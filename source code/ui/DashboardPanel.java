
package travelplanner.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class DashboardPanel extends JPanel {

    Color hijau = new Color(23, 107, 101);
    Color hijauTua = new Color(7, 72, 69);
    Color background = new Color(245, 246, 243);
    Color oranye = new Color(244, 163, 64);

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(background);

        // PANEL UTAMA
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(background);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(hijauTua);

        JLabel welcome = new JLabel(
            "Selamat datang di Travena! Kelola perjalananmu di sini."
        );
        welcome.setFont(new Font("Arial", Font.PLAIN, 14));

        header.add(title, BorderLayout.NORTH);
        header.add(welcome, BorderLayout.SOUTH);

        // RINGKASAN
        JPanel summary = new JPanel(new GridLayout(1, 3, 15, 0));
        summary.setBackground(background);

        summary.add(createCard("Trip Aktif", "1 Trip"));
        summary.add(createCard("Total Destinasi", "2 Destinasi"));
        summary.add(createCard("Jumlah Wisatawan", "2 Orang"));

        // INFORMASI PERJALANAN
        JPanel tripPanel = new JPanel(new BorderLayout(10, 10));
        tripPanel.setBackground(Color.WHITE);
        tripPanel.setBorder(new CompoundBorder(
            new LineBorder(Color.LIGHT_GRAY),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel tripTitle = new JLabel("Perjalanan Terakhir");
        tripTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tripTitle.setForeground(hijauTua);

        String[] columns = {
            "Nama Trip", "Tanggal", "Destinasi", "Status"
        };

        Object[][] data = {
            {"Akhir Pekan Bandung", "12-13 Desember 2026",
             "2 Destinasi", "Direncanakan"}
        };

        JTable table = new JTable(data, columns);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scroll = new JScrollPane(table);

        tripPanel.add(tripTitle, BorderLayout.NORTH);
        tripPanel.add(scroll, BorderLayout.CENTER);

        // TOMBOL AKSI
        JPanel action = new JPanel(new FlowLayout(FlowLayout.LEFT));
        action.setBackground(background);

        JButton btnTrip = new JButton("Buat Perjalanan");
        JButton btnBudget = new JButton("Kelola Budget");

        btnTrip.setBackground(hijau);
        btnTrip.setForeground(Color.WHITE);

        btnBudget.setBackground(oranye);
        btnBudget.setForeground(Color.WHITE);

        action.add(btnTrip);
        action.add(btnBudget);

        // SUSUNAN PANEL
        JPanel center = new JPanel(new BorderLayout(15, 20));
        center.setBackground(background);
        center.add(summary, BorderLayout.NORTH);
        center.add(tripPanel, BorderLayout.CENTER);
        center.add(action, BorderLayout.SOUTH);

        content.add(header, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);

        add(content, BorderLayout.CENTER);
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 10));

        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
            new LineBorder(Color.LIGHT_GRAY),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 13));
        lblTitle.setForeground(Color.DARK_GRAY);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Arial", Font.BOLD, 22));
        lblValue.setForeground(hijau);

        card.add(lblTitle);
        card.add(lblValue);

        return card;
    }
}

