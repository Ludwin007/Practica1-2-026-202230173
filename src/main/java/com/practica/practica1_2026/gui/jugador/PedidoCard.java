/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.jugador;
import com.practica.practica1_2026.modelo.Pedido;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author ludwi
 */

public class PedidoCard extends JPanel {

    private Pedido pedido;
    private JLabel lblProducto;
    private JLabel lblEstado;
    private JLabel lblTiempo;
    private JProgressBar barTiempo;
    private JButton btnAvanzar;
    private JButton btnCancelar;

    private ActionListener listenerAvanzar;
    private ActionListener listenerCancelar;

    public PedidoCard(Pedido pedido) {
        this.pedido = pedido;
        setLayout(new BorderLayout(5, 5));
        setBackground(Estilos.FONDO_CARD);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.getColorEstado(pedido.getEstado()), 2),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        setPreferredSize(new Dimension(280, 130));
        construirUI();
    }

    private void construirUI() {
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.setBackground(Estilos.FONDO_CARD);

        lblProducto = new JLabel(pedido.getProducto().getNombre());
        lblProducto.setFont(Estilos.FUENTE_SUBTITULO);
        lblProducto.setForeground(Estilos.TEXTO_CLARO);

        lblEstado = new JLabel(pedido.getEstado());
        lblEstado.setFont(Estilos.FUENTE_PEQUENA);
        lblEstado.setForeground(Estilos.getColorEstado(pedido.getEstado()));
        lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);

        panelTop.add(lblProducto, BorderLayout.WEST);
        panelTop.add(lblEstado, BorderLayout.EAST);

        JPanel panelTiempo = new JPanel(new BorderLayout(5, 2));
        panelTiempo.setBackground(Estilos.FONDO_CARD);

        lblTiempo = new JLabel("⏱ " + pedido.getTiempoRestante() + "s");
        lblTiempo.setFont(Estilos.FUENTE_PEQUENA);
        lblTiempo.setForeground(Estilos.TEXTO_GRIS);

        barTiempo = new JProgressBar(0, pedido.getTiempoLimite());
        barTiempo.setValue(pedido.getTiempoRestante());
        barTiempo.setForeground(Estilos.VERDE_OK);
        barTiempo.setBackground(new Color(50, 50, 55));
        barTiempo.setBorderPainted(false);

        panelTiempo.add(lblTiempo, BorderLayout.WEST);
        panelTiempo.add(barTiempo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        panelBotones.setBackground(Estilos.FONDO_CARD);

        btnCancelar = new JButton("❌ Cancelar");
        btnCancelar.setBackground(new Color(100, 40, 40));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(Estilos.FUENTE_PEQUENA);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCancelar.setEnabled(pedido.sePuedeCancelar());

        btnAvanzar = new JButton(getTextoBtnAvanzar());
        btnAvanzar.setBackground(Estilos.ROJO_PIZZA);
        btnAvanzar.setForeground(Color.WHITE);
        btnAvanzar.setFont(Estilos.FUENTE_PEQUENA);
        btnAvanzar.setFocusPainted(false);
        btnAvanzar.setBorderPainted(false);
        btnAvanzar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAvanzar.setEnabled(!pedido.estaFinalizado());

        panelBotones.add(btnCancelar);
        panelBotones.add(btnAvanzar);

        add(panelTop, BorderLayout.NORTH);
        add(panelTiempo, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public void actualizarTiempo(int segundosRestantes) {
        lblTiempo.setText("⏱ " + segundosRestantes + "s");
        barTiempo.setValue(segundosRestantes);

        double porcentaje = (double) segundosRestantes / pedido.getTiempoLimite();
        if (porcentaje > 0.5) {
            barTiempo.setForeground(Estilos.VERDE_OK);
        } else if (porcentaje > 0.25) {
            barTiempo.setForeground(Estilos.NARANJA);
        } else {
            barTiempo.setForeground(new Color(200, 50, 50));
        }
    }

    public void actualizarEstado() {
        lblEstado.setText(pedido.getEstado());
        lblEstado.setForeground(Estilos.getColorEstado(pedido.getEstado()));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.getColorEstado(pedido.getEstado()), 2),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        btnAvanzar.setText(getTextoBtnAvanzar());
        btnAvanzar.setEnabled(!pedido.estaFinalizado());
        btnCancelar.setEnabled(pedido.sePuedeCancelar());
    }

    private String getTextoBtnAvanzar() {
        String siguiente = pedido.getSiguienteEstado();
        if (siguiente == null) return "Entregado";
        switch (siguiente) {
            case Pedido.PREPARANDO: return "▶ Preparar";
            case Pedido.EN_HORNO: return "🔥 Al horno";
            case Pedido.LISTA: return "✔ Entregar";
            default: return "▶ Avanzar";
        }
    }

    public void setListenerAvanzar(ActionListener listener) {
        for (ActionListener al : btnAvanzar.getActionListeners()) btnAvanzar.removeActionListener(al);
        this.listenerAvanzar = listener;
        btnAvanzar.addActionListener(listener);
    }

    public void setListenerCancelar(ActionListener listener) {
        for (ActionListener al : btnCancelar.getActionListeners()) btnCancelar.removeActionListener(al);
        this.listenerCancelar = listener;
        btnCancelar.addActionListener(listener);
    }

    public Pedido getPedido() { return pedido; }
}
