package gestionpersonas.dao;

import gestionpersonas.conexion.Conexion;
import gestionpersonas.modelo.Persona;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la tabla PERSONAS.
 * Implementa operaciones CRUD y consultas sobre la VIEW VW_REPORTE_PERSONAS.
 */
public class PersonaDAO {

    // ── INSERT ────────────────────────────────────────────────────────────────
    public boolean insertar(Persona p) {
        String sql = "INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, p.getCedula());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getApellido());
            ps.setInt   (4, p.getEdad());
            ps.setDate  (5, new java.sql.Date(p.getFechaNac().getTime()));
            ps.setString(6, p.getGenero());
            ps.setString(7, p.getTelefono());
            ps.setString(8, p.getCorreo());
            ps.setString(9, p.getDireccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────
    public boolean actualizar(Persona p) {
        String sql = "UPDATE personas SET nombre=?, apellido=?, edad=?, fecha_nac=?, "
                   + "genero=?, telefono=?, correo=?, direccion=? "
                   + "WHERE id_persona=?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setInt   (3, p.getEdad());
            ps.setDate  (4, new java.sql.Date(p.getFechaNac().getTime()));
            ps.setString(5, p.getGenero());
            ps.setString(6, p.getTelefono());
            ps.setString(7, p.getCorreo());
            ps.setString(8, p.getDireccion());
            ps.setInt   (9, p.getIdPersona());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // ── DELETE ────────────────────────────────────────────────────────────────
    public boolean eliminar(int idPersona) {
        String sql = "DELETE FROM personas WHERE id_persona = ?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idPersona);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    // ── SELECT TODOS ──────────────────────────────────────────────────────────
    public List<Persona> listarTodos() {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT * FROM personas ORDER BY apellido, nombre";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // ── BUSCAR POR CEDULA ─────────────────────────────────────────────────────
    public Persona buscarPorCedula(String cedula) {
        String sql = "SELECT * FROM personas WHERE cedula = ?";
        try (PreparedStatement ps = Conexion.getConexion().prepareStatement(sql)) {
            ps.setString(1, cedula);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error al buscar: " + e.getMessage());
        }
        return null;
    }

    // ── REPORTE DESDE VIEW ────────────────────────────────────────────────────
    /**
     * Retorna los datos del reporte usando la VIEW VW_REPORTE_PERSONAS.
     * Cada elemento del arreglo representa una columna del reporte.
     */
    public List<Object[]> obtenerReporte() {
        List<Object[]> reporte = new ArrayList<>();
        String sql = "SELECT nombre_completo, cedula, edad_calculada, fecha_nacimiento, "
                   + "genero, telefono, correo, direccion, fecha_registro "
                   + "FROM VW_REPORTE_PERSONAS";
        try (Statement st = Conexion.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getString("nombre_completo"),
                    rs.getString("cedula"),
                    rs.getInt   ("edad_calculada"),
                    rs.getString("fecha_nacimiento"),
                    rs.getString("genero"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getString("direccion"),
                    rs.getString("fecha_registro")
                };
                reporte.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error en reporte: " + e.getMessage());
        }
        return reporte;
    }

    // ── HELPER: mapear ResultSet → Persona ────────────────────────────────────
    private Persona mapear(ResultSet rs) throws SQLException {
        Persona p = new Persona();
        p.setIdPersona  (rs.getInt   ("id_persona"));
        p.setCedula     (rs.getString("cedula"));
        p.setNombre     (rs.getString("nombre"));
        p.setApellido   (rs.getString("apellido"));
        p.setEdad       (rs.getInt   ("edad"));
        p.setFechaNac   (rs.getDate  ("fecha_nac"));
        p.setGenero     (rs.getString("genero"));
        p.setTelefono   (rs.getString("telefono"));
        p.setCorreo     (rs.getString("correo"));
        p.setDireccion  (rs.getString("direccion"));
        p.setFechaRegistro(rs.getDate("fecha_registro"));
        return p;
    }
}
