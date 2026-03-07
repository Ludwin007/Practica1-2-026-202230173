/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.logica;
import com.practica.practica1_2026.dao.ConfiguracionDAO;
import com.practica.practica1_2026.dao.PartidaDAO;
import com.practica.practica1_2026.dao.ProductoDAO;
import com.practica.practica1_2026.modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 *
 * @author ludwi
 */

public class LogicaJuego {
    private ConfiguracionDAO configDAO;
    private PartidaDAO partidaDAO;
    private ProductoDAO productoDAO;

    private Map<String, String> config;

    private Partida partida;
    private List<Producto> productosDisponibles;
    private Random random;

    private int tiempoNivel1;
    private int tiempoNivel2;
    private int tiempoNivel3;
    private int pedidosParaNivel2;
    private int pedidosParaNivel3;
    private int maxPedidosActivos;
    private int duracionPartida;
    private int intervaloNuevoPedido;
    private int puntosCompletado;
    private int puntosBonus;
    private int puntosCancelado;
    private int puntosNoEntregado;

    public LogicaJuego() {
        configDAO = new ConfiguracionDAO();
        partidaDAO = new PartidaDAO();
        productoDAO = new ProductoDAO();
        random = new Random();
    }


    public void inicializarPartida(Partida partida) {
        this.partida = partida;
        this.config = configDAO.obtenerTodosMapa();

        tiempoNivel1 = getConfigInt("tiempo_nivel_1", 60);
        tiempoNivel2 = getConfigInt("tiempo_nivel_2", 50);
        tiempoNivel3 = getConfigInt("tiempo_nivel_3", 40);
        pedidosParaNivel2 = getConfigInt("pedidos_para_nivel_2", 5);
        pedidosParaNivel3 = getConfigInt("pedidos_para_nivel_3", 10);
        maxPedidosActivos = getConfigInt("max_pedidos_activos", 5);
        duracionPartida = getConfigInt("duracion_partida", 120);
        intervaloNuevoPedido = getConfigInt("intervalo_pedidos", 10);
        puntosCompletado = getConfigInt("puntos_pedido_completado", 100);
        puntosBonus = getConfigInt("puntos_bonus_eficiencia", 50);
        puntosCancelado = getConfigInt("puntos_pedido_cancelado", -30);
        puntosNoEntregado = getConfigInt("puntos_no_entregado", -50);

        productosDisponibles = productoDAO.obtenerActivosPorSucursal(
            partida.getSucursal().getIdSucursal()
        );

        System.out.println("Partida inicializada. Productos disponibles: " + productosDisponibles.size());
    }


    public Pedido generarNuevoPedido() {
        if (partida == null || productosDisponibles.isEmpty()) return null;
        if (partida.getPedidosActivos().size() >= maxPedidosActivos) return null;

        Producto productoElegido = productosDisponibles.get(random.nextInt(productosDisponibles.size()));

        int tiempoLimite = getTiempoPorNivel(partida.getNivelActual());

        Pedido nuevoPedido = new Pedido(partida.getIdPartida(), productoElegido, tiempoLimite, partida.getNivelActual());

        int idGenerado = partidaDAO.guardarPedido(nuevoPedido);
        if (idGenerado > 0) {
            partida.getPedidosActivos().add(nuevoPedido);
            return nuevoPedido;
        }
        return null;
    }


