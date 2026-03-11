/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.jugador;
import com.practica.practica1_2026.logica.LogicaJuego;
import com.practica.practica1_2026.modelo.Partida;
import com.practica.practica1_2026.modelo.Pedido;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ludwi
 */

public class PantallaJuego extends JFrame {

    private Usuario jugador;
    private Partida partida;
    private LogicaJuego logica;

    private JLabel lblPuntaje;
    private JLabel lblNivel;
    private JLabel lblTiempoPartida;
    private JLabel lblEstado;
    private JPanel panelPedidos;
    private JScrollPane scrollPedidos;

    private Timer timerPartida;        
    private Timer timerNuevoPedido;   
    private Timer timerPedidos;       

    private int segundosRestantesPartida;
    private int segundosParaProximoPedido;

    private Map<Integer, PedidoCard> cardsMap;

    public PantallaJuego(Usuario jugador, Partida partida, LogicaJuego logica) {
        this.jugador = jugador;
        this.partida = partida;
        this.logica = logica;
        this.cardsMap = new HashMap<>();
        this.segundosRestantesPartida = logica.getDuracionPartida();
        this.segundosParaProximoPedido = logica.getIntervaloNuevoPedido();

        configurarVentana();
        construirUI();
        iniciarTemporizadores();

        generarNuevoPedido();
    }

    private void configurarVentana() {
        setTitle("Pizza Express Tycoon - En juego");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
    }

