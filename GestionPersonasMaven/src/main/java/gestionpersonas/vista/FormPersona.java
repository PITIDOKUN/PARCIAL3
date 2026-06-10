package gestionpersonas.vista;

import gestionpersonas.conexion.Conexion;
import gestionpersonas.dao.PersonaDAO;
import gestionpersonas.modelo.Persona;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Formulario principal - GestionPersonas
 * Swing GUI con CRUD completo y reporte desde VIEW Oracle.
 * Arquitectura: Vista --> DAO --> BD Oracle
 */
public class FormPersona extends JFrame {

    private final PersonaDAO dao = new PersonaDAO();

    // Campos del formulario
    private JTextField txtCedula, txtNombre, txtApellido, txtEdad,
                       txtFechaNac, txtTelefono, txtCorreo, txtDireccion;
    private JComboBox<String> cmbGenero;

    // Tabla
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    private final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

    public FormPersona() {
        initUI();
        cargarTabla();
    }

    private void initUI() {
        setTitle("Gestión de Personas — Oracle SQL*Plus + NetBeans");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 247, 250));

        add(crearPanelTitulo(),     BorderLayout.NORTH);
        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelTabla(),      BorderLayout.CENTER);
        add(crearPanelBotones(),    BorderLayout.SOUTH);
    }

    private JPanel crearPanelTitulo() {
        JPanel p = new JPanel();
        p.setBackground(new Color(33, 97, 140));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lbl = new JLabel("Sistema de Gestión de Personas");
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        p.add(lbl);
        return p;
    }

    private JPanel crearPanelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(33, 97, 140), 1),
            "Datos de la Persona"));
        p.setBackground(Color.WHITE);
        p.setPreferredSize(new Dimension(300, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        String[] labels = {
            "Cédula:", "Nombre:", "Apellido:", "Edad:",
            "Fecha Nac (dd/MM/yyyy):", "Género:",
            "Teléfono:", "Correo:", "Dirección:"
        };

        txtCedula    = new JTextField(15);
        txtNombre    = new JTextField(15);
        txtApellido  = new JTextField(15);
        txtEdad      = new JTextField(15);
        txtFechaNac  = new JTextField(15);
        cmbGenero    = new JComboBox<>(new String[]{"Masculino", "Femenino", "Otro"});
        txtTelefono  = new JTextField(15);
        txtCorreo    = new JTextField(15);
        txtDireccion = new JTextField(15);

        Component[] campos = {
            txtCedula, txtNombre, txtApellido, txtEdad,
            txtFechaNac, cmbGenero, txtTelefono, txtCorreo, txtDireccion
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            p.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            p.add(campos[i], gbc);
        }
        return p;
    }

    private JPanel crearPanelTabla() {
        String[] cols = {"ID", "Cédula", "Nombre", "Apellido", "Edad", "Fecha Nac", "Género", "Teléfono"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(22);
        tabla.setSelectionBackground(new Color(174, 214, 241));
        tabla.getTableHeader().setBackground(new Color(33, 97, 140));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { filaSeleccionada(); }
        });

        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(33, 97, 140), 1),
            "Listado de Personas"));
        p.setBackground(Color.WHITE);
        p.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return p;
    }

    private JPanel crearPanelBotones() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        p.setBackground(new Color(236, 240, 241));

        JButton btnGuardar   = crearBtn("Guardar",              new Color(39, 174, 96));
        JButton btnActualizar= crearBtn("Actualizar",           new Color(41, 128, 185));
        JButton btnEliminar  = crearBtn("Eliminar",             new Color(192, 57, 43));
        JButton btnLimpiar   = crearBtn("Limpiar",              new Color(127, 140, 141));
        JButton btnReporte   = crearBtn("Ver Reporte (VIEW)",   new Color(142, 68, 173));
        JButton btnDescargar = crearBtn("Descargar Reporte", new Color(243, 156, 18));

btnDescargar.addActionListener(e -> descargarReporte());

