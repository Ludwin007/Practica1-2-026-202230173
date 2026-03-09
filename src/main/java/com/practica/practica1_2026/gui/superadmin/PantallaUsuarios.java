/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
import com.practica.practica1_2026.dao.SucursalDAO;
import com.practica.practica1_2026.dao.UsuarioDAO;
import com.practica.practica1_2026.modelo.Rol;
import com.practica.practica1_2026.modelo.Sucursal;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class PantallaUsuarios extends JFrame {

    private Usuario superAdmin;
    private UsuarioDAO usuarioDAO;
    private SucursalDAO sucursalDAO;
    private DefaultTableModel modelo;

    public PantallaUsuarios(Usuario superAdmin) {
        this.superAdmin = superAdmin;
        this.usuarioDAO = new UsuarioDAO();
        this.sucursalDAO = new SucursalDAO();
        setTitle("Gestionar Usuarios");
        setSize(800, 460);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargar();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("👤 Usuarios del Sistema", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[] cols = {"ID", "Nombre", "Usuario", "Rol", "Sucursal", "Activo"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setSelectionBackground(new Color(30, 60, 130));
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        tabla.getColumnModel().getColumn(5).setMaxWidth(60);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnNuevo = crearBtn("+ Nuevo Usuario", Estilos.VERDE_OK);
        JButton btnAsignar = crearBtn("🏪 Asignar Sucursal", Estilos.AZUL_INFO);
        JButton btnCerrar = crearBtn("← Cerrar", Estilos.FONDO_PANEL);

        panelBotones.add(btnNuevo);
        panelBotones.add(btnAsignar);
        panelBotones.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnNuevo.addActionListener(e -> dialogoNuevoUsuario());
        btnAsignar.addActionListener(e -> dialogoAsignarSucursal(tabla));
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (Usuario u : usuarioDAO.obtenerTodos()) {
            modelo.addRow(new Object[]{
                u.getIdUsuario(),
                u.getNombreCompleto(),
                u.getUsuario(),
                u.getRol().getNombre(),
                u.getSucursal() != null ? u.getSucursal().getNombre() : "N/A",
                u.isActivo() ? "Sí" : "No"
            });
        }
    }

    private void dialogoNuevoUsuario() {
        List<Sucursal> sucursales = sucursalDAO.obtenerTodas();

        JTextField txtNombre = new JTextField(15);
        JTextField txtApellido = new JTextField(15);
        JTextField txtUsuario = new JTextField(15);
        JPasswordField txtPass = new JPasswordField(15);

        String[] rolesOpciones = {"ADMIN_TIENDA", "JUGADOR"};
        JComboBox<String> cmbRol = new JComboBox<>(rolesOpciones);

        String[] nombSucursales = new String[sucursales.size() + 1];
        nombSucursales[0] = "-- Sin sucursal --";
        for (int i = 0; i < sucursales.size(); i++) {
            nombSucursales[i + 1] = sucursales.get(i).getNombre();
        }
        JComboBox<String> cmbSucursal = new JComboBox<>(nombSucursales);

        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Apellido:")); panel.add(txtApellido);
        panel.add(new JLabel("Usuario:")); panel.add(txtUsuario);
        panel.add(new JLabel("Contraseña:")); panel.add(txtPass);
        panel.add(new JLabel("Rol:")); panel.add(cmbRol);
        panel.add(new JLabel("Sucursal:")); panel.add(cmbSucursal);

        int res = JOptionPane.showConfirmDialog(this, panel, "Nuevo Usuario", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) return;

        String nombreU = txtUsuario.getText().trim();
        if (nombreU.isEmpty()) { JOptionPane.showMessageDialog(this, "El usuario no puede estar vacio."); return; }
        if (usuarioDAO.existeUsuario(nombreU)) {
            JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario nuevo = new Usuario();
        nuevo.setNombre(txtNombre.getText().trim());
        nuevo.setApellido(txtApellido.getText().trim());
        nuevo.setUsuario(nombreU);
        nuevo.setContrasena(new String(txtPass.getPassword()).trim());

        Rol rol = new Rol();
        String rolNombre = (String) cmbRol.getSelectedItem();
        rol.setNombre(rolNombre);
        rol.setIdRol(rolNombre.equals("ADMIN_TIENDA") ? 2 : 3);
        nuevo.setRol(rol);

        int idxSuc = cmbSucursal.getSelectedIndex();
        if (idxSuc > 0) {
            nuevo.setSucursal(sucursales.get(idxSuc - 1));
        }

        if (usuarioDAO.registrarUsuario(nuevo)) {
            JOptionPane.showMessageDialog(this, "Usuario creado exitosamente.");
            cargar();
        } else {
            JOptionPane.showMessageDialog(this, "Error al crear el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dialogoAsignarSucursal(JTable tabla) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona un usuario."); return; }
        int idUsuario = (int) modelo.getValueAt(fila, 0);

        List<Sucursal> sucursales = sucursalDAO.obtenerTodas();
        String[] opciones = sucursales.stream().map(Sucursal::getNombre).toArray(String[]::new);
        String eleccion = (String) JOptionPane.showInputDialog(this, "Selecciona la sucursal:", "Asignar Sucursal",
            JOptionPane.PLAIN_MESSAGE, null, opciones, opciones.length > 0 ? opciones[0] : null);

        if (eleccion != null) {
            Sucursal elegida = sucursales.stream().filter(s -> s.getNombre().equals(eleccion)).findFirst().orElse(null);
            if (elegida != null && usuarioDAO.asignarSucursal(idUsuario, elegida.getIdSucursal())) {
                JOptionPane.showMessageDialog(this, "Sucursal asignada correctamente.");
                cargar();
            }
        }
    }

    private JButton crearBtn(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(Estilos.FUENTE_PEQUENA);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}

