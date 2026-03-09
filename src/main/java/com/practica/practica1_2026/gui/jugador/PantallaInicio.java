/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.jugador;
import com.practica.practica1_2026.dao.PartidaDAO;
import com.practica.practica1_2026.gui.comun.PantallaLogin;
import com.practica.practica1_2026.logica.LogicaJuego;
import com.practica.practica1_2026.modelo.Partida;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author ludwi
 */

public class PantallaInicio extends JFrame {

    private Usuario jugador;
    private PartidaDAO partidaDAO;

    public PantallaInicio(Usuario jugador) {
        this.jugador = jugador;
        this.partidaDAO = new PartidaDAO();
        configurarVentana();
        construirUI();
    }

    private void configurarVentana() {
        setTitle("Pizza Express Tycoon - Inicio");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
    }

    private void construirUI() {
        setLayout(new BorderLayout(0, 0));

        JPanel barraTop = new JPanel(new BorderLayout());
        barraTop.setBackground(Estilos.ROJO_PIZZA);
        barraTop.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel lblBienvenida = new JLabel("Bienvenido, " + jugador.getNombreCompleto() + " 👋");
        lblBienvenida.setFont(Estilos.FUENTE_SUBTITULO);
        lblBienvenida.setForeground(Color.WHITE);

        JLabel lblSucursal = new JLabel(jugador.getSucursal() != null ? jugador.getSucursal().getNombre() : "Sin sucursal");
        lblSucursal.setFont(Estilos.FUENTE_PEQUENA);
        lblSucursal.setForeground(Estilos.AMARILLO_QUESO);

        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.setBackground(Estilos.ROJO_OSCURO);
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorderPainted(false);
        btnCerrarSesion.setFont(Estilos.FUENTE_PEQUENA);
        btnCerrarSesion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCerrarSesion.addActionListener(e -> {
            dispose();
            new PantallaLogin().setVisible(true);
        });

        JPanel panelInfo = new JPanel();
        panelInfo.setBackground(Estilos.ROJO_PIZZA);
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
        panelInfo.add(lblBienvenida);
        panelInfo.add(lblSucursal);

        barraTop.add(panelInfo, BorderLayout.WEST);
        barraTop.add(btnCerrarSesion, BorderLayout.EAST);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(Estilos.FONDO_OSCURO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEmoji = new JLabel("🍕", SwingConstants.CENTER);
        lblEmoji.setFont(new Font("Arial", Font.PLAIN, 72));
        gbc.gridy = 0;
        panelCentral.add(lblEmoji, gbc);

        JLabel lblTitulo = new JLabel("¿Listo para tu turno?", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_TITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        gbc.gridy = 1;
        panelCentral.add(lblTitulo, gbc);

        JLabel lblDesc = new JLabel("<html><center>Gestiona los pedidos, prepara las pizzas a tiempo<br>y acumula la mayor cantidad de puntos posible.</center></html>", SwingConstants.CENTER);
        lblDesc.setFont(Estilos.FUENTE_NORMAL);
        lblDesc.setForeground(Estilos.TEXTO_GRIS);
        gbc.gridy = 2;
        panelCentral.add(lblDesc, gbc);

        JButton btnIniciar = new JButton("  ▶  INICIAR PARTIDA  ");
        btnIniciar.setBackground(Estilos.VERDE_OK);
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 18));
        btnIniciar.setFocusPainted(false);
        btnIniciar.setBorderPainted(false);
        btnIniciar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnIniciar.setPreferredSize(new Dimension(260, 52));

        btnIniciar.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btnIniciar.setBackground(new Color(40, 130, 40)); }
            @Override public void mouseExited(MouseEvent e) { btnIniciar.setBackground(Estilos.VERDE_OK); }
        });

        gbc.gridy = 3;
        gbc.insets = new Insets(20, 80, 10, 80);
        panelCentral.add(btnIniciar, gbc);

        JButton btnRanking = new JButton("🏆  Ver Ranking");
        btnRanking.setBackground(Estilos.FONDO_PANEL);
        btnRanking.setForeground(Estilos.AMARILLO_QUESO);
        btnRanking.setFont(Estilos.FUENTE_NORMAL);
        btnRanking.setFocusPainted(false);
        btnRanking.setBorderPainted(false);
        btnRanking.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 4;
        gbc.insets = new Insets(5, 80, 15, 80);
        panelCentral.add(btnRanking, gbc);

        add(barraTop, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        btnIniciar.addActionListener(e -> iniciarPartida());
        btnRanking.addActionListener(e -> verRanking());
    }

    private void iniciarPartida() {
        if (jugador.getSucursal() == null) {
            JOptionPane.showMessageDialog(this,
                "No tienes una sucursal asignada. Contacta al administrador.",
                "Sin sucursal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Partida partida = new Partida(jugador, jugador.getSucursal());
        LogicaJuego logica = new LogicaJuego();

        PartidaDAO dao = new PartidaDAO();
        int id = dao.crearPartida(partida);

        if (id <= 0) {
            JOptionPane.showMessageDialog(this, "Error al crear la partida. Intenta de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        logica.inicializarPartida(partida);

        dispose();
        new PantallaJuego(jugador, partida, logica).setVisible(true);
    }

    private void verRanking() {
        new PantallaRankingJugador(jugador).setVisible(true);
    }
}
