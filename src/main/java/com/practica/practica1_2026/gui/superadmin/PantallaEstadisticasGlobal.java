/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
import com.practica.practica1_2026.dao.PartidaDAO;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import com.practica.practica1_2026.util.ExportadorCSV;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class PantallaEstadisticasGlobal extends JFrame {

    private Usuario superAdmin;
    private PartidaDAO partidaDAO;
    private DefaultTableModel modelo;
    private List<Object[]> datos;

    public PantallaEstadisticasGlobal(Usuario superAdmin) {
        this(superAdmin, false);
    }

    public PantallaEstadisticasGlobal(Usuario superAdmin, boolean exportar) {
        this.superAdmin = superAdmin;
        this.partidaDAO = new PartidaDAO();
        setTitle("Estadisticas Globales");
        setSize(880, 480);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargar();
        if (exportar) exportar();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("📊 Estadísticas Globales - Todas las Sucursales", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[] cols = {"Jugador", "Fecha", "Puntaje", "Completados", "Cancelados", "No entregados", "Nivel"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setSelectionBackground(new Color(50, 20, 80));
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnExportar = new JButton("📁 Exportar CSV");
        btnExportar.setBackground(Estilos.VERDE_OK);
        btnExportar.setForeground(Color.WHITE);
        btnExportar.setFocusPainted(false);
        btnExportar.setBorderPainted(false);
        btnExportar.addActionListener(e -> exportar());

        JButton btnCerrar = new JButton("← Cerrar");
        btnCerrar.setBackground(Estilos.FONDO_PANEL);
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.addActionListener(e -> dispose());

        panelBotones.add(btnExportar);
        panelBotones.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargar() {
        modelo.setRowCount(0);
        datos = obtenerEstadisticasGlobal();
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }

    private List<Object[]> obtenerEstadisticasGlobal() {
        return new java.util.ArrayList<>();
    }

    private void exportar() {
        if (datos == null || datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para exportar.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String[] enc = {"Jugador", "Fecha", "Puntaje", "Completados", "Cancelados", "No entregados", "Nivel"};
        ExportadorCSV.exportar(enc, datos, this, "estadisticas_globales");
    }
}
