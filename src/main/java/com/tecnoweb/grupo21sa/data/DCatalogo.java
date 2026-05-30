package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DCatalogo {

    private final DatabaseConnection conn;

    public DCatalogo(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(String nombre, String tipo, String descripcion) {
        String sql = "INSERT INTO CATALOGO (nombre, tipo, descripcion) VALUES (?,?,?) " +
                     "RETURNING id, nombre, tipo, descripcion";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, nombre); ps.setString(2, tipo.toUpperCase()); ps.setString(3, descripcion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("tipo"), rs.getString("descripcion")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public boolean addProducto(int catalogoId, int productoId) {
        String sql = "INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (?,?) ON CONFLICT DO NOTHING";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, catalogoId); ps.setInt(2, productoId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.addProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean removeProducto(int catalogoId, int productoId) {
        String sql = "DELETE FROM CATALOGO_PRODUCTO WHERE catalogo_id=? AND producto_id=?";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, catalogoId); ps.setInt(2, productoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.removeProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT c.id, c.nombre, c.tipo, c.descripcion, " +
                     "COUNT(cp.producto_id) AS total_productos " +
                     "FROM CATALOGO c LEFT JOIN CATALOGO_PRODUCTO cp ON c.id=cp.catalogo_id " +
                     "WHERE c.activo=TRUE GROUP BY c.id ORDER BY c.id";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("tipo"), rs.getString("descripcion"),
                String.valueOf(rs.getInt("total_productos"))
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public String[] findById(int id) {
        String sql = "SELECT id, nombre, tipo, descripcion FROM CATALOGO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("tipo"), rs.getString("descripcion")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.findById: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public List<String[]> findProductosByCatalogo(int catalogoId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.precio_unitario, p.talla, p.stock_actual " +
                     "FROM PRODUCTO p JOIN CATALOGO_PRODUCTO cp ON p.id=cp.producto_id " +
                     "WHERE cp.catalogo_id=? AND p.activo=TRUE ORDER BY p.nombre";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, catalogoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("precio_unitario"), rs.getString("talla"), rs.getString("stock_actual")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCatalogo.findProductos: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }
}
