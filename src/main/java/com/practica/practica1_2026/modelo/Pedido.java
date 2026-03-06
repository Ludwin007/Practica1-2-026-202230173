/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.modelo;
import java.util.Date;

/**
 *
 * @author ludwi
 */

public class Pedido {

    public static final String RECIBIDA = "RECIBIDA";
    public static final String PREPARANDO = "PREPARANDO";
    public static final String EN_HORNO = "EN_HORNO";
    public static final String LISTA = "LISTA";
    public static final String CANCELADA = "CANCELADA";
    public static final String NO_ENTREGADO = "NO_ENTREGADO";

    private int idPedido;
    private int idPartida;
    private Producto producto;
    private String estado;
    private int tiempoLimite;        
    private int tiempoRestante;       
    private Date tiempoInicio;
    private Date tiempoEntrega;
    private int nivelGenerado;
    private int puntosObtenidos;

    public Pedido() {
        this.estado = RECIBIDA;
    }

    public Pedido(int idPartida, Producto producto, int tiempoLimite, int nivel) {
        this.idPartida = idPartida;
        this.producto = producto;
        this.tiempoLimite = tiempoLimite;
        this.tiempoRestante = tiempoLimite;
        this.nivelGenerado = nivel;
        this.estado = RECIBIDA;
        this.tiempoInicio = new Date();
    }

    public boolean avanzarEstado() {
        switch (estado) {
            case RECIBIDA:
                estado = PREPARANDO;
                return true;
            case PREPARANDO:
                estado = EN_HORNO;
                return true;
            case EN_HORNO:
                estado = LISTA;
                tiempoEntrega = new Date();
                return true;
            default:
                return false;
        }
    }

    public boolean sePuedeCancelar() {
        return estado.equals(RECIBIDA) || estado.equals(PREPARANDO);
    }

    public boolean estaFinalizado() {
        return estado.equals(LISTA) || estado.equals(CANCELADA) || estado.equals(NO_ENTREGADO);
    }

    public String getSiguienteEstado() {
        switch (estado) {
            case RECIBIDA: return PREPARANDO;
            case PREPARANDO: return EN_HORNO;
            case EN_HORNO: return LISTA;
            default: return null;
        }
    }

    public boolean fueEficiente() {
        if (!estado.equals(LISTA) || tiempoEntrega == null) return false;
        long tiempoUsado = (tiempoEntrega.getTime() - tiempoInicio.getTime()) / 1000;
        return tiempoUsado <= (tiempoLimite / 2);
    }

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public int getIdPartida() { return idPartida; }
    public void setIdPartida(int idPartida) { this.idPartida = idPartida; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getTiempoLimite() { return tiempoLimite; }
    public void setTiempoLimite(int tiempoLimite) { this.tiempoLimite = tiempoLimite; }

    public int getTiempoRestante() { return tiempoRestante; }
    public void setTiempoRestante(int tiempoRestante) { this.tiempoRestante = tiempoRestante; }

    public Date getTiempoInicio() { return tiempoInicio; }
    public void setTiempoInicio(Date tiempoInicio) { this.tiempoInicio = tiempoInicio; }

    public Date getTiempoEntrega() { return tiempoEntrega; }
    public void setTiempoEntrega(Date tiempoEntrega) { this.tiempoEntrega = tiempoEntrega; }

    public int getNivelGenerado() { return nivelGenerado; }
    public void setNivelGenerado(int nivelGenerado) { this.nivelGenerado = nivelGenerado; }

    public int getPuntosObtenidos() { return puntosObtenidos; }
    public void setPuntosObtenidos(int puntosObtenidos) { this.puntosObtenidos = puntosObtenidos; }

    @Override
    public String toString() {
        return "Pedido #" + idPedido + " - " + (producto != null ? producto.getNombre() : "?") + " [" + estado + "]";
    }
}
