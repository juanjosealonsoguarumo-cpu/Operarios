import controlador.IOperarioController;
import controlador.OperarioController;
import datos.IOperarioRepository;
import datos.ModeloDatos;
import logica.ISalarioCalculator;
import logica.Procesos;
import vista.RegistroOperarioGUI;

import javax.swing.*;

public class Principal {

    public static void main(String[] args) {
        // Configurar apariencia del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Usa el Look & Feel por defecto si falla
        }

        // ── Inyección de Dependencias (Principio SOLID: Dependency Inversion) ──
        ISalarioCalculator  calculador   = new Procesos();
        IOperarioRepository repositorio  = new ModeloDatos();
        IOperarioController controlador  = new OperarioController(calculador, repositorio);

        // ── Lanzar GUI en el Event Dispatch Thread (buena práctica Swing) ──
        SwingUtilities.invokeLater(() -> {
            RegistroOperarioGUI ventana = new RegistroOperarioGUI(controlador);
            ventana.setVisible(true);
        });
    }
}
