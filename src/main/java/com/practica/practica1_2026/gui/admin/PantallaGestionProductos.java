/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.admin;
import com.practica.practica1_2026.dao.ProductoDAO;
import com.practica.practica1_2026.modelo.Producto;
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

public class PantallaGestionProductos extends JFrame {

    private Usuario admin;
    private ProductoDAO productoDAO;
    private DefaultTableModel modelo;
    private JTable tabla;

    public PantallaGestionProductos(Usuario admin) {
        this.admin = admin;
        this.productoDAO = new ProductoDAO();
        setTitle("Gestionar Productos - " + admin.getSucursal().getNombre());
        setSize(700, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargarProductos();
    }

    private void construirUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("🍕 Gestión de Productos del Menú", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[] columnas = {"ID", "Nombre", "Descripcion", "Precio (Q)", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(28);
        tabla.setSelectionBackground(Estilos.ROJO_PIZZA);
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getColumnModel().getColumn(0).setMaxWidth(50);
        tabla.getColumnModel().getColumn(3).setMaxWidth(90);
        tabla.getColumnModel().getColumn(4).setMaxWidth(80);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnAgregar = crearBoton("+ Agregar", Estilos.VERDE_OK);
        JButton btnEditar = crearBoton("✎ Editar", Estilos.AZUL_INFO);
        JButton btnDesactivar = crearBoton("✗ Desactivar", new Color(130, 50, 50));
        JButton btnActivar = crearBoton("✓ Activar", new Color(50, 100, 50));
        JButton btnCerrar = crearBoton("← Volver", Estilos.FONDO_PANEL);

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnDesactivar);
        panelBotones.add(btnActivar);
        panelBotones.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> dialogoAgregar());
        btnEditar.addActionListener(e -> dialogoEditar());
        btnDesactivar.addActionListener(e -> desactivarProducto());
        btnActivar.addActionListener(e -> activarProducto());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargarProductos() {
        modelo.setRowCount(0);
        List<Producto> lista = productoDAO.obtenerTodosPorSucursal(admin.getSucursal().getIdSucursal());
        for (Producto p : lista) {
            modelo.addRow(new Object[]{
                p.getIdProducto(),
                p.getNombre(),
                p.getDescripcion(),
                String.format("Q%.2f", p.getPrecio()),
                p.isActivo() ? "Activo" : "Inactivo"
            });
        }
    }

    private void dialogoAgregar() {
        JTextField txtNombre = new JTextField(20);
        JTextField txtDesc = new JTextField(20);
        JTextField txtPrecio = new JTextField(10);

        estilizarCampo(txtNombre);
        estilizarCampo(txtDesc);
        estilizarCampo(txtPrecio);

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Descripcion:")); panel.add(txtDesc);
        panel.add(new JLabel("Precio (Q):")); panel.add(txtPrecio);

        int res = JOptionPane.showConfirmDialog(this, panel, "Nuevo Producto", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String nombre = txtNombre.getText().trim();
            String desc = txtDesc.getText().trim();
            String precioStr = txtPrecio.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double precio = 0;
            try { precio = Double.parseDouble(precioStr); } catch (NumberFormatException e) { precio = 0; }

            Producto nuevo = new Producto();
            nuevo.setNombre(nombre);
            nuevo.setDescripcion(desc);
            nuevo.setPrecio(precio);
            nuevo.setSucursal(admin.getSucursal());
            nuevo.setActivo(true);

            if (productoDAO.guardar(nuevo)) {
                JOptionPane.showMessageDialog(this, "Producto agregado exitosamente.");
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dialogoEditar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona un producto para editar."); return; }

        int id = (int) modelo.getValueAt(fila, 0);
        String nombreActual = (String) modelo.getValueAt(fila, 1);
        String descActual = (String) modelo.getValueAt(fila, 2);
        String precioStr = ((String) modelo.getValueAt(fila, 3)).replace("Q", "").trim();

        JTextField txtNombre = new JTextField(nombreActual, 20);
        JTextField txtDesc = new JTextField(descActual, 20);
        JTextField txtPrecio = new JTextField(precioStr, 10);

        estilizarCampo(txtNombre);
        estilizarCampo(txtDesc);
        estilizarCampo(txtPrecio);

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Descripcion:")); panel.add(txtDesc);
        panel.add(new JLabel("Precio (Q):")); panel.add(txtPrecio);

        int res = JOptionPane.showConfirmDialog(this, panel, "Editar Producto", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            Producto p = new Producto();
            p.setIdProducto(id);
            p.setNombre(txtNombre.getText().trim());
            p.setDescripcion(txtDesc.getText().trim());
            try { p.setPrecio(Double.parseDouble(txtPrecio.getText().trim())); } catch (Exception e) { p.setPrecio(0); }
            p.setActivo(true);

            if (productoDAO.actualizar(p)) {
                JOptionPane.showMessageDialog(this, "Producto actualizado.");
                cargarProductos();
            }
        }
    }

    private void desactivarProducto() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona un producto."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        if (JOptionPane.showConfirmDialog(this, "¿Desactivar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (productoDAO.desactivar(id)) cargarProductos();
        }
    }

    private void activarProducto() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona un producto."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        Producto p = new Producto();
        p.setIdProducto(id);
        p.setNombre((String) modelo.getValueAt(fila, 1));
        p.setDescripcion((String) modelo.getValueAt(fila, 2));
        p.setPrecio(0);
        p.setActivo(true);
        if (productoDAO.actualizar(p)) cargarProductos();
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(Estilos.FUENTE_PEQUENA);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void estilizarCampo(JTextField tf) {
        tf.setBackground(new Color(55, 55, 60));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
    }
}
