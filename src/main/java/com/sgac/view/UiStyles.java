package com.sgac.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

final class UiStyles {
    static final Color NAVY = new Color(25, 48, 73);
    static final Color BLUE = new Color(38, 107, 166);
    static final Color CANVAS = new Color(245, 247, 250);
    static final Color MUTED = new Color(101, 116, 133);
    static final Color BORDER = new Color(224, 230, 237);
    static final Color GREEN = new Color(34, 129, 94);
    private UiStyles() {}

    static JPanel page(String title, String description) {
        JPanel page = new JPanel(new BorderLayout(0, 18));
        page.setBackground(CANVAS);
        page.setBorder(new EmptyBorder(24, 28, 24, 28));
        JPanel heading = new JPanel(); heading.setOpaque(false); heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        JLabel h = new JLabel(title); h.setFont(new Font("Segoe UI", Font.BOLD, 24)); h.setForeground(NAVY);
        JLabel d = new JLabel(description); d.setFont(new Font("Segoe UI", Font.PLAIN, 13)); d.setForeground(MUTED);
        heading.add(h); heading.add(Box.createVerticalStrut(4)); heading.add(d); page.add(heading, BorderLayout.NORTH);
        return page;
    }
    static JPanel card(String title) {
        JPanel p = new JPanel(new BorderLayout(10, 12)); p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(16, 18, 16, 18)));
        if (title != null && !title.isBlank()) { JLabel label = new JLabel(title); label.setFont(new Font("Segoe UI", Font.BOLD, 14)); label.setForeground(NAVY); p.add(label, BorderLayout.NORTH); }
        return p;
    }
    static void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13)); table.setRowHeight(32); table.setShowVerticalLines(false);
        table.setGridColor(new Color(237, 240, 244)); table.setSelectionBackground(new Color(222, 237, 250));
        table.setSelectionForeground(NAVY); table.setFillsViewportHeight(true); table.setIntercellSpacing(new Dimension(0, 1));
        JTableHeader h = table.getTableHeader(); h.setFont(new Font("Segoe UI", Font.BOLD, 12)); h.setForeground(NAVY); h.setBackground(new Color(239, 243, 248)); h.setPreferredSize(new Dimension(h.getPreferredSize().width, 36));
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value, boolean selected, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, selected, focus, row, col);
                if (!selected) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 251, 253));
                setBorder(new EmptyBorder(0, 10, 0, 8)); return c;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++) table.getColumnModel().getColumn(i).setCellRenderer(renderer);
    }
    static void styleButton(AbstractButton button, boolean primary) {
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFont(new Font("Segoe UI", Font.BOLD, 12)); button.setFocusPainted(false); button.setBorder(new EmptyBorder(9, 15, 9, 15));
        button.setOpaque(true); button.setBackground(primary ? BLUE : Color.WHITE); button.setForeground(primary ? Color.WHITE : NAVY);
        if (!primary) button.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(8, 14, 8, 14)));
    }
    static void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13)); field.setPreferredSize(new Dimension(175, 34));
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(5, 9, 5, 9)));
    }
    static JLabel valueLabel(String value) { JLabel l = new JLabel(value); l.setFont(new Font("Segoe UI", Font.BOLD, 24)); l.setForeground(NAVY); return l; }
}
