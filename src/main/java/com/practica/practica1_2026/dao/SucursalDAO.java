/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.dao;
import com.practica.practica1_2026.conexion.ConexionDB;
import com.practica.practica1_2026.modelo.Sucursal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class SucursalDAO {
    
    public List<Sucursal> obtenerTodas() {
        List<Sucursal> lista = new ArrayList<>();
        String sql = "SELECT * FROM sucursales WHERE activa = TRUE ORDER BY nombre";
        try (Connection con = new ConexionDB().conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo sucursales: " + e.getMessage());
        }
        return lista;
    }

    public Sucursal obtenerPorId(int id) {
        String sql = "SELECT * FROM sucursales WHERE id_sucursal = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error obteniendo sucursal: " + e.getMessage());
        }
        return null;
    }

    public boolean guardar(Sucursal s) {
        String sql = "INSERT INTO sucursales (nombre, direccion) VALUES (?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error guardando sucursal: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Sucursal s) {
        String sql = "UPDATE sucursales SET nombre = ?, direccion = ?, activa = ? WHERE id_sucursal = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            ps.setBoolean(3, s.isActiva());
            ps.setInt(4, s.getIdSucursal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando sucursal: " + e.getMessage());
            return false;
        }
    }

    private Sucursal mapear(ResultSet rs) throws SQLException {
        Sucursal s = new Sucursal();
        s.setIdSucursal(rs.getInt("id_sucursal"));
        s.setNombre(rs.getString("nombre"));
        s.setDireccion(rs.getString("direccion"));
        s.setActiva(rs.getBoolean("activa"));
        s.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        return s;
    }
}

