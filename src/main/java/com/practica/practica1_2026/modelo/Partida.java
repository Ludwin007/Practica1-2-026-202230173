/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.modelo;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class Partida {

    public static final String EN_CURSO = "EN_CURSO";
    public static final String FINALIZADA = "FINALIZADA";

    private int idPartida;
    private Usuario jugador;
    private Sucursal sucursal;
    private int nivelMaximoAlcanzado;
    private int nivelActual;
    private int puntajeFinal;
    private int pedidosCompletados;
    private int pedidosCancelados;
    private int pedidosNoEntregados;
    private Date fechaInicio;
    private Date fechaFin;
    private String estado;

    private List<Pedido> pedidosActivos;

    public Partida() {
        this.pedidosActivos = new ArrayList<>();
        this.nivelActual = 1;
        this.nivelMaximoAlcanzado = 1;
        this.puntajeFinal = 0;
        this.pedidosCompletados = 0;
        this.pedidosCancelados = 0;
        this.pedidosNoEntregados = 0;
        this.estado = EN_CURSO;
        this.fechaInicio = new Date();
    }

    public Partida(Usuario jugador, Sucursal sucursal) {
        this();
        this.jugador = jugador;
        this.sucursal = sucursal;
    }

    public int getIdPartida() { return idPartida; }
    public void setIdPartida(int idPartida) { this.idPartida = idPartida; }

    public Usuario getJugador() { return jugador; }
    public void setJugador(Usuario jugador) { this.jugador = jugador; }

    public Sucursal getSucursal() { return sucursal; }
    public void setSucursal(Sucursal sucursal) { this.sucursal = sucursal; }

    public int getNivelMaximoAlcanzado() { return nivelMaximoAlcanzado; }
    public void setNivelMaximoAlcanzado(int nivelMaximoAlcanzado) { this.nivelMaximoAlcanzado = nivelMaximoAlcanzado; }

    public int getNivelActual() { return nivelActual; }
    public void setNivelActual(int nivelActual) {
        this.nivelActual = nivelActual;
        if (nivelActual > nivelMaximoAlcanzado) {
            this.nivelMaximoAlcanzado = nivelActual;
        }
    }

    public int getPuntajeFinal() { return puntajeFinal; }
    public void setPuntajeFinal(int puntajeFinal) { this.puntajeFinal = puntajeFinal; }

    public int getPedidosCompletados() { return pedidosCompletados; }
    public void setPedidosCompletados(int pedidosCompletados) { this.pedidosCompletados = pedidosCompletados; }

    public int getPedidosCancelados() { return pedidosCancelados; }
    public void setPedidosCancelados(int pedidosCancelados) { this.pedidosCancelados = pedidosCancelados; }

    public int getPedidosNoEntregados() { return pedidosNoEntregados; }
    public void setPedidosNoEntregados(int pedidosNoEntregados) { this.pedidosNoEntregados = pedidosNoEntregados; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<Pedido> getPedidosActivos() { return pedidosActivos; }
    public void setPedidosActivos(List<Pedido> pedidosActivos) { this.pedidosActivos = pedidosActivos; }
}
