package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DPago {

    private final DatabaseConnection conn;

    public DPago(DatabaseConnection conn) { this.conn = conn; }

    public String[] saveContado(int ventaId, double montoTotal, String fechaPago) {
        String sql = "INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago) " +
                     "VALUES (?,?,?,1,?) RETURNING id, modalidad, monto_total, fecha_pago";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, ventaId); ps.setString(2, "CONTADO");
            ps.setDouble(3, montoTotal); ps.setDate(4, Date.valueOf(fechaPago));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("modalidad"),
                rs.getString("monto_total"), rs.getString("fecha_pago")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.saveContado: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public String[] saveCredito(int ventaId, double montoTotal, int numCuotas, String fechaInicio) {
        String sql = "INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago) " +
                     "VALUES (?,?,?,?,?) RETURNING id, modalidad, monto_total, num_cuotas, fecha_pago";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, ventaId); ps.setString(2, "CREDITO");
            ps.setDouble(3, montoTotal); ps.setInt(4, numCuotas);
            ps.setDate(5, Date.valueOf(fechaInicio));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String pagoId = String.valueOf(rs.getInt("id"));
                // Generar cuotas automáticamente
                generarCuotas(Integer.parseInt(pagoId), montoTotal, numCuotas, fechaInicio);
                return new String[]{
                    pagoId, rs.getString("modalidad"),
                    rs.getString("monto_total"), rs.getString("num_cuotas"), rs.getString("fecha_pago")
                };
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.saveCredito: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    private void generarCuotas(int pagoId, double montoTotal, int numCuotas, String fechaInicio) throws SQLException {
        double montoCuota = Math.round((montoTotal / numCuotas) * 100.0) / 100.0;
        String sql = "INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento) VALUES (?,?,?,?)";
        Date fecha = Date.valueOf(fechaInicio);
        for (int i = 1; i <= numCuotas; i++) {
            // Calcular fecha de vencimiento: +1 mes por cuota
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(fecha); cal.add(java.util.Calendar.MONTH, i - 1);
            Date vencimiento = new Date(cal.getTimeInMillis());
            try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
                ps.setInt(1, pagoId); ps.setInt(2, i);
                ps.setDouble(3, i == numCuotas ? montoTotal - montoCuota * (numCuotas - 1) : montoCuota);
                ps.setDate(4, vencimiento);
                ps.executeUpdate();
            }
        }
    }

    public List<String[]> findByVenta(int ventaId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, modalidad, monto_total, num_cuotas, fecha_pago FROM PAGO WHERE venta_id=?";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, ventaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), rs.getString("modalidad"),
                rs.getString("monto_total"), rs.getString("num_cuotas"), rs.getString("fecha_pago")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.findByVenta: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT p.id, p.venta_id, p.modalidad, p.monto_total, p.num_cuotas, p.fecha_pago " +
                     "FROM PAGO p WHERE p.activo=TRUE ORDER BY p.id DESC";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")), String.valueOf(rs.getInt("venta_id")),
                rs.getString("modalidad"), rs.getString("monto_total"),
                rs.getString("num_cuotas"), rs.getString("fecha_pago")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    // ===================== CUOTAS =====================
    public boolean pagarCuota(int pagoId, int numCuota, String fechaPago) {
        String sql = "UPDATE CUOTA SET estado='PAGADO', fecha_pago_real=? " +
                     "WHERE pago_id=? AND num_cuota=? AND estado='PENDIENTE'";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaPago)); ps.setInt(2, pagoId); ps.setInt(3, numCuota);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.pagarCuota: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return false;
    }

    public List<String[]> findCuotasByPago(int pagoId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT num_cuota, monto, fecha_vencimiento, estado, fecha_pago_real " +
                     "FROM CUOTA WHERE pago_id=? ORDER BY num_cuota";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pagoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("num_cuota")), rs.getString("monto"),
                rs.getString("fecha_vencimiento"), rs.getString("estado"),
                rs.getString("fecha_pago_real")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DPago.findCuotas: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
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
            System.err.println("[DB ERROR] DPago.cuotasVencidas: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }
}
