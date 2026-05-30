package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DVenta {

    private final DatabaseConnection conn;

    public DVenta(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(int pedidoId, int vendedorId) {
        String sql = "INSERT INTO VENTA (pedido_id, usuario_id, total) " +
                     "VALUES (?, ?, (SELECT COALESCE(SUM(dp.cantidad * dp.precio_unitario),0) " +
                     "              FROM DETALLE_PEDIDO dp WHERE dp.pedido_id=?)) " +
                     "RETURNING id, total, fecha";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pedidoId); ps.setInt(2, vendedorId); ps.setInt(3, pedidoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String[] result = new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("total"), rs.getString("fecha")
                };
                // Actualizar estado del pedido a CONFIRMADO
                updatePedidoEstado(pedidoId, "CONFIRMADO");
                // Descontar stock de cada producto del detalle
                descontarStock(pedidoId);
                return result;
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    private void updatePedidoEstado(int pedidoId, String estado) throws SQLException {
        String sql = "UPDATE PEDIDO SET estado=? WHERE id=?";
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, estado); ps.setInt(2, pedidoId); ps.executeUpdate();
        }
    }

    private void descontarStock(int pedidoId) throws SQLException {
        String sql = "UPDATE PRODUCTO SET stock_actual = stock_actual - dp.cantidad " +
                     "FROM DETALLE_PEDIDO dp " +
                     "WHERE PRODUCTO.id = dp.producto_id AND dp.pedido_id = ?";
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pedidoId);
            int rows = ps.executeUpdate();
            System.out.println("[STOCK] Descontado stock de " + rows + " producto(s) del pedido #" + pedidoId);
        }
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT v.id, p.id AS pedido_id, u.nombre||' '||u.apellido AS vendedor, " +
                     "v.total, v.fecha " +
                     "FROM VENTA v JOIN PEDIDO p ON v.pedido_id=p.id " +
                     "JOIN USUARIO u ON v.usuario_id=u.id " +
                     "WHERE v.activo=TRUE ORDER BY v.id DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), String.valueOf(rs.getInt("pedido_id")),
                rs.getString("vendedor"), rs.getString("total"), rs.getString("fecha")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public String[] findById(int id) {
        String sql = "SELECT v.id, p.id AS pedido_id, u.nombre||' '||u.apellido AS vendedor, " +
                     "v.total, v.fecha FROM VENTA v " +
                     "JOIN PEDIDO p ON v.pedido_id=p.id JOIN USUARIO u ON v.usuario_id=u.id " +
                     "WHERE v.id=? AND v.activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), String.valueOf(rs.getInt("pedido_id")),
                rs.getString("vendedor"), rs.getString("total"), rs.getString("fecha")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.findById: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public List<String[]> findByFecha(String fechaInicio, String fechaFin) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT v.id, v.total, v.fecha FROM VENTA v " +
                     "WHERE v.activo=TRUE AND DATE(v.fecha) BETWEEN ? AND ? ORDER BY v.fecha";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaInicio)); ps.setDate(2, Date.valueOf(fechaFin));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("total"), rs.getString("fecha")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.findByFecha: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public double totalMes(int anio, int mes) {
        String sql = "SELECT COALESCE(SUM(total),0) FROM VENTA " +
                     "WHERE EXTRACT(YEAR FROM fecha)=? AND EXTRACT(MONTH FROM fecha)=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, anio); ps.setInt(2, mes);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.totalMes: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public List<String[]> findByProducto(int productoId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT v.id AS venta_id, v.fecha, dp.cantidad, dp.precio_unitario, " +
                     "dp.cantidad * dp.precio_unitario AS subtotal " +
                     "FROM DETALLE_PEDIDO dp " +
                     "JOIN PEDIDO pe ON dp.pedido_id=pe.id " +
                     "JOIN VENTA v ON v.pedido_id=pe.id " +
                     "WHERE dp.producto_id=? AND v.activo=TRUE ORDER BY v.fecha DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("venta_id")), rs.getString("fecha"),
                String.valueOf(rs.getInt("cantidad")), rs.getString("precio_unitario"),
                rs.getString("subtotal")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DVenta.findByProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }
}
