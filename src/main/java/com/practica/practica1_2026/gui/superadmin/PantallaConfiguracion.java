/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
import com.practica.practica1_2026.dao.ConfiguracionDAO;
import com.practica.practica1_2026.modelo.ConfiguracionJuego;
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

public class PantallaConfiguracion extends JFrame {

    private Usuario superAdmin;
    private ConfiguracionDAO configDAO;
    private DefaultTableModel modelo;
    private List<ConfiguracionJuego> configs;

    public PantallaConfiguracion(Usuario superAdmin) {
        this.superAdmin = superAdmin;
        this.configDAO = new ConfiguracionDAO();
        setTitle("Configuracion del Juego");
        setSize(680, 460);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargar();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("⚙ Parámetros del Juego", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        JLabel lblAviso = new JLabel("<html><center>⚠ Los cambios aplican para todas las sucursales. Reinicia la app para ver cambios.</center></html>", SwingConstants.CENTER);
        lblAviso.setFont(Estilos.FUENTE_PEQUENA);
        lblAviso.setForeground(Estilos.NARANJA);
        lblAviso.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.setBackground(Estilos.FONDO_OSCURO);
        panelNorte.add(lblTitulo, BorderLayout.NORTH);
        panelNorte.add(lblAviso, BorderLayout.CENTER);

        String[] cols = {"Clave", "Valor Actual", "Descripcion"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setSelectionBackground(new Color(100, 60, 0));
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getColumnModel().getColumn(1).setMaxWidth(100);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnEditar = crearBtn("✎ Modificar valor", Estilos.NARANJA);
        JButton btnCerrar = crearBtn("← Cerrar", Estilos.FONDO_PANEL);

        panelBotones.add(btnEditar);
        panelBotones.add(btnCerrar);

        add(panelNorte, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona un parametro para editar."); return; }

            ConfiguracionJuego config = configs.get(fila);
            String nuevoValor = JOptionPane.showInputDialog(this,
                "Nuevo valor para '" + config.getClave() + "':\n(" + config.getDescripcion() + ")",
                config.getValor());

            if (nuevoValor != null && !nuevoValor.trim().isEmpty()) {
                try {
                    Integer.parseInt(nuevoValor.trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "El valor debe ser un numero entero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (configDAO.actualizarValor(config.getClave(), nuevoValor.trim())) {
                    JOptionPane.showMessageDialog(this, "Valor actualizado correctamente.");
                    cargar();
                }
            }
        });

        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargar() {
        modelo.setRowCount(0);
        configs = configDAO.obtenerTodos();
        for (ConfiguracionJuego c : configs) {
            modelo.addRow(new Object[]{c.getClave(), c.getValor(), c.getDescripcion()});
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
