/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.dao;
import com.practica.practica1_2026.conexion.ConexionDB;
import com.practica.practica1_2026.modelo.Rol;
import com.practica.practica1_2026.modelo.Sucursal;
import com.practica.practica1_2026.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class UsuarioDAO {
    public Usuario login(String usuario, String contrasena) {
        String sql = "SELECT u.*, r.nombre AS nombre_rol, r.descripcion AS desc_rol, " +
                     "s.nombre AS nombre_sucursal, s.direccion AS dir_sucursal " +
                     "FROM usuarios u " +
                     "JOIN roles r ON u.id_rol = r.id_rol " +
                     "LEFT JOIN sucursales s ON u.id_sucursal = s.id_sucursal " +
                     "WHERE u.usuario = ? AND u.contrasena = ? AND u.activo = TRUE";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearUsuario(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error en login: " + e.getMessage());
        }
        return null;
    }

    public boolean registrarUsuario(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, apellido, usuario, contrasena, id_rol, id_sucursal) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getUsuario());
            ps.setString(4, u.getContrasena());
            ps.setInt(5, u.getRol().getIdRol());
            if (u.getSucursal() != null) {
                ps.setInt(6, u.getSucursal().getIdSucursal());
            } else {
                ps.setNull(6, Types.INTEGER);
            }
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean existeUsuario(String nombreUsuario) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE usuario = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error verificando usuario duplicado: " + e.getMessage());
        }
        return false;
    }

    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, r.nombre AS nombre_rol, r.descripcion AS desc_rol, " +
                     "s.nombre AS nombre_sucursal, s.direccion AS dir_sucursal " +
                     "FROM usuarios u " +
                     "JOIN roles r ON u.id_rol = r.id_rol " +
                     "LEFT JOIN sucursales s ON u.id_sucursal = s.id_sucursal " +
                     "ORDER BY u.nombre";
        try (Connection con = new ConexionDB().conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo usuarios: " + e.getMessage());
        }
        return lista;
    }


    public List<Usuario> obtenerJugadoresPorSucursal(int idSucursal) {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, r.nombre AS nombre_rol, r.descripcion AS desc_rol, " +
                     "s.nombre AS nombre_sucursal, s.direccion AS dir_sucursal " +
                     "FROM usuarios u " +
                     "JOIN roles r ON u.id_rol = r.id_rol " +
                     "LEFT JOIN sucursales s ON u.id_sucursal = s.id_sucursal " +
                     "WHERE u.id_sucursal = ? AND r.nombre = 'JUGADOR' AND u.activo = TRUE";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo jugadores: " + e.getMessage());
        }
        return lista;
    }

    public boolean asignarSucursal(int idUsuario, int idSucursal) {
        String sql = "UPDATE usuarios SET id_sucursal = ? WHERE id_usuario = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error asignando sucursal: " + e.getMessage());
            return false;
        }
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setNombre(rs.getString("nombre"));
        u.setApellido(rs.getString("apellido"));
        u.setUsuario(rs.getString("usuario"));
        u.setContrasena(rs.getString("contrasena"));
        u.setActivo(rs.getBoolean("activo"));
        u.setFechaRegistro(rs.getTimestamp("fecha_registro"));

        Rol rol = new Rol();
        rol.setIdRol(rs.getInt("id_rol"));
        rol.setNombre(rs.getString("nombre_rol"));
        rol.setDescripcion(rs.getString("desc_rol"));
        u.setRol(rol);

        if (rs.getObject("id_sucursal") != null) {
            Sucursal s = new Sucursal();
            s.setIdSucursal(rs.getInt("id_sucursal"));
            s.setNombre(rs.getString("nombre_sucursal"));
            s.setDireccion(rs.getString("dir_sucursal"));
            u.setSucursal(s);
        }

        return u;
    }
}
