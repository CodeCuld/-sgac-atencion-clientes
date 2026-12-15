package com.sgac;

import com.sgac.repository.ArchivoRepository;
import com.sgac.service.ClienteService;
import com.sgac.service.TurnoService;
import com.sgac.view.MainWindow;
import javax.swing.*;
import java.nio.file.Path;

public final class Main {
    private Main() {}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            Path data = Path.of("data");
            ArchivoRepository repository = new ArchivoRepository(data);
            ClienteService clientes = new ClienteService(repository);
            TurnoService turnos = new TurnoService(repository);
            try { clientes.cargar(); turnos.cargar(); }
            catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(null, "No se pudieron cargar los datos: " + ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
            new MainWindow(clientes, turnos).setVisible(true);
        });
    }
}
