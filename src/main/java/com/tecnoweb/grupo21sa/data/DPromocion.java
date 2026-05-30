package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DPromocion {

    private final DatabaseConnection conn;

    public DPromocion(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(String nombre, String descripcion, double descuento,
                         String fechaInicio, String fechaFin) {
        String sql = "INSERT INTO PROMOCION (nombre, descripcion, descuento, fecha_inicio, fecha_fin) " +
                     "VALUES (?,?,?,?,?) RETURNING id, nombre, descuento, fecha_inicio, fecha_fin";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, nombre); ps.setString(2, descripcion);
            ps.setDouble(3, descuento);
            ps.setDate(4, Date.valueOf(fechaInicio));
            ps.setDate(5, Date.valueOf(fechaFin));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("descuento"), rs.getString("fecha_inicio"), rs.getString("fecha_fin")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPromocion.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public boolean addProducto(int promocionId, int productoId) {
        String sql = "INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (?,?) ON CONFLICT DO NOTHING";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, promocionId); ps.setInt(2, productoId);
            ps.executeUpdate(); return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPromocion.addProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "UPDATE PROMOCION SET activo=FALSE WHERE id=?";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPromocion.delete: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.descuento, p.fecha_inicio, p.fecha_fin, " +
                     "COUNT(pp.producto_id) AS total " +
                     "FROM PROMOCION p LEFT JOIN PRODUCTO_PROMOCION pp ON p.id=pp.promocion_id " +
                     "WHERE p.activo=TRUE AND p.fecha_fin >= CURRENT_DATE " +
                     "GROUP BY p.id ORDER BY p.fecha_fin";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("descuento"), rs.getString("fecha_inicio"),
                rs.getString("fecha_fin"), String.valueOf(rs.getInt("total"))
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPromocion.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }
}
