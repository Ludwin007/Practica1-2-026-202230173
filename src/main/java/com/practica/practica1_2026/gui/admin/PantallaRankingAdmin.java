/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.admin;
import com.practica.practica1_2026.dao.PartidaDAO;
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

public class PantallaRankingAdmin extends JFrame {

    private Usuario admin;
    private PartidaDAO partidaDAO;

    public PantallaRankingAdmin(Usuario admin) {
        this.admin = admin;
        this.partidaDAO = new PartidaDAO();
        setTitle("Ranking - " + admin.getSucursal().getNombre());
        setSize(520, 420);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("🏆 Ranking de Jugadores", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.AMARILLO_QUESO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));

        String[] cols = {"Posicion", "Jugador", "Mejor Puntaje", "Total Partidas"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Object[]> ranking = partidaDAO.obtenerRankingSucursal(admin.getSucursal().getIdSucursal());
        int pos = 1;
        for (Object[] fila : ranking) {
            String medalla = pos == 1 ? "🥇 1" : pos == 2 ? "🥈 2" : pos == 3 ? "🥉 3" : String.valueOf(pos);
            modelo.addRow(new Object[]{medalla, fila[0], fila[1], fila[2]});
            pos++;
        }

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(28);
        tabla.setSelectionBackground(Estilos.ROJO_PIZZA);
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Estilos.FONDO_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(Estilos.FONDO_PANEL);
        btnCerrar.setForeground(Color.WHITE);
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