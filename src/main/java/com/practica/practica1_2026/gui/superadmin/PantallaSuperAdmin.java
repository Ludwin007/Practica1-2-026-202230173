/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.superadmin;
import com.practica.practica1_2026.gui.comun.PantallaLogin;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ludwi
 */

public class PantallaSuperAdmin extends JFrame {
    private Usuario superAdmin;
    public PantallaSuperAdmin(Usuario superAdmin) {
        this.superAdmin = superAdmin;
        setTitle("Pizza Express Tycoon - Super Admin");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
        construirUI();
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JPanel barraSup = new JPanel(new BorderLayout());
        barraSup.setBackground(new Color(50, 20, 80));
        barraSup.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel lblTitulo = new JLabel("Panel Super Administrador");
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblUser = new JLabel(superAdmin.getNombreCompleto() + " | Acceso Global");
        lblUser.setFont(Estilos.FUENTE_PEQUENA);
        lblUser.setForeground(new Color(190, 150, 255));

        JPanel pInfo = new JPanel();
        pInfo.setBackground(new Color(50, 20, 80));
        pInfo.setLayout(new BoxLayout(pInfo, BoxLayout.Y_AXIS));
        pInfo.add(lblTitulo);
        pInfo.add(lblUser);

        JButton btnSalir = new JButton("Cerrar sesion");
        btnSalir.setBackground(new Color(70, 30, 100));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.addActionListener(e -> { dispose(); new PantallaLogin().setVisible(true); });

        barraSup.add(pInfo, BorderLayout.WEST);
        barraSup.add(btnSalir, BorderLayout.EAST);

        JPanel panelGrid = new JPanel(new GridLayout(2, 3, 15, 15));
        panelGrid.setBackground(Estilos.FONDO_OSCURO);
        panelGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelGrid.add(crearTarjeta("SUC", "Sucursales", "Crear y modificar sucursales", new Color(80, 30, 120),
            e -> new PantallaSucursales(superAdmin).setVisible(true)));

        panelGrid.add(crearTarjeta("", "Usuarios", "Registrar y asignar usuarios", new Color(30, 60, 130),
            e -> new PantallaUsuarios(superAdmin).setVisible(true)));

        panelGrid.add(crearTarjeta("CONFIG", "Configuracion", "Ajustar parametros del juego", new Color(100, 60, 0),
            e -> new PantallaConfiguracion(superAdmin).setVisible(true)));

        panelGrid.add(crearTarjeta("EST", "Estadisticas Globales", "Ver stats de todas las sucursales", new Color(20, 80, 60),
            e -> new PantallaEstadisticasGlobal(superAdmin).setVisible(true)));

        panelGrid.add(crearTarjeta("#1", "Ranking Global", "Ver el ranking general de todos los jugadores", new Color(100, 80, 0),
            e -> new PantallaRankingGlobal(superAdmin).setVisible(true)));

        panelGrid.add(crearTarjeta("", "Exportar CSV Global", "Exportar estadisticas globales", new Color(30, 80, 30),
            e -> new PantallaEstadisticasGlobal(superAdmin, true).setVisible(true)));

        add(barraSup, BorderLayout.NORTH);
        add(panelGrid, BorderLayout.CENTER);
    }

    private JPanel crearTarjeta(String emoji, String titulo, String desc, Color color, java.awt.event.ActionListener listener) {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(Estilos.FONDO_CARD);
        tarjeta.setBorder(BorderFactory.createLineBorder(color, 2));

        JPanel contenido = new JPanel();
        contenido.setBackground(Estilos.FONDO_CARD);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblE = new JLabel(emoji, SwingConstants.CENTER);
        lblE.setFont(new Font("Arial", Font.PLAIN, 30));
        lblE.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblT = new JLabel(titulo, SwingConstants.CENTER);
        lblT.setFont(Estilos.FUENTE_NORMAL);
        lblT.setForeground(Estilos.TEXTO_CLARO);
        lblT.setFont(new Font("Arial", Font.BOLD, 13));
        lblT.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblD = new JLabel("<html><center>" + desc + "</center></html>", SwingConstants.CENTER);
        lblD.setFont(Estilos.FUENTE_PEQUENA);
        lblD.setForeground(Estilos.TEXTO_GRIS);
        lblD.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btn = new JButton("Abrir");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(listener);

        contenido.add(lblE);
        contenido.add(Box.createRigidArea(new Dimension(0, 5)));
        contenido.add(lblT);
        contenido.add(Box.createRigidArea(new Dimension(0, 4)));
        contenido.add(lblD);
        contenido.add(Box.createRigidArea(new Dimension(0, 10)));
        contenido.add(btn);

        tarjeta.add(contenido, BorderLayout.CENTER);
        return tarjeta;
    }
}
