package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DInventario {

    private final DatabaseConnection conn;

    public DInventario(DatabaseConnection conn) { this.conn = conn; }

    public String[] registrar(int productoId, int usuarioId, String tipo, int cantidad,
                               double costoUnitario, String tecnica, String observacion) {
        String sql = "INSERT INTO INVENTARIO (producto_id, usuario_id, tipo, cantidad, " +
                     "costo_unitario, tecnica, observacion) VALUES (?,?,?,?,?,?,?) " +
                     "RETURNING id, tipo, cantidad, costo_unitario, fecha";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId); ps.setInt(2, usuarioId);
            ps.setString(3, tipo.toUpperCase()); ps.setInt(4, cantidad);
            ps.setDouble(5, costoUnitario); ps.setString(6, tecnica.toUpperCase());
            ps.setString(7, observacion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Actualizar stock del producto
                String signo = tipo.equalsIgnoreCase("INGRESO") ? "+" : "-";
                actualizarStock(productoId, tipo.equalsIgnoreCase("INGRESO") ? cantidad : -cantidad);
                return new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("tipo"),
                    String.valueOf(rs.getInt("cantidad")), rs.getString("costo_unitario"),
                    rs.getString("fecha")
                };
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.registrar: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    private void actualizarStock(int productoId, int delta) throws SQLException {
        String sql = "UPDATE PRODUCTO SET stock_actual = stock_actual + ? WHERE id=?";
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, delta); ps.setInt(2, productoId);
            ps.executeUpdate();
        }
    }

    public int getStockActual(int productoId) {
        String sql = "SELECT stock_actual FROM PRODUCTO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("stock_actual");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.getStock: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return -1;
    }

    public List<String[]> findByProducto(int productoId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT i.id, i.tipo, i.cantidad, i.costo_unitario, i.tecnica, i.fecha, i.observacion " +
                     "FROM INVENTARIO i WHERE i.producto_id=? ORDER BY i.fecha DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("tipo"),
                String.valueOf(rs.getInt("cantidad")), rs.getString("costo_unitario"),
                rs.getString("tecnica"), rs.getString("fecha"), rs.getString("observacion")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.findByProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT i.id, p.nombre AS producto, i.tipo, i.cantidad, i.costo_unitario, i.tecnica, i.fecha " +
                     "FROM INVENTARIO i JOIN PRODUCTO p ON i.producto_id=p.id ORDER BY i.fecha DESC LIMIT 100";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("producto"),
                rs.getString("tipo"), String.valueOf(rs.getInt("cantidad")),
                rs.getString("costo_unitario"), rs.getString("tecnica"), rs.getString("fecha")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    // Costo Promedio Ponderado
    public double costoPromedio(int productoId) {
        String sql = "SELECT COALESCE(SUM(cantidad * costo_unitario) / NULLIF(SUM(cantidad),0), 0) AS promedio " +
                     "FROM INVENTARIO WHERE producto_id=? AND tipo='INGRESO'";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("promedio");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.costoPromedio: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    // PEPS: costo del ingreso más antiguo disponible
    public double valorPEPS(int productoId) {
        String sql = "SELECT costo_unitario FROM INVENTARIO WHERE producto_id=? AND tipo='INGRESO' " +
                     "ORDER BY fecha ASC LIMIT 1";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("costo_unitario");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.valorPEPS: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    // UEPS: costo del ingreso más reciente
    public double valorUEPS(int productoId) {
        String sql = "SELECT costo_unitario FROM INVENTARIO WHERE producto_id=? AND tipo='INGRESO' " +
                     "ORDER BY fecha DESC LIMIT 1";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("costo_unitario");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DInventario.valorUEPS: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }
}
