package com.sgac.view;

import com.sgac.model.Turno;
import com.sgac.service.ClienteService;
import com.sgac.service.TurnoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AtencionPanel extends JPanel {
    private JPanel rootPanel; private JTextField customerCodeField, cancelNumberField, reasonField; private JButton generateButton, cancelButton; private JLabel nextLabel; private JLabel titleLabel; private JTable queueTable; private JButton nextButton; private JButton undoButton;
    private final ClienteService clientes; private final TurnoService turnos;
    private final JTextField codigoCliente = new JTextField(), cancelarNumero = new JTextField(), motivo = new JTextField();
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[]{"Turno", "Código", "Cliente", "Hora de registro"}, 0) { public boolean isCellEditable(int r, int c) { return false; } };
    private final JTable tabla = new JTable(modelo);
    private final JLabel proximo = new JLabel("Sin turnos pendientes"), pendientes = UiStyles.valueLabel("0"), atendidos = UiStyles.valueLabel("0"), cancelados = UiStyles.valueLabel("0"), totalClientes = UiStyles.valueLabel("0");
    public AtencionPanel(ClienteService clientes, TurnoService turnos) {
        this.clientes = clientes; this.turnos = turnos; setLayout(new BorderLayout()); setBackground(UiStyles.CANVAS);
        JPanel page = UiStyles.page("Cola de atención", "Vista en vivo de los turnos y acciones rápidas del módulo."); add(page);
        JPanel body = new JPanel(new BorderLayout(0, 14)); body.setOpaque(false);
        JPanel metrics = new JPanel(new GridLayout(1, 4, 10, 0)); metrics.setOpaque(false);
        metrics.add(stat("Clientes en espera", pendientes, new Color(38, 107, 166))); metrics.add(stat("Atendidos", atendidos, UiStyles.GREEN)); metrics.add(stat("Cancelados", cancelados, new Color(171, 78, 78))); metrics.add(stat("Clientes registrados", totalClientes, new Color(94, 99, 181)));
        JPanel queue = UiStyles.card("Turnos pendientes"); JPanel nextStrip = new JPanel(new BorderLayout(12, 0)); nextStrip.setBackground(new Color(239, 246, 252)); nextStrip.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(216, 231, 245)), BorderFactory.createEmptyBorder(13, 15, 13, 15)));
        JPanel nextInfo = new JPanel(); nextInfo.setOpaque(false); nextInfo.setLayout(new BoxLayout(nextInfo, BoxLayout.Y_AXIS)); JLabel caption = new JLabel("SIGUIENTE TURNO"); caption.setFont(new Font("Segoe UI", Font.BOLD, 10)); caption.setForeground(UiStyles.MUTED); proximo.setFont(new Font("Segoe UI", Font.BOLD, 20)); proximo.setForeground(UiStyles.NAVY); nextInfo.add(caption); nextInfo.add(Box.createVerticalStrut(3)); nextInfo.add(proximo);
        JButton atender = new JButton("Llamar siguiente  →"); UiStyles.styleButton(atender, true); nextStrip.add(nextInfo, BorderLayout.CENTER); nextStrip.add(atender, BorderLayout.EAST); queue.add(nextStrip, BorderLayout.NORTH);
        UiStyles.styleTable(tabla); tabla.setAutoCreateRowSorter(true); JScrollPane scroll = new JScrollPane(tabla); scroll.setBorder(BorderFactory.createLineBorder(UiStyles.BORDER)); queue.add(scroll, BorderLayout.CENTER);
        JPanel tools = new JPanel(new GridLayout(1, 3, 10, 0)); tools.setOpaque(false);
        JPanel create = UiStyles.card("Nuevo turno"); JPanel gen = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0)); gen.setOpaque(false); UiStyles.styleField(codigoCliente); codigoCliente.setPreferredSize(new Dimension(120, 34)); JButton generar = new JButton("Generar"); UiStyles.styleButton(generar, true); gen.add(new JLabel("Código")); gen.add(codigoCliente); gen.add(generar); create.add(gen, BorderLayout.CENTER);
        JPanel cancel = UiStyles.card("Cancelar turno"); JPanel can = new JPanel(new GridBagLayout()); can.setOpaque(false); UiStyles.styleField(cancelarNumero); UiStyles.styleField(motivo); cancelarNumero.setPreferredSize(new Dimension(90, 34)); motivo.setPreferredSize(new Dimension(125, 34)); cancelarNumero.setToolTipText("Ejemplo: T-005"); motivo.setToolTipText("Motivo de cancelación");
        GridBagConstraints cg = new GridBagConstraints(); cg.insets = new Insets(2, 3, 2, 3); cg.anchor = GridBagConstraints.WEST; cg.fill = GridBagConstraints.HORIZONTAL;
        cg.gridx = 0; cg.gridy = 0; cg.weightx = 0; can.add(new JLabel("Turno"), cg); cg.gridx = 1; cg.weightx = 0; can.add(cancelarNumero, cg);
        cg.gridx = 2; cg.weightx = 0; can.add(new JLabel("Motivo"), cg); cg.gridx = 3; cg.weightx = 1; can.add(motivo, cg);
        JButton cancelar = new JButton("Cancelar turno"); UiStyles.styleButton(cancelar, true); cg.gridx = 4; cg.weightx = 0; can.add(cancelar, cg); cancel.add(can, BorderLayout.CENTER);
        JPanel undoCard = UiStyles.card("Acciones"); JButton deshacer = new JButton("Deshacer última acción"); UiStyles.styleButton(deshacer, false); undoCard.add(deshacer, BorderLayout.CENTER); tools.add(create); tools.add(cancel); tools.add(undoCard);
        JPanel queueSection = new JPanel(new BorderLayout(0, 12)); queueSection.setOpaque(false); queueSection.add(queue, BorderLayout.CENTER); queueSection.add(tools, BorderLayout.SOUTH);
        body.add(metrics, BorderLayout.NORTH); body.add(queueSection, BorderLayout.CENTER); page.add(body, BorderLayout.CENTER);
        generar.addActionListener(e -> ejecutar(() -> { var c = clientes.buscar(codigoCliente.getText().trim()).orElseThrow(() -> new IllegalArgumentException("No existe un cliente con ese código.")); Turno t = turnos.generar(c.id(), c.nombre()); codigoCliente.setText(""); refrescar(); JOptionPane.showMessageDialog(this, "Turno generado: " + t.numero(), "Turno creado", JOptionPane.INFORMATION_MESSAGE); })); codigoCliente.addActionListener(e -> generar.doClick());
        atender.addActionListener(e -> { var t = turnos.atenderSiguiente(); if (t.isPresent()) JOptionPane.showMessageDialog(this, "Atendiendo a " + t.get().nombreCliente() + " (" + t.get().numero() + ")", "Atención", JOptionPane.INFORMATION_MESSAGE); else JOptionPane.showMessageDialog(this, "No hay clientes pendientes."); refrescar(); });
        cancelar.addActionListener(e -> ejecutar(() -> { if (!turnos.cancelar(cancelarNumero.getText().trim(), motivo.getText().trim())) throw new IllegalArgumentException("No se encontró ese turno pendiente."); cancelarNumero.setText(""); motivo.setText(""); refrescar(); JOptionPane.showMessageDialog(this, "Turno cancelado."); }));
        deshacer.addActionListener(e -> { if (!turnos.deshacer()) JOptionPane.showMessageDialog(this, "No hay operaciones para deshacer."); else { refrescar(); JOptionPane.showMessageDialog(this, "Se revirtió la última operación."); } });
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) { int row = tabla.convertRowIndexToModel(tabla.getSelectedRow()); cancelarNumero.setText(modelo.getValueAt(row, 0).toString()); } });
        refrescar();
    }
    private JPanel stat(String title, JLabel value, Color accent) { JPanel p = UiStyles.card(title); value.setForeground(accent); JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)); row.setOpaque(false); row.add(value); p.add(row, BorderLayout.CENTER); return p; }
    private void ejecutar(Runnable r) { try { r.run(); } catch (RuntimeException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Atención", JOptionPane.WARNING_MESSAGE); } }
    public void refrescar() { modelo.setRowCount(0); turnos.listarCola().forEach(t -> modelo.addRow(new Object[]{t.numero(), t.clienteId(), t.nombreCliente(), t.fechaCreacion().toString().replace('T', ' ')})); proximo.setText(turnos.siguienteEnCola().map(t -> t.numero() + "  ·  " + t.nombreCliente()).orElse("Sin turnos pendientes")); pendientes.setText(String.valueOf(turnos.cantidadPendiente())); atendidos.setText(String.valueOf(turnos.cantidadAtendida())); cancelados.setText(String.valueOf(turnos.cantidadCancelada())); totalClientes.setText(String.valueOf(clientes.listar().size())); }
}
