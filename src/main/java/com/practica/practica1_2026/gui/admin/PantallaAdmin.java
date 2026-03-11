/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.admin;
import com.practica.practica1_2026.gui.comun.PantallaLogin;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ludwi
 */

public class PantallaAdmin extends JFrame {

    private Usuario admin;

    public PantallaAdmin(Usuario admin) {
        this.admin = admin;
        configurarVentana();
        construirUI();
    }

    private void configurarVentana() {
        setTitle("Pizza Express Tycoon - Panel Admin");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JPanel barraSup = new JPanel(new BorderLayout());
        barraSup.setBackground(Estilos.ROJO_PIZZA);
        barraSup.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel panelInfo = new JPanel();
        panelInfo.setBackground(Estilos.ROJO_PIZZA);
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));

        JLabel lblNombre = new JLabel("Admin: " + admin.getNombreCompleto());
        lblNombre.setFont(Estilos.FUENTE_SUBTITULO);
        lblNombre.setForeground(Color.WHITE);

        JLabel lblSucursal = new JLabel(admin.getSucursal() != null ? admin.getSucursal().getNombre() : "Sin sucursal");
        lblSucursal.setFont(Estilos.FUENTE_PEQUENA);
        lblSucursal.setForeground(Estilos.AMARILLO_QUESO);

        panelInfo.add(lblNombre);
        panelInfo.add(lblSucursal);

        JButton btnSalir = new JButton("Cerrar sesion");
        btnSalir.setBackground(Estilos.ROJO_OSCURO);
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.addActionListener(e -> {
            dispose();
            new PantallaLogin().setVisible(true);
        });

        barraSup.add(panelInfo, BorderLayout.WEST);
        barraSup.add(btnSalir, BorderLayout.EAST);

        JPanel panelOpciones = new JPanel(new GridLayout(2, 2, 15, 15));
        panelOpciones.setBackground(Estilos.FONDO_OSCURO);
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        panelOpciones.add(crearTarjeta("GE","Gestionar Productos",
            "Crear, editar y desactivar items del menu",
            Estilos.ROJO_PIZZA, e -> abrirGestionProductos()));

        panelOpciones.add(crearTarjeta("EST", "Estadisticas",
            "Ver estadisticas de partidas de la sucursal",
            Estilos.AZUL_INFO, e -> abrirEstadisticas()));

        panelOpciones.add(crearTarjeta("RANK", "Ranking",
            "Ver el ranking de jugadores de la sucursal",
            new Color(180, 130, 20), e -> abrirRanking()));

        panelOpciones.add(crearTarjeta("EXP", "Exportar CSV",
            "Exportar reportes de estadisticas a archivo",
            Estilos.VERDE_OK, e -> exportarCSV()));

        add(barraSup, BorderLayout.NORTH);
        add(panelOpciones, BorderLayout.CENTER);
    }

    private JPanel crearTarjeta(String emoji, String titulo, String desc, Color color, java.awt.event.ActionListener listener) {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(Estilos.FONDO_CARD);
        tarjeta.setBorder(BorderFactory.createLineBorder(color, 2));
        tarjeta.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel contenido = new JPanel();
        contenido.setBackground(Estilos.FONDO_CARD);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblEmoji = new JLabel(emoji, SwingConstants.CENTER);
        lblEmoji.setFont(new Font("Arial", Font.PLAIN, 36));
        lblEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblDesc = new JLabel("<html><center>" + desc + "</center></html>", SwingConstants.CENTER);
        lblDesc.setFont(Estilos.FUENTE_PEQUENA);
        lblDesc.setForeground(Estilos.TEXTO_GRIS);
        lblDesc.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btn = new JButton("Abrir");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(listener);

        contenido.add(lblEmoji);
        contenido.add(Box.createRigidArea(new Dimension(0, 8)));
        contenido.add(lblTitulo);
        contenido.add(Box.createRigidArea(new Dimension(0, 5)));
        contenido.add(lblDesc);
        contenido.add(Box.createRigidArea(new Dimension(0, 12)));
        contenido.add(btn);

        tarjeta.add(contenido, BorderLayout.CENTER);
        return tarjeta;
    }

    private void abrirGestionProductos() {
        new PantallaGestionProductos(admin).setVisible(true);
    }

    private void abrirEstadisticas() {
        new PantallaEstadisticasAdmin(admin).setVisible(true);
    }

    private void abrirRanking() {
        new PantallaRankingAdmin(admin).setVisible(true);
    }

    private void exportarCSV() {
        new PantallaEstadisticasAdmin(admin, true).setVisible(true);
    }
}
