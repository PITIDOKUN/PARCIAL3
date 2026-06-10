package gestionpersonas.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase Singleton para manejar la conexion a Oracle SQL*Plus.
 * Configura los parametros de conexion JDBC.
 *
 * Prerequisito: ojdbc8.jar en la carpeta lib/ del proyecto.
 */
public class Conexion {

    // ── Parametros de conexion (ajustar segun tu instalacion Oracle) ──
    private static final String URL      = "jdbc:oracle:thin:@192.168.254.215:1521:orcl";
    private static final String USUARIO  = "gestionpersonas";         // <-- cambia si usas otro usuario
    private static final String PASSWORD = "gestionpersonas";          // <-- cambia por tu password

    private static Connection conexion = null;

    // Constructor privado: Singleton
    private Conexion() {}

    /**
     * Retorna la conexion activa (crea una nueva si no existe o esta cerrada).
     */
    public static Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("oracle.jdbc.OracleDriver");
                conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
                System.out.println(">> Conexion Oracle establecida correctamente.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: Driver Oracle no encontrado. Agrega ojdbc8.jar al proyecto.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("ERROR de conexion SQL: " + e.getMessage());
            e.printStackTrace();
        }
        return conexion;
    }

    /**
     * Cierra la conexion activa.
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                if (!conexion.isClosed()) {
                    conexion.close();
                    System.out.println(">> Conexion cerrada.");
                }
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
    }
}
