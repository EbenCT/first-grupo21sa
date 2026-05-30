package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DProducto {

    private final DatabaseConnection conn;

    public DProducto(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(int categoriaId, String nombre, String descripcion,
                         double precio, String talla, String imagenUrl, String qrCode) {
        String sql = "INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio_unitario, " +
                     "talla, imagen_url, qr_code) VALUES (?,?,?,?,?,?,?) " +
                     "RETURNING id, nombre, precio_unitario, talla, qr_code, stock_actual";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            ps.setString(2, nombre);
            ps.setString(3, descripcion);
            ps.setDouble(4, precio);
            ps.setString(5, talla);
            ps.setString(6, imagenUrl);
            ps.setString(7, qrCode);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("precio_unitario"), rs.getString("talla"),
                rs.getString("qr_code"), rs.getString("stock_actual")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public boolean update(int id, int categoriaId, String nombre, String descripcion,
                          double precio, String talla, String imagenUrl, String qrCode) {
        String sql = "UPDATE PRODUCTO SET categoria_id=?, nombre=?, descripcion=?, " +
                     "precio_unitario=?, talla=?, imagen_url=?, qr_code=? " +
                     "WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, categoriaId); ps.setString(2, nombre);
            ps.setString(3, descripcion); ps.setDouble(4, precio);
            ps.setString(5, talla); ps.setString(6, imagenUrl);
            ps.setString(7, qrCode); ps.setInt(8, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.update: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "UPDATE PRODUCTO SET activo=FALSE WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.delete: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.descripcion, p.precio_unitario, p.talla, " +
                     "p.imagen_url, p.qr_code, p.stock_actual, c.nombre AS categoria " +
                     "FROM PRODUCTO p JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "WHERE p.activo=TRUE ORDER BY p.id";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("descripcion"), rs.getString("precio_unitario"),
                rs.getString("talla"), rs.getString("imagen_url"),
                rs.getString("qr_code"), rs.getString("stock_actual"), rs.getString("categoria")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public String[] findById(int id) {
        String sql = "SELECT p.id, p.nombre, p.descripcion, p.precio_unitario, p.talla, " +
                     "p.imagen_url, p.qr_code, p.stock_actual, c.nombre AS categoria " +
                     "FROM PRODUCTO p JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "WHERE p.id=? AND p.activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("descripcion"), rs.getString("precio_unitario"),
                rs.getString("talla"), rs.getString("imagen_url"),
                rs.getString("qr_code"), rs.getString("stock_actual"), rs.getString("categoria")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.findById: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public List<String[]> findByCategoria(int categoriaId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.precio_unitario, p.talla, p.stock_actual, c.nombre AS categoria " +
                     "FROM PRODUCTO p JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "WHERE p.categoria_id=? AND p.activo=TRUE ORDER BY p.nombre";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("precio_unitario"), rs.getString("talla"),
                rs.getString("stock_actual"), rs.getString("categoria")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.findByCategoria: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> findByTalla(String talla) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.precio_unitario, p.talla, p.stock_actual, c.nombre AS categoria " +
                     "FROM PRODUCTO p JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "WHERE UPPER(p.talla)=? AND p.activo=TRUE ORDER BY p.nombre";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, talla.toUpperCase());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("precio_unitario"), rs.getString("talla"),
                rs.getString("stock_actual"), rs.getString("categoria")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.findByTalla: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public boolean updateStock(int id, int cantidad) {
        String sql = "UPDATE PRODUCTO SET stock_actual=stock_actual+? WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.updateStock: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public int getStockActual(int id) {
        String sql = "SELECT stock_actual FROM PRODUCTO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("stock_actual");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DProducto.getStock: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return -1;
    }
}
