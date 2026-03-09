/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
import com.practica.practica1_2026.dao.SucursalDAO;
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

public class PantallaSucursales extends JFrame {
    private Usuario superAdmin;
    private SucursalDAO sucursalDAO;
    private DefaultTableModel modelo;

    public PantallaSucursales(Usuario superAdmin) {
        this.superAdmin = superAdmin;
        this.sucursalDAO = new SucursalDAO();
        setTitle("Gestionar Sucursales");
        setSize(620, 420);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargar();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("🏪 Sucursales", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[] cols = {"ID", "Nombre", "Dirección", "Estado"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(28);
        tabla.setSelectionBackground(new Color(80, 30, 120));
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getColumnModel().getColumn(0).setMaxWidth(50);
        tabla.getColumnModel().getColumn(3).setMaxWidth(80);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnAgregar = crearBtn("+ Nueva Sucursal", new Color(80, 30, 120));
        JButton btnEditar = crearBtn("✎ Editar", Estilos.AZUL_INFO);
        JButton btnCerrar = crearBtn("← Cerrar", Estilos.FONDO_PANEL);

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> dialogoAgregar());
        btnEditar.addActionListener(e -> dialogoEditar(tabla));
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (Sucursal s : sucursalDAO.obtenerTodas()) {
            modelo.addRow(new Object[]{s.getIdSucursal(), s.getNombre(), s.getDireccion(), s.isActiva() ? "Activa" : "Inactiva"});
        }
    }

    private void dialogoAgregar() {
        JTextField txtNombre = new JTextField(20);
        JTextField txtDir = new JTextField(20);
        JPanel p = new JPanel(new GridLayout(2, 2, 8, 8));
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Direccion:")); p.add(txtDir);
        if (JOptionPane.showConfirmDialog(this, p, "Nueva Sucursal", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            Sucursal s = new Sucursal();
            s.setNombre(txtNombre.getText().trim());
            s.setDireccion(txtDir.getText().trim());
            s.setActiva(true);
            if (sucursalDAO.guardar(s)) { JOptionPane.showMessageDialog(this, "Sucursal creada."); cargar(); }
        }
    }

    private void dialogoEditar(JTable tabla) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona una sucursal."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        JTextField txtNombre = new JTextField((String) modelo.getValueAt(fila, 1), 20);
        JTextField txtDir = new JTextField((String) modelo.getValueAt(fila, 2), 20);
        JPanel p = new JPanel(new GridLayout(2, 2, 8, 8));
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Direccion:")); p.add(txtDir);
        if (JOptionPane.showConfirmDialog(this, p, "Editar Sucursal", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            Sucursal s = new Sucursal(id, txtNombre.getText().trim(), txtDir.getText().trim(), true);
            if (sucursalDAO.actualizar(s)) cargar();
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
