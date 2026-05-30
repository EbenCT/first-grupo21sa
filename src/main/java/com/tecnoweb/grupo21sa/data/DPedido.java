package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DPedido {

    private final DatabaseConnection conn;

    public DPedido(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(int usuarioId, String direccion, String telefono, String referencia) {
        String sql = "INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia) " +
                     "VALUES (?,?,?,?) RETURNING id, fecha, estado";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, usuarioId); ps.setString(2, direccion);
            ps.setString(3, telefono); ps.setString(4, referencia);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("fecha"), rs.getString("estado")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public boolean addProducto(int pedidoId, int productoId, int cantidad, double precio) {
        String sql = "INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario) " +
                     "VALUES (?,?,?,?)";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pedidoId); ps.setInt(2, productoId);
            ps.setInt(3, cantidad); ps.setDouble(4, precio);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.addProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean removeProducto(int pedidoId, int productoId) {
        String sql = "DELETE FROM DETALLE_PEDIDO WHERE pedido_id=? AND producto_id=?";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pedidoId); ps.setInt(2, productoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.removeProducto: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean updateEstado(int id, String estado) {
        String sql = "UPDATE PEDIDO SET estado=? WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, estado.toUpperCase()); ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.updateEstado: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "UPDATE PEDIDO SET activo=FALSE WHERE id=? AND estado='PENDIENTE'";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.delete: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, u.nombre||' '||u.apellido AS cliente, p.fecha, p.estado, " +
                     "p.direccion, p.telefono, " +
                     "COALESCE(SUM(dp.cantidad * dp.precio_unitario), 0) AS total " +
                     "FROM PEDIDO p JOIN USUARIO u ON p.usuario_id=u.id " +
                     "LEFT JOIN DETALLE_PEDIDO dp ON p.id=dp.pedido_id " +
                     "WHERE p.activo=TRUE GROUP BY p.id, u.nombre, u.apellido ORDER BY p.id DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("cliente"),
                rs.getString("fecha"), rs.getString("estado"),
                rs.getString("direccion"), rs.getString("telefono"), rs.getString("total")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public String[] findById(int id) {
        String sql = "SELECT p.id, u.nombre||' '||u.apellido AS cliente, p.fecha, p.estado, " +
                     "p.direccion, p.telefono, p.referencia " +
                     "FROM PEDIDO p JOIN USUARIO u ON p.usuario_id=u.id " +
                     "WHERE p.id=? AND p.activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("cliente"),
                rs.getString("fecha"), rs.getString("estado"),
                rs.getString("direccion"), rs.getString("telefono"), rs.getString("referencia")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.findById: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public List<String[]> findByUsuario(int usuarioId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.fecha, p.estado, p.direccion, " +
                     "COALESCE(SUM(dp.cantidad * dp.precio_unitario),0) AS total " +
                     "FROM PEDIDO p LEFT JOIN DETALLE_PEDIDO dp ON p.id=dp.pedido_id " +
                     "WHERE p.usuario_id=? AND p.activo=TRUE GROUP BY p.id ORDER BY p.id DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("fecha"),
                rs.getString("estado"), rs.getString("direccion"), rs.getString("total")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.findByUsuario: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> findByEstado(String estado) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, u.nombre||' '||u.apellido AS cliente, p.fecha, p.estado, p.telefono " +
                     "FROM PEDIDO p JOIN USUARIO u ON p.usuario_id=u.id " +
                     "WHERE p.estado=? AND p.activo=TRUE ORDER BY p.fecha";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, estado.toUpperCase());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("cliente"),
                rs.getString("fecha"), rs.getString("estado"), rs.getString("telefono")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.findByEstado: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> getDetalle(int pedidoId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.nombre, dp.cantidad, dp.precio_unitario, " +
                     "dp.cantidad * dp.precio_unitario AS subtotal " +
                     "FROM DETALLE_PEDIDO dp JOIN PRODUCTO p ON dp.producto_id=p.id " +
                     "WHERE dp.pedido_id=?";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pedidoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                rs.getString("nombre"), String.valueOf(rs.getInt("cantidad")),
                rs.getString("precio_unitario"), rs.getString("subtotal")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.getDetalle: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public double getStockProducto(int productoId) {
        String sql = "SELECT stock_actual FROM PRODUCTO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("stock_actual");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.getStock: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return -1;
    }

    public double getPrecioProducto(int productoId) {
        String sql = "SELECT precio_unitario FROM PRODUCTO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, productoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("precio_unitario");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPedido.getPrecio: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return -1;
    }
}
