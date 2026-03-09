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

public class Usuario extends Persona {

    private String usuario;
    private String contrasena;
    private Rol rol;
    private Sucursal sucursal;
    private boolean activo;
    private Date fechaRegistro;

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String apellido, String usuario, Rol rol, Sucursal sucursal) {
        super(idUsuario, nombre, apellido);
        this.usuario = usuario;
        this.rol = rol;
        this.sucursal = sucursal;
        this.activo = true;
    }

    @Override
    public String getDescripcion() {
        return "Usuario: " + usuario + " | Rol: " + (rol != null ? rol.getNombre() : "Sin rol");
    }

    public int getIdUsuario() { return id; }
    public void setIdUsuario(int idUsuario) { this.id = idUsuario; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public Sucursal getSucursal() { return sucursal; }
    public void setSucursal(Sucursal sucursal) { this.sucursal = sucursal; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() { return getNombreCompleto() + " (" + usuario + ")"; }
}