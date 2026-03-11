/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.jugador;
import com.practica.practica1_2026.dao.PartidaDAO;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class PantallaRankingJugador extends JDialog {

    private Usuario jugador;
    private PartidaDAO partidaDAO;

    public PantallaRankingJugador(Usuario jugador) {
        super((java.awt.Frame) null, true);
        this.jugador = jugador;
        this.partidaDAO = new PartidaDAO();
        setTitle("🏆 Ranking - " + jugador.getSucursal().getNombre());
        setSize(500, 420);
        setLocationRelativeTo(null);
        setModal(true);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Ranking de la Sucursal", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_TITULO);
        lblTitulo.setForeground(Estilos.AMARILLO_QUESO);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);

        String[] columnas = {"#", "Jugador", "Mejor Puntaje", "Partidas"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Object[]> ranking = partidaDAO.obtenerRankingSucursal(jugador.getSucursal().getIdSucursal());
        int pos = 1;
        for (Object[] fila : ranking) {
            String medalla = pos == 1 ? "#1" : pos == 2 ? "#2" : pos == 3 ? "#3" : String.valueOf(pos);
            modelo.addRow(new Object[]{medalla, fila[0], fila[1], fila[2]});
            pos++;
        }

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(30);
        tabla.setSelectionBackground(Estilos.ROJO_PIZZA);
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getTableHeader().setFont(Estilos.FUENTE_PEQUENA);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        center.setBackground(Estilos.FONDO_CARD);
        center.setForeground(Estilos.TEXTO_CLARO);
        tabla.getColumnModel().getColumn(0).setCellRenderer(center);
        tabla.getColumnModel().getColumn(2).setCellRenderer(center);
        tabla.getColumnModel().getColumn(3).setCellRenderer(center);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(Estilos.FONDO_PANEL);
        btnCerrar.setForeground(Estilos.TEXTO_CLARO);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.addActionListener(e -> dispose());
        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(Estilos.FONDO_OSCURO);
        panelBoton.add(btnCerrar);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }
}