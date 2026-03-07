/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.dao;
import com.practica.practica1_2026.conexion.ConexionDB;
import com.practica.practica1_2026.modelo.ConfiguracionJuego;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ludwi
 */

public class ConfiguracionDAO {

    public Map<String, String> obtenerTodosMapa() {
        Map<String, String> mapa = new HashMap<>();
        String sql = "SELECT clave, valor FROM configuracion_juego";
        try (Connection con = new ConexionDB().conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                mapa.put(rs.getString("clave"), rs.getString("valor"));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo configuracion: " + e.getMessage());
        }
        return mapa;
    }

    public List<ConfiguracionJuego> obtenerTodos() {
        List<ConfiguracionJuego> lista = new ArrayList<>();
        String sql = "SELECT * FROM configuracion_juego ORDER BY clave";
        try (Connection con = new ConexionDB().conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                ConfiguracionJuego c = new ConfiguracionJuego();
                c.setIdConfig(rs.getInt("id_config"));
                c.setClave(rs.getString("clave"));
                c.setValor(rs.getString("valor"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo lista configuracion: " + e.getMessage());
        }
        return lista;
    }

    
    public int obtenerValorInt(String clave, int valorPorDefecto) {
        String sql = "SELECT valor FROM configuracion_juego WHERE clave = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, clave);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Integer.parseInt(rs.getString("valor"));
            }
        } catch (Exception e) {
            System.err.println("Error obteniendo config " + clave + ": " + e.getMessage());
        }
        return valorPorDefecto;
    }


    public boolean actualizarValor(String clave, String nuevoValor) {
        String sql = "UPDATE configuracion_juego SET valor = ? WHERE clave = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoValor);
            ps.setString(2, clave);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando config: " + e.getMessage());
            return false;
        }
    }
}
