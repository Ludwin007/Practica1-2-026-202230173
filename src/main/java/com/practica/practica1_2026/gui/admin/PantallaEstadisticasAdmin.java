/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.admin;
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

public class PantallaEstadisticasAdmin extends JFrame {

    private Usuario admin;
    private PartidaDAO partidaDAO;
    private DefaultTableModel modelo;
    private List<Object[]> datos;
    private boolean exportarAlAbrir;

    public PantallaEstadisticasAdmin(Usuario admin) {
        this(admin, false);
    }

    public PantallaEstadisticasAdmin(Usuario admin, boolean exportarAlAbrir) {
        this.admin = admin;
        this.exportarAlAbrir = exportarAlAbrir;
        this.partidaDAO = new PartidaDAO();
        setTitle("Estadisticas - " + admin.getSucursal().getNombre());
        setSize(850, 480);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
        cargarDatos();

        if (exportarAlAbrir) {
            exportar();
        }
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("📊 Estadísticas de Partidas", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        String[] columnas = {"Jugador", "Fecha", "Puntaje", "Completados", "Cancelados", "No entregados", "Nivel"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setSelectionBackground(Estilos.ROJO_PIZZA);
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getTableHeader().setFont(Estilos.FUENTE_PEQUENA);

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
        btnCerrar.setForeground(Estilos.TEXTO_CLARO);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.addActionListener(e -> dispose());

        panelBotones.add(btnExportar);
        panelBotones.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        datos = partidaDAO.obtenerEstadisticasSucursal(admin.getSucursal().getIdSucursal());
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }

    private void exportar() {
        if (datos == null || datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para exportar.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String[] encabezados = {"Jugador", "Fecha", "Puntaje", "Completados", "Cancelados", "No entregados", "Nivel"};
        ExportadorCSV.exportar(encabezados, datos, this, "estadisticas_" + admin.getSucursal().getNombre());
    }
}
