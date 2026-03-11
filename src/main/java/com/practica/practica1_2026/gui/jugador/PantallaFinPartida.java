/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.jugador;
import com.practica.practica1_2026.modelo.Partida;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ludwi
 */

public class PantallaFinPartida extends JFrame {

    private Usuario jugador;
    private Partida partida;

    public PantallaFinPartida(Usuario jugador, Partida partida) {
        this.jugador = jugador;
        this.partida = partida;
        configurarVentana();
        construirUI();
    }

    private void configurarVentana() {
        setTitle("Pizza Express Tycoon - Fin de Partida");
        setSize(500, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JPanel encabezado = new JPanel();
        encabezado.setBackground(Estilos.ROJO_PIZZA);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("¡Turno Terminado!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblEmoji = new JLabel(getMedalla(), SwingConstants.CENTER);
        lblEmoji.setFont(new Font("Arial", Font.PLAIN, 48));
        lblEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);

        encabezado.add(lblEmoji);
        encabezado.add(Box.createRigidArea(new Dimension(0, 8)));
        encabezado.add(lblTitulo);

        JPanel resultados = new JPanel(new GridBagLayout());
        resultados.setBackground(Estilos.FONDO_PANEL);
        resultados.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        JLabel lblPuntajeTitulo = new JLabel("PUNTAJE FINAL", SwingConstants.CENTER);
        lblPuntajeTitulo.setFont(Estilos.FUENTE_PEQUENA);
        lblPuntajeTitulo.setForeground(Estilos.TEXTO_GRIS);
        gbc.gridy = 0;
        resultados.add(lblPuntajeTitulo, gbc);

        JLabel lblPuntaje = new JLabel(String.valueOf(partida.getPuntajeFinal()), SwingConstants.CENTER);
        lblPuntaje.setFont(new Font("Arial", Font.BOLD, 52));
        lblPuntaje.setForeground(Estilos.AMARILLO_QUESO);
        gbc.gridy = 1;
        resultados.add(lblPuntaje, gbc);

        JLabel lblPts = new JLabel("puntos", SwingConstants.CENTER);
        lblPts.setFont(Estilos.FUENTE_NORMAL);
        lblPts.setForeground(Estilos.TEXTO_GRIS);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 15, 0);
        resultados.add(lblPts, gbc);

        JSeparator sep = new JSeparator();
        sep.setBackground(new Color(70, 70, 75));
        gbc.gridy = 3;
        gbc.insets = new Insets(5, 0, 15, 0);
        resultados.add(sep, gbc);

        gbc.insets = new Insets(4, 0, 4, 0);
        gbc.gridy = 4;
        resultados.add(crearFilaEstadistica("Nivel alcanzado", String.valueOf(partida.getNivelMaximoAlcanzado()), Estilos.NARANJA), gbc);
        gbc.gridy = 5;
        resultados.add(crearFilaEstadistica("Pedidos completados", String.valueOf(partida.getPedidosCompletados()), Estilos.VERDE_OK), gbc);
        gbc.gridy = 6;
        resultados.add(crearFilaEstadistica("Pedidos cancelados", String.valueOf(partida.getPedidosCancelados()), Estilos.TEXTO_GRIS), gbc);
        gbc.gridy = 7;
        resultados.add(crearFilaEstadistica("No entregados", String.valueOf(partida.getPedidosNoEntregados()), new Color(200, 60, 60)), gbc);
        gbc.gridy = 8;
        resultados.add(crearFilaEstadistica("Jugador", jugador.getNombreCompleto(), Estilos.TEXTO_CLARO), gbc);
        gbc.gridy = 9;
        resultados.add(crearFilaEstadistica("Sucursal", jugador.getSucursal().getNombre(), Estilos.TEXTO_CLARO), gbc);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBotones.setBackground(Estilos.FONDO_OSCURO);

        JButton btnJugarOtraVez = new JButton("Jugar de nuevo");
        btnJugarOtraVez.setBackground(Estilos.VERDE_OK);
        btnJugarOtraVez.setForeground(Color.WHITE);
        btnJugarOtraVez.setFont(Estilos.FUENTE_NORMAL);
        btnJugarOtraVez.setFocusPainted(false);
        btnJugarOtraVez.setBorderPainted(false);
        btnJugarOtraVez.setPreferredSize(new Dimension(170, 38));
        btnJugarOtraVez.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton btnMenu = new JButton("⬅ Volver al menu");
        btnMenu.setBackground(Estilos.FONDO_PANEL);
        btnMenu.setForeground(Estilos.TEXTO_CLARO);
        btnMenu.setFont(Estilos.FUENTE_NORMAL);
        btnMenu.setFocusPainted(false);
        btnMenu.setBorderPainted(false);
        btnMenu.setPreferredSize(new Dimension(170, 38));
        btnMenu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        panelBotones.add(btnMenu);
        panelBotones.add(btnJugarOtraVez);

        add(encabezado, BorderLayout.NORTH);
        add(resultados, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnMenu.addActionListener(e -> {
            dispose();
            new PantallaInicio(jugador).setVisible(true);
        });

        btnJugarOtraVez.addActionListener(e -> {
            dispose();
            new PantallaInicio(jugador).setVisible(true);
        });
    }

    private JPanel crearFilaEstadistica(String etiqueta, String valor, Color colorValor) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setBackground(Estilos.FONDO_PANEL);

        JLabel lblEtiqueta = new JLabel(etiqueta);
        lblEtiqueta.setFont(Estilos.FUENTE_NORMAL);
        lblEtiqueta.setForeground(Estilos.TEXTO_GRIS);

        JLabel lblValor = new JLabel(valor, SwingConstants.RIGHT);
        lblValor.setFont(new Font("Arial", Font.BOLD, 14));
        lblValor.setForeground(colorValor);

        fila.add(lblEtiqueta, BorderLayout.WEST);
        fila.add(lblValor, BorderLayout.EAST);
        return fila;
    }

    private String getMedalla() {
        int puntaje = partida.getPuntajeFinal();
        if (puntaje >= 800) return "#1";
        if (puntaje >= 400) return "#2";
        if (puntaje >= 100) return "#3";
        return ":3";
    }
}