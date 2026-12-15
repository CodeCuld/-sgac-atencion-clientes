package com.sgac.view;

import com.sgac.model.Cliente;
import com.sgac.service.ClienteService;
import com.sgac.util.Validaciones;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientesPanel extends JPanel {
    private JPanel rootPanel; private JTextField idField, nameField, phoneField, emailField, searchField; private JButton registerButton, updateButton, clearButton, searchButton, showAllButton; private JLabel titleLabel; private JTable clientTable;
    private final ClienteService service;
    private final JTextField id = new JTextField(), nombre = new JTextField(), telefono = new JTextField(), correo = new JTextField(), busqueda = new JTextField();
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[]{"Código", "Nombre", "Teléfono", "Correo"}, 0) { public boolean isCellEditable(int r, int c) { return false; } };
    private final JTable tabla = new JTable(modelo);
    public ClientesPanel(ClienteService service) {
        this.service = service; setLayout(new BorderLayout()); setBackground(UiStyles.CANVAS);
        JPanel page = UiStyles.page("Clientes", "Registra, consulta y actualiza la información de tus clientes."); add(page);
        JPanel body = new JPanel(new BorderLayout(0, 14)); body.setOpaque(false);
        JPanel form = UiStyles.card("Datos del cliente"); JPanel fields = new JPanel(new GridBagLayout()); fields.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints(); g.insets = new Insets(4, 0, 4, 14); g.anchor = GridBagConstraints.WEST; g.fill = GridBagConstraints.HORIZONTAL;
        addField(fields, g, 0, 0, "Código", id); addField(fields, g, 2, 0, "Nombre completo", nombre); addField(fields, g, 0, 1, "Teléfono", telefono); addField(fields, g, 2, 1, "Correo electrónico", correo);
        form.add(fields, BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); actions.setOpaque(false);
        JButton guardar = new JButton("Registrar cliente"), actualizar = new JButton("Guardar cambios"), limpiar = new JButton("Limpiar"); UiStyles.styleButton(guardar, true); UiStyles.styleButton(actualizar, false); UiStyles.styleButton(limpiar, false);
        actions.add(guardar); actions.add(actualizar); actions.add(limpiar); form.add(actions, BorderLayout.SOUTH);
        JPanel listing = UiStyles.card("Directorio de clientes"); JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); search.setOpaque(false);
        JLabel prompt = new JLabel("Buscar por código, nombre o teléfono"); prompt.setForeground(UiStyles.MUTED); UiStyles.styleField(busqueda); JButton buscar = new JButton("Buscar"), todos = new JButton("Mostrar todos"); UiStyles.styleButton(buscar, true); UiStyles.styleButton(todos, false); search.add(prompt); search.add(busqueda); search.add(buscar); search.add(todos); listing.add(search, BorderLayout.NORTH);
        UiStyles.styleTable(tabla); tabla.setAutoCreateRowSorter(true); JScrollPane scroll = new JScrollPane(tabla); scroll.setBorder(BorderFactory.createLineBorder(UiStyles.BORDER)); listing.add(scroll, BorderLayout.CENTER);
        body.add(form, BorderLayout.NORTH); body.add(listing, BorderLayout.CENTER); page.add(body, BorderLayout.CENTER);
        guardar.addActionListener(e -> ejecutar(() -> { Validaciones.validarCliente(id.getText(), nombre.getText(), telefono.getText(), correo.getText()); service.registrar(id.getText(), nombre.getText(), telefono.getText(), correo.getText()); limpiar(); refrescar(service.listar()); mensaje("Cliente registrado correctamente."); }));
        actualizar.addActionListener(e -> ejecutar(() -> { Validaciones.validarCliente(id.getText(), nombre.getText(), telefono.getText(), correo.getText()); service.actualizar(id.getText().trim(), nombre.getText(), telefono.getText(), correo.getText()); refrescar(service.listar()); mensaje("Cliente actualizado."); }));
        limpiar.addActionListener(e -> limpiar()); buscar.addActionListener(e -> refrescar(service.buscarTexto(busqueda.getText()))); busqueda.addActionListener(e -> refrescar(service.buscarTexto(busqueda.getText())));
        todos.addActionListener(e -> { busqueda.setText(""); refrescar(service.listar()); });
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) { int r = tabla.convertRowIndexToModel(tabla.getSelectedRow()); id.setText(modelo.getValueAt(r, 0).toString()); nombre.setText(modelo.getValueAt(r, 1).toString()); telefono.setText(modelo.getValueAt(r, 2).toString()); correo.setText(modelo.getValueAt(r, 3).toString()); } });
        refrescar(service.listar());
    }
    private static void addField(JPanel p, GridBagConstraints g, int x, int y, String label, JTextField field) {
        g.gridx = x; g.gridy = y; g.weightx = 0; JLabel l = new JLabel(label); l.setForeground(UiStyles.MUTED); p.add(l, g);
        g.gridx = x + 1; g.weightx = 1; UiStyles.styleField(field); field.setPreferredSize(new Dimension(240, 36)); p.add(field, g);
    }
    private void ejecutar(Runnable r) { try { r.run(); } catch (RuntimeException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Revisa los datos", JOptionPane.WARNING_MESSAGE); } }
    private void mensaje(String s) { JOptionPane.showMessageDialog(this, s, "SGAC", JOptionPane.INFORMATION_MESSAGE); }
    private void limpiar() { id.setText(""); nombre.setText(""); telefono.setText(""); correo.setText(""); tabla.clearSelection(); id.requestFocusInWindow(); }
    public void refrescar(List<Cliente> datos) { modelo.setRowCount(0); datos.forEach(c -> modelo.addRow(new Object[]{c.id(), c.nombre(), c.telefono(), c.correo()})); }
}
