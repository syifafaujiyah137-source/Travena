package travelplanner.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class Ui {
    private Ui() {}

    public static JPanel page(String heading, JComponent controls, JTable result) {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(new Color(239, 245, 249));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel title = new JLabel(heading);
        title.setForeground(new Color(29, 78, 103));
        title.setFont(title.getFont().deriveFont(Font.BOLD, 21f));
        JPanel header = new JPanel(new BorderLayout(0, 12));
        header.setOpaque(false);
        header.add(title, BorderLayout.NORTH);
        header.add(controls, BorderLayout.CENTER);
        panel.add(header, BorderLayout.NORTH);
        panel.add(new JScrollPane(result), BorderLayout.CENTER);
        return panel;
    }

    public static JPanel form(Object... items) {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 6));
        for (Object item : items) {
            form.add(item instanceof Component component ? component : new JLabel(item.toString()));
        }
        return form;
    }

    public static JButton todo(String label, int owner) {
        JButton button = new JButton(label);
        button.addActionListener(event -> JOptionPane.showMessageDialog(button,
                "TODO [ANGGOTA " + owner + "]: " + label));
        return button;
    }

    public static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }
}

