package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DReporte {

    private final DatabaseConnection conn;

    public DReporte(DatabaseConnection conn) { this.conn = conn; }

    public double totalVentasMes(int anio, int mes) {
        String sql = "SELECT COALESCE(SUM(total),0) FROM VENTA " +
                     "WHERE EXTRACT(YEAR FROM fecha)=? AND EXTRACT(MONTH FROM fecha)=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, anio); ps.setInt(2, mes);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.totalVentasMes: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public long countVentasMes(int anio, int mes) {
        String sql = "SELECT COUNT(*) FROM VENTA " +
                     "WHERE EXTRACT(YEAR FROM fecha)=? AND EXTRACT(MONTH FROM fecha)=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, anio); ps.setInt(2, mes);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.countVentas: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public List<String[]> productosMasVendidos() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.nombre, c.nombre AS categoria, SUM(dp.cantidad) AS total_vendido, " +
                     "SUM(dp.cantidad * dp.precio_unitario) AS ingreso " +
                     "FROM DETALLE_PEDIDO dp " +
                     "JOIN PRODUCTO p ON dp.producto_id=p.id " +
                     "JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "JOIN PEDIDO pe ON dp.pedido_id=pe.id " +
                     "WHERE pe.estado IN ('CONFIRMADO','ENVIADO','ENTREGADO') " +
                     "GROUP BY p.id, p.nombre, c.nombre ORDER BY total_vendido DESC LIMIT 10";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                rs.getString("nombre"), rs.getString("categoria"),
                String.valueOf(rs.getLong("total_vendido")), rs.getString("ingreso")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.masVendidos: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> stockBajo(int limite) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, c.nombre AS categoria, p.stock_actual " +
                     "FROM PRODUCTO p JOIN CATEGORIA c ON p.categoria_id=c.id " +
                     "WHERE p.stock_actual <= ? AND p.activo=TRUE ORDER BY p.stock_actual";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, limite);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("nombre"),
                rs.getString("categoria"), String.valueOf(rs.getInt("stock_actual"))
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.stockBajo: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public long countPedidosPendientes() {
        String sql = "SELECT COUNT(*) FROM PEDIDO WHERE estado='PENDIENTE' AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.pedidosPendientes: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public List<String[]> pedidosPendientes() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT pe.id, u.nombre||' '||u.apellido AS cliente, pe.fecha, pe.telefono " +
                     "FROM PEDIDO pe JOIN USUARIO u ON pe.usuario_id=u.id " +
                     "WHERE pe.estado='PENDIENTE' AND pe.activo=TRUE ORDER BY pe.fecha";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("cliente"),
                rs.getString("fecha"), rs.getString("telefono")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.pedidosPendientes: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public long countCuotasVencidas() {
        String sql = "SELECT COUNT(*) FROM CUOTA WHERE estado='PENDIENTE' AND fecha_vencimiento < CURRENT_DATE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.cuotasVencidas: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public long countUsuarios(String rol) {
        String sql = "SELECT COUNT(*) FROM USUARIO WHERE rol=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, rol);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.countUsuarios: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return 0;
    }

    public List<String[]> cuotasVencidas() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT c.pago_id, c.num_cuota, c.monto, c.fecha_vencimiento, " +
                     "u.nombre||' '||u.apellido AS cliente " +
                     "FROM CUOTA c JOIN PAGO p ON c.pago_id=p.id " +
                     "JOIN VENTA v ON p.venta_id=v.id " +
                     "JOIN PEDIDO pe ON v.pedido_id=pe.id " +
                     "JOIN USUARIO u ON pe.usuario_id=u.id " +
                     "WHERE c.estado='PENDIENTE' AND c.fecha_vencimiento < CURRENT_DATE " +
                     "ORDER BY c.fecha_vencimiento";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("pago_id")), String.valueOf(rs.getInt("num_cuota")),
                rs.getString("monto"), rs.getString("fecha_vencimiento"), rs.getString("cliente")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.cuotasVencidas: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> clientesFrecuentes() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT u.nombre||' '||u.apellido AS cliente, u.email, " +
                     "COUNT(pe.id) AS total_pedidos, COALESCE(SUM(v.total),0) AS total_gastado " +
                     "FROM USUARIO u " +
                     "JOIN PEDIDO pe ON u.id=pe.usuario_id " +
                     "LEFT JOIN VENTA v ON pe.id=v.pedido_id " +
                     "WHERE u.rol='CLIENTE' AND u.activo=TRUE " +
                     "GROUP BY u.id, u.nombre, u.apellido, u.email " +
                     "ORDER BY total_gastado DESC LIMIT 10";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                rs.getString("cliente"), rs.getString("email"),
                String.valueOf(rs.getLong("total_pedidos")), rs.getString("total_gastado")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.clientesFrecuentes: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> gananciasAnio(int anio) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT EXTRACT(MONTH FROM fecha) AS mes, COUNT(*) AS ventas, " +
                     "COALESCE(SUM(total),0) AS total " +
                     "FROM VENTA WHERE EXTRACT(YEAR FROM fecha)=? AND activo=TRUE " +
                     "GROUP BY mes ORDER BY mes";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, anio);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("mes")),
                String.valueOf(rs.getLong("ventas")),
                rs.getString("total")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DReporte.gananciasAnio: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }
}
