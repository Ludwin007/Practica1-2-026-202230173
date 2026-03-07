/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.dao;
import com.practica.practica1_2026.conexion.ConexionDB;
import com.practica.practica1_2026.modelo.Producto;
import com.practica.practica1_2026.modelo.Sucursal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class ProductoDAO {

    public List<Producto> obtenerActivosPorSucursal(int idSucursal) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, s.nombre AS nombre_sucursal, s.direccion AS dir_sucursal " +
                     "FROM productos p JOIN sucursales s ON p.id_sucursal = s.id_sucursal " +
                     "WHERE p.id_sucursal = ? AND p.activo = TRUE ORDER BY p.nombre";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo productos: " + e.getMessage());
        }
        return lista;
    }

    public List<Producto> obtenerTodosPorSucursal(int idSucursal) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, s.nombre AS nombre_sucursal, s.direccion AS dir_sucursal " +
                     "FROM productos p JOIN sucursales s ON p.id_sucursal = s.id_sucursal " +
                     "WHERE p.id_sucursal = ? ORDER BY p.nombre";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo todos los productos: " + e.getMessage());
        }
        return lista;
    }

    public boolean guardar(Producto p) {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, id_sucursal) VALUES (?, ?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getSucursal().getIdSucursal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error guardando producto: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio = ?, activo = ? WHERE id_producto = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setBoolean(4, p.isActivo());
            ps.setInt(5, p.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando producto: " + e.getMessage());
            return false;
        }
    }

    public boolean desactivar(int idProducto) {
        String sql = "UPDATE productos SET activo = FALSE WHERE id_producto = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error desactivando producto: " + e.getMessage());
            return false;
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getDouble("precio"));
        p.setActivo(rs.getBoolean("activo"));
        p.setFechaCreacion(rs.getTimestamp("fecha_creacion"));

        Sucursal s = new Sucursal();
        s.setIdSucursal(rs.getInt("id_sucursal"));
        s.setNombre(rs.getString("nombre_sucursal"));
        s.setDireccion(rs.getString("dir_sucursal"));
        p.setSucursal(s);

        return p;
    }
}
