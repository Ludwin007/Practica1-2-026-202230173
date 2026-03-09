/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.util;
import java.awt.*;

/**
 *
 * @author ludwi
 */

public class Estilos {
    public static final Color ROJO_PIZZA = new Color(180, 30, 30);
    public static final Color ROJO_OSCURO = new Color(120, 15, 15);
    public static final Color AMARILLO_QUESO = new Color(255, 200, 50);
    public static final Color NARANJA = new Color(230, 120, 30);
    public static final Color VERDE_OK = new Color(50, 150, 50);
    public static final Color FONDO_OSCURO = new Color(30, 30, 35);
    public static final Color FONDO_PANEL = new Color(45, 45, 50);
    public static final Color FONDO_CARD = new Color(60, 60, 65);
    public static final Color TEXTO_CLARO = new Color(240, 240, 240);
    public static final Color TEXTO_GRIS = new Color(180, 180, 180);
    public static final Color AZUL_INFO = new Color(60, 120, 200);

    public static final Color COLOR_RECIBIDA = new Color(70, 130, 180);
    public static final Color COLOR_PREPARANDO = new Color(210, 140, 40);
    public static final Color COLOR_EN_HORNO = new Color(200, 80, 30);
    public static final Color COLOR_LISTA = new Color(50, 160, 60);
    public static final Color COLOR_CANCELADA = new Color(120, 120, 120);
    public static final Color COLOR_NO_ENTREGADO = new Color(160, 40, 40);

    public static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 24);
    public static final Font FUENTE_SUBTITULO = new Font("Arial", Font.BOLD, 16);
    public static final Font FUENTE_NORMAL = new Font("Arial", Font.PLAIN, 13);
    public static final Font FUENTE_PEQUENA = new Font("Arial", Font.PLAIN, 11);
    public static final Font FUENTE_PUNTAJE = new Font("Arial", Font.BOLD, 28);

    public static Color getColorEstado(String estado) {
        switch (estado) {
            case "RECIBIDA": return COLOR_RECIBIDA;
            case "PREPARANDO": return COLOR_PREPARANDO;
            case "EN_HORNO": return COLOR_EN_HORNO;
            case "LISTA": return COLOR_LISTA;
            case "CANCELADA": return COLOR_CANCELADA;
            case "NO_ENTREGADO": return COLOR_NO_ENTREGADO;
            default: return TEXTO_GRIS;
        }
    }
}
