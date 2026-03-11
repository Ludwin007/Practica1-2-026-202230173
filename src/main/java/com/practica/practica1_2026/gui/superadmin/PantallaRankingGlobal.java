/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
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

public class PantallaRankingGlobal extends JFrame {

    private Usuario superAdmin;
    private PartidaDAO partidaDAO;

    public PantallaRankingGlobal(Usuario superAdmin) {
        this.superAdmin = superAdmin;
        this.partidaDAO = new PartidaDAO();
        setTitle("Ranking Global");
        setSize(620, 460);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Ranking Global - Todos los Jugadores", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.AMARILLO_QUESO);
        lblTitulo.setBackground(Estilos.FONDO_PANEL);
        lblTitulo.setOpaque(true);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));

        String[] cols = {"#", "Jugador", "Sucursal", "Mejor Puntaje", "Partidas"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Object[]> ranking = partidaDAO.obtenerRankingGlobal();
        int pos = 1;
        for (Object[] fila : ranking) {
            String medalla = pos == 1 ? "#1" : pos == 2 ? "#2" : pos == 3 ? "#3" : String.valueOf(pos);
            modelo.addRow(new Object[]{medalla, fila[0], fila[1], fila[2], fila[3]});
            pos++;
        }

        JTable tabla = new JTable(modelo);
        tabla.setBackground(Estilos.FONDO_CARD);
        tabla.setForeground(Estilos.TEXTO_CLARO);
        tabla.setGridColor(new Color(60, 60, 65));
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.setRowHeight(28);
        tabla.setSelectionBackground(new Color(100, 80, 0));
        tabla.getTableHeader().setBackground(Estilos.FONDO_PANEL);
        tabla.getTableHeader().setForeground(Estilos.TEXTO_GRIS);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        tabla.getColumnModel().getColumn(3).setMaxWidth(110);
        tabla.getColumnModel().getColumn(4).setMaxWidth(80);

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