p.add(btnDescargar);

        btnGuardar  .addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar .addActionListener(e -> eliminar());
        btnLimpiar  .addActionListener(e -> limpiar());
        btnReporte  .addActionListener(e -> verReporte());

        p.add(btnGuardar);
        p.add(btnActualizar);
        p.add(btnEliminar);
        p.add(btnLimpiar);
        p.add(btnReporte);
        return p;
    }

    private JButton crearBtn(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ── Acciones ──────────────────────────────────────────────────────────────

    private void guardar() {
        Persona p = leerFormulario();
        if (p == null) return;
        if (dao.insertar(p)) {
            JOptionPane.showMessageDialog(this, "Persona guardada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar. La cédula puede estar duplicada.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        if (idSeleccionado < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona de la tabla.");
            return;
        }
        Persona p = leerFormulario();
        if (p == null) return;
        p.setIdPersona(idSeleccionado);
        if (dao.actualizar(p)) {
            JOptionPane.showMessageDialog(this, "Datos actualizados.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (idSeleccionado < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona de la tabla.");
            return;
        }
        int c = JOptionPane.showConfirmDialog(this, "¿Desea eliminar esta persona?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            if (dao.eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Persona eliminada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiar();
                cargarTabla();
            }
        }
    }

    private void limpiar() {
        txtCedula.setText("");    txtNombre.setText("");
        txtApellido.setText("");  txtEdad.setText("");
        txtFechaNac.setText("");  txtTelefono.setText("");
        txtCorreo.setText("");    txtDireccion.setText("");
        cmbGenero.setSelectedIndex(0);
        idSeleccionado = -1;
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Persona p : dao.listarTodos()) {
            modeloTabla.addRow(new Object[]{
                p.getIdPersona(), p.getCedula(), p.getNombre(), p.getApellido(),
                p.getEdad(),
                p.getFechaNac() != null ? SDF.format(p.getFechaNac()) : "",
                p.getGenero(), p.getTelefono()
            });
        }
    }

    private void filaSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        String cedula  = (String) modeloTabla.getValueAt(fila, 1);
        Persona p = dao.buscarPorCedula(cedula);
        if (p == null) return;
        txtCedula   .setText(p.getCedula());
        txtNombre   .setText(p.getNombre());
        txtApellido .setText(p.getApellido());
        txtEdad     .setText(String.valueOf(p.getEdad()));
        txtFechaNac .setText(p.getFechaNac() != null ? SDF.format(p.getFechaNac()) : "");
        cmbGenero   .setSelectedItem(p.getGenero());
        txtTelefono .setText(p.getTelefono()  != null ? p.getTelefono()  : "");
        txtCorreo   .setText(p.getCorreo()    != null ? p.getCorreo()    : "");
        txtDireccion.setText(p.getDireccion() != null ? p.getDireccion() : "");
    }

    private void verReporte() {
        List<Object[]> datos = dao.obtenerReporte();
        String[] cols = {"Nombre Completo", "Cédula", "Edad", "Fecha Nac",
                         "Género", "Teléfono", "Correo", "Dirección", "Registro"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Object[] fila : datos) m.addRow(fila);

        JTable tReporte = new JTable(m);
        tReporte.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tReporte.setRowHeight(22);
        tReporte.getTableHeader().setBackground(new Color(142, 68, 173));
        tReporte.getTableHeader().setForeground(Color.WHITE);
        tReporte.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        JDialog dlg = new JDialog(this, "Reporte — VW_REPORTE_PERSONAS (VIEW)", true);
        dlg.setSize(1000, 400);
        dlg.setLocationRelativeTo(this);
        dlg.add(new JScrollPane(tReporte));
        dlg.setVisible(true);
    }

    private Persona leerFormulario() {
        String cedula = txtCedula.getText().trim();
        String nombre = txtNombre.getText().trim();
        String ape    = txtApellido.getText().trim();
        String edadS  = txtEdad.getText().trim();
        String fechaS = txtFechaNac.getText().trim();
        String genero = (String) cmbGenero.getSelectedItem();
        String tel    = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String dir    = txtDireccion.getText().trim();

        if (cedula.isEmpty() || nombre.isEmpty() || ape.isEmpty() || edadS.isEmpty() || fechaS.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Cédula, Nombre, Apellido, Edad y Fecha son obligatorios.",
                "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int edad;
        Date fechaNac;
        try {
            edad = Integer.parseInt(edadS);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edad debe ser un número entero.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try {
            fechaNac = SDF.parse(fechaS);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha: dd/MM/yyyy", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new Persona(cedula, nombre, ape, edad, fechaNac, genero, tel, correo, dir);
    }
        private void descargarReporte() {

        List<Object[]> datos = dao.obtenerReporte();

        if (datos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay datos para exportar.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar Reporte");

        int opcion = chooser.showSaveDialog(this);

        if (opcion == JFileChooser.APPROVE_OPTION) {

            File archivo = chooser.getSelectedFile();

            if (!archivo.getName().toLowerCase().endsWith(".csv")) {
                archivo = new File(archivo.getAbsolutePath() + ".csv");
            }

            try (FileWriter writer = new FileWriter(archivo)) {

                writer.append("Nombre Completo,Cedula,Edad,Fecha Nac,Genero,Telefono,Correo,Direccion,Registro\n");

                for (Object[] fila : datos) {

                    for (int i = 0; i < fila.length; i++) {

                        String valor = fila[i] != null ? fila[i].toString() : "";

                        writer.append("\"")
                              .append(valor.replace("\"", "\"\""))
                              .append("\"");

                        if (i < fila.length - 1) {
                            writer.append(",");
                        }
                    }

                    writer.append("\n");
                }

                JOptionPane.showMessageDialog(this,
                        "Reporte exportado correctamente:\n" + archivo.getAbsolutePath(),
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error al exportar el reporte:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // El punto de entrada esta en gestionpersonas.Main
}