    private void construirUI() {
        setLayout(new BorderLayout(0, 0));

        JPanel barraSup = new JPanel(new GridLayout(1, 3));
        barraSup.setBackground(Estilos.FONDO_PANEL);
        barraSup.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel panelPuntaje = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPuntaje.setBackground(Estilos.FONDO_PANEL);
        lblPuntaje = new JLabel("🏅 0 pts");
        lblPuntaje.setFont(Estilos.FUENTE_PUNTAJE);
        lblPuntaje.setForeground(Estilos.AMARILLO_QUESO);
        panelPuntaje.add(lblPuntaje);

        JPanel panelTimer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTimer.setBackground(Estilos.FONDO_PANEL);
        lblTiempoPartida = new JLabel(formatearTiempo(segundosRestantesPartida));
        lblTiempoPartida.setFont(Estilos.FUENTE_PUNTAJE);
        lblTiempoPartida.setForeground(Estilos.TEXTO_CLARO);
        panelTimer.add(new JLabel("TIEMPO") {{
            setFont(new Font("Arial", Font.PLAIN, 24));
            setForeground(Estilos.TEXTO_CLARO);
        }});
        panelTimer.add(lblTiempoPartida);

        JPanel panelNivel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelNivel.setBackground(Estilos.FONDO_PANEL);
        lblNivel = new JLabel("Nivel 1 ⭐");
        lblNivel.setFont(Estilos.FUENTE_SUBTITULO);
        lblNivel.setForeground(Estilos.NARANJA);
        panelNivel.add(lblNivel);

        barraSup.add(panelPuntaje);
        barraSup.add(panelTimer);
        barraSup.add(panelNivel);

        JPanel panelContenedor = new JPanel(new BorderLayout());
        panelContenedor.setBackground(Estilos.FONDO_OSCURO);
        panelContenedor.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTituloPedidos = new JLabel("Pedidos Activos");
        lblTituloPedidos.setFont(Estilos.FUENTE_SUBTITULO);
        lblTituloPedidos.setForeground(Estilos.TEXTO_CLARO);
        lblTituloPedidos.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        panelPedidos = new JPanel();
        panelPedidos.setLayout(new BoxLayout(panelPedidos, BoxLayout.Y_AXIS));
        panelPedidos.setBackground(Estilos.FONDO_OSCURO);

        scrollPedidos = new JScrollPane(panelPedidos);
        scrollPedidos.setBackground(Estilos.FONDO_OSCURO);
        scrollPedidos.getViewport().setBackground(Estilos.FONDO_OSCURO);
        scrollPedidos.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 65)));
        scrollPedidos.getVerticalScrollBar().setUnitIncrement(16);

        panelContenedor.add(lblTituloPedidos, BorderLayout.NORTH);
        panelContenedor.add(scrollPedidos, BorderLayout.CENTER);

        JPanel barraInf = new JPanel(new BorderLayout());
        barraInf.setBackground(new Color(25, 25, 28));
        barraInf.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));

        lblEstado = new JLabel("Partida en curso... ¡Atiende los pedidos a tiempo!");
        lblEstado.setFont(Estilos.FUENTE_PEQUENA);
        lblEstado.setForeground(Estilos.TEXTO_GRIS);

        JLabel lblJugador = new JLabel(jugador.getNombreCompleto() + " | " + jugador.getSucursal().getNombre());
        lblJugador.setFont(Estilos.FUENTE_PEQUENA);
        lblJugador.setForeground(Estilos.TEXTO_GRIS);

        barraInf.add(lblEstado, BorderLayout.WEST);
        barraInf.add(lblJugador, BorderLayout.EAST);

        add(barraSup, BorderLayout.NORTH);
        add(panelContenedor, BorderLayout.CENTER);
        add(barraInf, BorderLayout.SOUTH);
    }

    private void iniciarTemporizadores() {
        timerPartida = new Timer(1000, e -> {
            segundosRestantesPartida--;
            lblTiempoPartida.setText(formatearTiempo(segundosRestantesPartida));

            if (segundosRestantesPartida <= 30) {
                lblTiempoPartida.setForeground(new Color(220, 60, 60));
            } else if (segundosRestantesPartida <= 60) {
                lblTiempoPartida.setForeground(Estilos.NARANJA);
            }

            if (segundosRestantesPartida <= 0) {
                terminarPartida();
            }
        });
        timerPartida.start();

        timerNuevoPedido = new Timer(1000, e -> {
            segundosParaProximoPedido--;
            if (segundosParaProximoPedido <= 0) {
                generarNuevoPedido();
                segundosParaProximoPedido = logica.getIntervaloNuevoPedido();
            }
        });
        timerNuevoPedido.start();

        timerPedidos = new Timer(1000, e -> {
            List<Pedido> expirados = new ArrayList<>();
            for (Pedido p : new ArrayList<>(partida.getPedidosActivos())) {
                int nuevo = p.getTiempoRestante() - 1;
                p.setTiempoRestante(nuevo);

                PedidoCard card = cardsMap.get(p.getIdPedido());
                if (card != null) {
                    card.actualizarTiempo(nuevo);
                }

                if (nuevo <= 0 && !p.estaFinalizado()) {
                    expirados.add(p);
                }
            }


            for (Pedido p : expirados) {
                logica.marcarNoEntregado(p);
                mostrarMensaje("⚠ Pedido vencido: " + p.getProducto().getNombre() + " (" + partida.getPuntajeFinal() + " pts)");
                removerCardDePedido(p.getIdPedido());
                actualizarUI();
            }
        });
        timerPedidos.start();
    }

    private void generarNuevoPedido() {
        Pedido nuevoPedido = logica.generarNuevoPedido();
        if (nuevoPedido != null) {
            SwingUtilities.invokeLater(() -> agregarCardPedido(nuevoPedido));
        }
    }

    private void agregarCardPedido(Pedido pedido) {
        PedidoCard card = new PedidoCard(pedido);

        card.setListenerAvanzar(e -> {
            LogicaJuego.ResultadoAccion res = logica.avanzarPedido(pedido);
            mostrarMensaje(res.getMensaje());

            if (pedido.estaFinalizado()) {
                removerCardDePedido(pedido.getIdPedido());
            } else {
                card.actualizarEstado();
            }
            actualizarUI();
        });

        card.setListenerCancelar(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas cancelar el pedido de " + pedido.getProducto().getNombre() + "?\nPerderas " + Math.abs(-30) + " puntos.",
                "Cancelar pedido", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (conf == JOptionPane.YES_OPTION) {
                LogicaJuego.ResultadoAccion res = logica.cancelarPedido(pedido);
                mostrarMensaje(res.getMensaje());
                removerCardDePedido(pedido.getIdPedido());
                actualizarUI();
            }
        });

        cardsMap.put(pedido.getIdPedido(), card);

        panelPedidos.add(card);
        panelPedidos.add(Box.createRigidArea(new Dimension(0, 8)));
        panelPedidos.revalidate();
        panelPedidos.repaint();
    }

    private void removerCardDePedido(int idPedido) {
        PedidoCard card = cardsMap.remove(idPedido);
        if (card != null) {
            panelPedidos.remove(card);
            panelPedidos.revalidate();
            panelPedidos.repaint();
        }
    }

    private void actualizarUI() {
        lblPuntaje.setText("🏅 " + partida.getPuntajeFinal() + " pts");
        lblNivel.setText("Nivel " + partida.getNivelActual() + " " + estrellas(partida.getNivelActual()));
    }

    private void mostrarMensaje(String msg) {
        lblEstado.setText(msg);
    }

    private void terminarPartida() {
        timerPartida.stop();
        timerNuevoPedido.stop();
        timerPedidos.stop();

        logica.finalizarPartida();

        dispose();
        new PantallaFinPartida(jugador, partida).setVisible(true);
    }

    private String estrellas(int cantidad) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cantidad; i++) sb.append("⭐");
        return sb.toString();
    }

    private String formatearTiempo(int segundos) {
        int min = segundos / 60;
        int seg = segundos % 60;
        return String.format("%02d:%02d", min, seg);
    }
}
