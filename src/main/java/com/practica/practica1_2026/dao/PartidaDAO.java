/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.dao;
import com.practica.practica1_2026.conexion.ConexionDB;
import com.practica.practica1_2026.modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class PartidaDAO {

    public int crearPartida(Partida partida) {
        String sql = "INSERT INTO partidas (id_usuario, id_sucursal, nivel_maximo_alcanzado, estado) VALUES (?, ?, 1, 'EN_CURSO')";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, partida.getJugador().getIdUsuario());
            ps.setInt(2, partida.getSucursal().getIdSucursal());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int id = keys.getInt(1);
                partida.setIdPartida(id);
                return id;
            }
        } catch (SQLException e) {
            System.err.println("Error creando partida: " + e.getMessage());
        }
        return -1;
    }
    
    public int guardarPedido(Pedido pedido) {
        String sql = "INSERT INTO pedidos (id_partida, id_producto, estado, tiempo_limite, nivel_generado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, pedido.getIdPartida());
            ps.setInt(2, pedido.getProducto().getIdProducto());
            ps.setString(3, pedido.getEstado());
            ps.setInt(4, pedido.getTiempoLimite());
            ps.setInt(5, pedido.getNivelGenerado());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int id = keys.getInt(1);
                pedido.setIdPedido(id);
                registrarCambioEstado(id, null, Pedido.RECIBIDA);
                return id;
            }
        } catch (SQLException e) {
            System.err.println("Error guardando pedido: " + e.getMessage());
        }
        return -1;
    }

    public boolean actualizarEstadoPedido(int idPedido, String estadoAnterior, String estadoNuevo) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id_pedido = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estadoNuevo);
            ps.setInt(2, idPedido);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                registrarCambioEstado(idPedido, estadoAnterior, estadoNuevo);
            }
            return ok;
        } catch (SQLException e) {
            System.err.println("Error actualizando estado pedido: " + e.getMessage());
            return false;
        }
    }

    public boolean entregarPedido(int idPedido, String estadoAnterior, int puntos) {
        String sql = "UPDATE pedidos SET estado = 'LISTA', tiempo_entrega = NOW(), puntos_obtenidos = ? WHERE id_pedido = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, puntos);
            ps.setInt(2, idPedido);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                registrarCambioEstado(idPedido, estadoAnterior, Pedido.LISTA);
            }
            return ok;
        } catch (SQLException e) {
            System.err.println("Error entregando pedido: " + e.getMessage());
            return false;
        }
    }

    public void registrarCambioEstado(int idPedido, String anterior, String nuevo) {
        String sql = "INSERT INTO historial_estados (id_pedido, estado_anterior, estado_nuevo) VALUES (?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPedido);
            if (anterior != null) ps.setString(2, anterior);
            else ps.setNull(2, Types.VARCHAR);
            ps.setString(3, nuevo);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error registrando historial: " + e.getMessage());
        }
    }

    public boolean finalizarPartida(Partida p) {
        String sql = "UPDATE partidas SET puntaje_final = ?, nivel_maximo_alcanzado = ?, " +
                     "pedidos_completados = ?, pedidos_cancelados = ?, pedidos_no_entregados = ?, " +
                     "fecha_fin = NOW(), estado = 'FINALIZADA' WHERE id_partida = ?";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getPuntajeFinal());
            ps.setInt(2, p.getNivelMaximoAlcanzado());
            ps.setInt(3, p.getPedidosCompletados());
            ps.setInt(4, p.getPedidosCancelados());
            ps.setInt(5, p.getPedidosNoEntregados());
            ps.setInt(6, p.getIdPartida());
            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                guardarPuntaje(p);
            }
            return ok;
        } catch (SQLException e) {
            System.err.println("Error finalizando partida: " + e.getMessage());
            return false;
        }
    }

    private void guardarPuntaje(Partida p) {
        String sql = "INSERT INTO puntajes (id_partida, id_usuario, id_sucursal, puntaje, nivel_alcanzado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPartida());
            ps.setInt(2, p.getJugador().getIdUsuario());
            ps.setInt(3, p.getSucursal().getIdSucursal());
            ps.setInt(4, p.getPuntajeFinal());
            ps.setInt(5, p.getNivelMaximoAlcanzado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error guardando puntaje: " + e.getMessage());
        }
    }

  
    public void registrarSubidaNivel(int idPartida, int nivel, int puntajeActual) {
        String sql = "INSERT INTO niveles_alcanzados (id_partida, nivel, puntaje_al_alcanzar) VALUES (?, ?, ?)";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPartida);
            ps.setInt(2, nivel);
            ps.setInt(3, puntajeActual);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error registrando nivel: " + e.getMessage());
        }
    }

    public List<Object[]> obtenerRankingSucursal(int idSucursal) {
        List<Object[]> ranking = new ArrayList<>();
        String sql = "SELECT u.nombre, u.apellido, MAX(p.puntaje) AS mejor_puntaje, COUNT(p.id_puntaje) AS partidas " +
                     "FROM puntajes p JOIN usuarios u ON p.id_usuario = u.id_usuario " +
                     "WHERE p.id_sucursal = ? " +
                     "GROUP BY u.id_usuario, u.nombre, u.apellido " +
                     "ORDER BY mejor_puntaje DESC LIMIT 10";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] fila = {
                    rs.getString("nombre") + " " + rs.getString("apellido"),
                    rs.getInt("mejor_puntaje"),
                    rs.getInt("partidas")
                };
                ranking.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo ranking: " + e.getMessage());
        }
        return ranking;
    }


    public List<Object[]> obtenerRankingGlobal() {
        List<Object[]> ranking = new ArrayList<>();
        String sql = "SELECT u.nombre, u.apellido, s.nombre AS sucursal, MAX(p.puntaje) AS mejor_puntaje, COUNT(p.id_puntaje) AS partidas " +
                     "FROM puntajes p " +
                     "JOIN usuarios u ON p.id_usuario = u.id_usuario " +
                     "JOIN sucursales s ON p.id_sucursal = s.id_sucursal " +
                     "GROUP BY u.id_usuario, u.nombre, u.apellido, s.nombre " +
                     "ORDER BY mejor_puntaje DESC LIMIT 20";
        try (Connection con = new ConexionDB().conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getString("nombre") + " " + rs.getString("apellido"),
                    rs.getString("sucursal"),
                    rs.getInt("mejor_puntaje"),
                    rs.getInt("partidas")
                };
                ranking.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo ranking global: " + e.getMessage());
        }
        return ranking;
    }

    public List<Object[]> obtenerEstadisticasSucursal(int idSucursal) {
        List<Object[]> stats = new ArrayList<>();
        String sql = "SELECT u.nombre, u.apellido, pt.fecha_inicio, pt.puntaje_final, " +
                     "pt.pedidos_completados, pt.pedidos_cancelados, pt.pedidos_no_entregados, pt.nivel_maximo_alcanzado " +
                     "FROM partidas pt JOIN usuarios u ON pt.id_usuario = u.id_usuario " +
                     "WHERE pt.id_sucursal = ? AND pt.estado = 'FINALIZADA' " +
                     "ORDER BY pt.fecha_inicio DESC";
        try (Connection con = new ConexionDB().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] fila = {
                    rs.getString("nombre") + " " + rs.getString("apellido"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getInt("puntaje_final"),
                    rs.getInt("pedidos_completados"),
                    rs.getInt("pedidos_cancelados"),
                    rs.getInt("pedidos_no_entregados"),
                    rs.getInt("nivel_maximo_alcanzado")
                };
                stats.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo estadisticas: " + e.getMessage());
        }
        return stats;
    }
}
