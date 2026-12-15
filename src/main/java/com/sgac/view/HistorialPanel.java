package com.sgac.view;

import com.sgac.model.EstadoTurno;
import com.sgac.model.Turno;
import com.sgac.service.ClienteService;
import com.sgac.service.TurnoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistorialPanel extends JPanel {
    private JPanel rootPanel; private JLabel registeredLabel, attendedLabel, pendingLabel, canceledLabel; private JComboBox<String> filterCombo; private JButton refreshButton; private JLabel titleLabel; private JTable historyTable;
    private final TurnoService turnos; private final ClienteService clientes;
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[]{"Turno", "Cliente", "Estado", "Creación", "Atención", "Detalle"}, 0) { public boolean isCellEditable(int r, int c) { return false; } };
    private final JComboBox<String> filtro = new JComboBox<>(new String[]{"Todos", "Atendidos", "Cancelados"});
    private final JLabel registrados = UiStyles.valueLabel("0"), atendidos = UiStyles.valueLabel("0"), pendientes = UiStyles.valueLabel("0"), cancelados = UiStyles.valueLabel("0");
    private final JTable tabla = new JTable(modelo);
    public HistorialPanel(ClienteService clientes, TurnoService turnos) {
        this.clientes = clientes; this.turnos = turnos; setLayout(new BorderLayout()); setBackground(UiStyles.CANVAS);
        JPanel page = UiStyles.page("Historial y estadísticas", "Consulta resultados y el estado general del servicio."); add(page);
        JPanel body = new JPanel(new BorderLayout(0, 14)); body.setOpaque(false);
        JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0)); stats.setOpaque(false);
        stats.add(stat("Clientes", registrados, new Color(38, 107, 166))); stats.add(stat("Atendidos", atendidos, UiStyles.GREEN)); stats.add(stat("En espera", pendientes, new Color(190, 126, 28))); stats.add(stat("Cancelados", cancelados, new Color(171, 78, 78)));
        JPanel history = UiStyles.card("Movimientos de atención"); JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); tools.setOpaque(false); JLabel filterLabel = new JLabel("Mostrar"); filterLabel.setForeground(UiStyles.MUTED); filtro.setFont(new Font("Segoe UI", Font.PLAIN, 13)); filtro.setPreferredSize(new Dimension(150, 34)); JButton actualizar = new JButton("Actualizar"); UiStyles.styleButton(actualizar, false); tools.add(filterLabel); tools.add(filtro); tools.add(actualizar); history.add(tools, BorderLayout.NORTH);
        UiStyles.styleTable(tabla); tabla.setAutoCreateRowSorter(true); JScrollPane scroll = new JScrollPane(tabla); scroll.setBorder(BorderFactory.createLineBorder(UiStyles.BORDER)); history.add(scroll, BorderLayout.CENTER);
        body.add(stats, BorderLayout.NORTH); body.add(history, BorderLayout.CENTER); page.add(body, BorderLayout.CENTER);
        filtro.addActionListener(e -> refrescar()); actualizar.addActionListener(e -> refrescar()); refrescar();
    }
    private JPanel stat(String title, JLabel value, Color accent) {
        JPanel p = UiStyles.card(title); JPanel content = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)); content.setOpaque(false); value.setForeground(accent); content.add(value); p.add(content, BorderLayout.CENTER); return p;
    }
    public void refrescar() {
        registrados.setText(String.valueOf(clientes.listar().size())); atendidos.setText(String.valueOf(turnos.cantidadAtendida())); pendientes.setText(String.valueOf(turnos.cantidadPendiente())); cancelados.setText(String.valueOf(turnos.cantidadCancelada()));
        modelo.setRowCount(0); String f = (String) filtro.getSelectedItem(); EstadoTurno estado = "Atendidos".equals(f) ? EstadoTurno.ATENDIDO : "Cancelados".equals(f) ? EstadoTurno.CANCELADO : null;
        List<Turno> datos = turnos.filtrarHistorial(estado); datos.forEach(t -> modelo.addRow(new Object[]{t.numero(), t.nombreCliente(), t.estado(), t.fechaCreacion().toString().replace('T', ' '), t.fechaAtencion() == null ? "" : t.fechaAtencion().toString().replace('T', ' '), t.motivo()}));
    }
}
