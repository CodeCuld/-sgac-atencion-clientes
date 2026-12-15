package com.sgac.view;

import com.sgac.service.ClienteService;
import com.sgac.service.TurnoService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainWindow extends JFrame {
    private JPanel rootPanel; private JLabel subtitleLabel; private JLabel titleLabel; private JTabbedPane tabs;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel pages = new JPanel(cardLayout);
    private final Map<String, JButton> navigation = new LinkedHashMap<>();
    public MainWindow(ClienteService clientes, TurnoService turnos) {
        super("SGAC | Sistema de Gestión de Atención de Clientes");
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE); setSize(1240, 800); setMinimumSize(new Dimension(980, 660)); setLocationRelativeTo(null);
        ClientesPanel clientesPanel = new ClientesPanel(clientes); AtencionPanel atencionPanel = new AtencionPanel(clientes, turnos); HistorialPanel historialPanel = new HistorialPanel(clientes, turnos);
        pages.setBackground(UiStyles.CANVAS); pages.add(atencionPanel, "Cola de atención"); pages.add(clientesPanel, "Clientes"); pages.add(historialPanel, "Historial");
        JPanel sidebar = new JPanel(); sidebar.setBackground(new Color(30, 39, 57)); sidebar.setPreferredSize(new Dimension(220, 0)); sidebar.setBorder(new EmptyBorder(22, 14, 18, 14)); sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        JLabel brand = new JLabel("SGAC"); brand.setForeground(Color.WHITE); brand.setFont(new Font("Segoe UI", Font.BOLD, 24)); brand.setBorder(new EmptyBorder(2, 10, 4, 0));
        JLabel brandSub = new JLabel("ATENCIÓN AL CLIENTE"); brandSub.setForeground(new Color(161, 178, 199)); brandSub.setFont(new Font("Segoe UI", Font.BOLD, 9)); brandSub.setBorder(new EmptyBorder(0, 11, 28, 0));
        sidebar.add(brand); sidebar.add(brandSub); sidebar.add(sectionLabel("OPERACIONES")); sidebar.add(Box.createVerticalStrut(8));
        addNavigation(sidebar, "Cola de atención", "▦"); addNavigation(sidebar, "Clientes", "♙"); addNavigation(sidebar, "Historial", "▤");
        sidebar.add(Box.createVerticalGlue()); JLabel footer = new JLabel("  Sistema local  ·  v1.0"); footer.setForeground(new Color(161, 178, 199)); footer.setFont(new Font("Segoe UI", Font.PLAIN, 11)); sidebar.add(footer);
        JPanel right = new JPanel(new BorderLayout()); right.setBackground(UiStyles.CANVAS);
        JPanel topbar = new JPanel(new BorderLayout()); topbar.setBackground(Color.WHITE); topbar.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UiStyles.BORDER), new EmptyBorder(14, 24, 14, 24)));
        JLabel location = new JLabel("SGAC  /  Sucursal principal"); location.setFont(new Font("Segoe UI", Font.BOLD, 14)); location.setForeground(UiStyles.NAVY);
        JLabel status = new JLabel("●  Sistema activo"); status.setFont(new Font("Segoe UI", Font.PLAIN, 12)); status.setForeground(UiStyles.GREEN); topbar.add(location, BorderLayout.WEST); topbar.add(status, BorderLayout.EAST);
        right.add(topbar, BorderLayout.NORTH); right.add(pages, BorderLayout.CENTER); add(sidebar, BorderLayout.WEST); add(right, BorderLayout.CENTER);
        selectPage("Cola de atención");
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { int r = JOptionPane.showConfirmDialog(MainWindow.this, "¿Desea cerrar el sistema? Los datos guardados se conservarán.", "Cerrar SGAC", JOptionPane.YES_NO_OPTION); if (r == JOptionPane.YES_OPTION) dispose(); } });
    }
    private JLabel sectionLabel(String text) { JLabel label = new JLabel(text); label.setForeground(new Color(134, 151, 173)); label.setFont(new Font("Segoe UI", Font.BOLD, 10)); label.setBorder(new EmptyBorder(0, 10, 0, 0)); label.setAlignmentX(Component.LEFT_ALIGNMENT); return label; }
    private void addNavigation(JPanel sidebar, String title, String icon) {
        JButton button = new JButton("  " + icon + "   " + title); button.setUI(new javax.swing.plaf.basic.BasicButtonUI()); button.setHorizontalAlignment(SwingConstants.LEFT); button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42)); button.setPreferredSize(new Dimension(190, 42)); button.setFont(new Font("Segoe UI", Font.BOLD, 12)); button.setFocusPainted(false); button.setBorder(new EmptyBorder(0, 10, 0, 8)); button.setOpaque(true); button.setAlignmentX(Component.LEFT_ALIGNMENT); button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> selectPage(title)); navigation.put(title, button); sidebar.add(button); sidebar.add(Box.createVerticalStrut(5));
    }
    private void selectPage(String selected) {
        cardLayout.show(pages, selected);
        navigation.forEach((name, button) -> { boolean active = name.equals(selected); button.setBackground(active ? new Color(48, 91, 145) : new Color(30, 39, 57)); button.setForeground(active ? Color.WHITE : new Color(202, 212, 225)); });
    }
}
