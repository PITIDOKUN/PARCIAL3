package gestionpersonas;

import gestionpersonas.conexion.Conexion;
import gestionpersonas.vista.FormPersona;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Clase principal - punto de entrada de la aplicacion.
 * GestionPersonas · Oracle 10g + NetBeans
 */
public class Main {

    public static void main(String[] args) {

        // Verificar conexion antes de abrir la ventana
        if (Conexion.getConexion() == null) {
            JOptionPane.showMessageDialog(
                null,
                "No se pudo conectar a Oracle.\n"
                + "Revisa URL, usuario y password en Conexion.java.",
                "Error de conexion",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Lanzar la interfaz grafica en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            FormPersona form = new FormPersona();
            form.setVisible(true);
        });
    }
}
