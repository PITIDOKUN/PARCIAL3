package gestionpersonas.modelo;

import java.util.Date;

/**
 * Modelo que representa una persona en la base de datos.
 * Corresponde a la tabla PERSONAS.
 */
public class Persona {

    private int    idPersona;
    private String cedula;
    private String nombre;
    private String apellido;
    private int    edad;
    private Date   fechaNac;
    private String genero;
    private String telefono;
    private String correo;
    private String direccion;
    private Date   fechaRegistro;

    // ── Constructor vacío ──
    public Persona() {}

    // ── Constructor completo (sin id ni fecha_registro) ──
    public Persona(String cedula, String nombre, String apellido,
                   int edad, Date fechaNac, String genero,
                   String telefono, String correo, String direccion) {
        this.cedula    = cedula;
        this.nombre    = nombre;
        this.apellido  = apellido;
        this.edad      = edad;
        this.fechaNac  = fechaNac;
        this.genero    = genero;
        this.telefono  = telefono;
        this.correo    = correo;
        this.direccion = direccion;
    }

    // ── Getters y Setters ──

    public int getIdPersona()           { return idPersona; }
    public void setIdPersona(int id)    { this.idPersona = id; }

    public String getCedula()           { return cedula; }
    public void setCedula(String c)     { this.cedula = c; }

    public String getNombre()           { return nombre; }
    public void setNombre(String n)     { this.nombre = n; }

    public String getApellido()         { return apellido; }
    public void setApellido(String a)   { this.apellido = a; }

    public int getEdad()                { return edad; }
    public void setEdad(int e)          { this.edad = e; }

    public Date getFechaNac()           { return fechaNac; }
    public void setFechaNac(Date f)     { this.fechaNac = f; }

    public String getGenero()           { return genero; }
    public void setGenero(String g)     { this.genero = g; }

    public String getTelefono()         { return telefono; }
    public void setTelefono(String t)   { this.telefono = t; }

    public String getCorreo()           { return correo; }
    public void setCorreo(String c)     { this.correo = c; }

    public String getDireccion()        { return direccion; }
    public void setDireccion(String d)  { this.direccion = d; }

    public Date getFechaRegistro()          { return fechaRegistro; }
    public void setFechaRegistro(Date fr)   { this.fechaRegistro = fr; }

    @Override
    public String toString() {
        return cedula + " - " + nombre + " " + apellido;
    }
}