    public ResultadoAccion avanzarPedido(Pedido pedido) {
        if (pedido.estaFinalizado()) {
            return new ResultadoAccion(false, "Este pedido ya esta finalizado.", 0);
        }

        String estadoAnterior = pedido.getEstado();

        pedido.avanzarEstado();

        int puntosGanados = 0;
        String mensaje = "Pedido avanzado a: " + pedido.getEstado();

        if (pedido.getEstado().equals(Pedido.LISTA)) {
            puntosGanados = puntosCompletado;
            mensaje = "¡Pedido entregado! +" + puntosCompletado + " pts";

            if (pedido.fueEficiente()) {
                puntosGanados += puntosBonus;
                mensaje = "¡Pedido entregado con eficiencia! +" + (puntosCompletado + puntosBonus) + " pts";
            }

            pedido.setPuntosObtenidos(puntosGanados);
            partidaDAO.entregarPedido(pedido.getIdPedido(), estadoAnterior, puntosGanados);
            partida.setPedidosCompletados(partida.getPedidosCompletados() + 1);
            partida.getPedidosActivos().remove(pedido);

        } else {
            partidaDAO.actualizarEstadoPedido(pedido.getIdPedido(), estadoAnterior, pedido.getEstado());
        }

        sumarPuntos(puntosGanados);
        verificarSubidaNivel();

        return new ResultadoAccion(true, mensaje, puntosGanados);
    }

    
    public ResultadoAccion cancelarPedido(Pedido pedido) {
        if (!pedido.sePuedeCancelar()) {
            return new ResultadoAccion(false, "No se puede cancelar un pedido en estado: " + pedido.getEstado(), 0);
        }

        String estadoAnterior = pedido.getEstado();
        pedido.setEstado(Pedido.CANCELADA);
        pedido.setPuntosObtenidos(puntosCancelado);

        partidaDAO.actualizarEstadoPedido(pedido.getIdPedido(), estadoAnterior, Pedido.CANCELADA);
        partida.setPedidosCancelados(partida.getPedidosCancelados() + 1);
        partida.getPedidosActivos().remove(pedido);

        sumarPuntos(puntosCancelado);

        return new ResultadoAccion(true, "Pedido cancelado. " + puntosCancelado + " pts", puntosCancelado);
    }

    
    public void marcarNoEntregado(Pedido pedido) {
        if (pedido.estaFinalizado()) return;

        String estadoAnterior = pedido.getEstado();
        pedido.setEstado(Pedido.NO_ENTREGADO);
        pedido.setPuntosObtenidos(puntosNoEntregado);

        partidaDAO.actualizarEstadoPedido(pedido.getIdPedido(), estadoAnterior, Pedido.NO_ENTREGADO);
        partida.setPedidosNoEntregados(partida.getPedidosNoEntregados() + 1);
        partida.getPedidosActivos().remove(pedido);

        sumarPuntos(puntosNoEntregado);
    }


    public void finalizarPartida() {
        List<Pedido> pendientes = new ArrayList<>(partida.getPedidosActivos());
        for (Pedido p : pendientes) {
            marcarNoEntregado(p);
        }
        partida.setEstado(Partida.FINALIZADA);
        partidaDAO.finalizarPartida(partida);
    }

    private void sumarPuntos(int puntos) {
        partida.setPuntajeFinal(partida.getPuntajeFinal() + puntos);
    }

  
    private void verificarSubidaNivel() {
        int nivelActual = partida.getNivelActual();
        int completados = partida.getPedidosCompletados();

        if (nivelActual == 1 && completados >= pedidosParaNivel2) {
            partida.setNivelActual(2);
            partidaDAO.registrarSubidaNivel(partida.getIdPartida(), 2, partida.getPuntajeFinal());
            System.out.println("¡Subio al nivel 2!");
        } else if (nivelActual == 2 && completados >= pedidosParaNivel3) {
            partida.setNivelActual(3);
            partidaDAO.registrarSubidaNivel(partida.getIdPartida(), 3, partida.getPuntajeFinal());
            System.out.println("¡Subio al nivel 3!");
        }
    }

    public int getTiempoPorNivel(int nivel) {
        switch (nivel) {
            case 1: return tiempoNivel1;
            case 2: return tiempoNivel2;
            case 3: return tiempoNivel3;
            default: return tiempoNivel1;
        }
    }

    private int getConfigInt(String clave, int defecto) {
        try {
            String val = config.get(clave);
            return val != null ? Integer.parseInt(val) : defecto;
        } catch (NumberFormatException e) {
            return defecto;
        }
    }

    public int getDuracionPartida() { return duracionPartida; }
    public int getIntervaloNuevoPedido() { return intervaloNuevoPedido; }
    public int getMaxPedidosActivos() { return maxPedidosActivos; }
    public Partida getPartida() { return partida; }


    public static class ResultadoAccion {
        private boolean exitoso;
        private String mensaje;
        private int puntos;

        public ResultadoAccion(boolean exitoso, String mensaje, int puntos) {
            this.exitoso = exitoso;
            this.mensaje = mensaje;
            this.puntos = puntos;
        }

        public boolean isExitoso() { return exitoso; }
        public String getMensaje() { return mensaje; }
        public int getPuntos() { return puntos; }
    }
}