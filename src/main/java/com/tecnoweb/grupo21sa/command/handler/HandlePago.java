package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BPago;
import java.util.List;

public class HandlePago {

    public static String execute(String action, String params) {
        switch (action) {
            case "contado":     return contado(params);
            case "credito":     return credito(params);
            case "findByVenta": return findByVenta(params);
            case "findAll":     return findAll();
            default:            return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String contado(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 3) return "ERROR: Uso: pago contado (ventaId, montoTotal, fechaPago)\nFecha formato: yyyy-MM-dd";
        try {
            return new BPago().contado(Integer.parseInt(p[0].trim()),
                    Double.parseDouble(p[1].trim()), p[2].trim());
        } catch (NumberFormatException e) { return "ERROR: ventaId entero, montoTotal decimal."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String credito(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 4) return "ERROR: Uso: pago credito (ventaId, montoTotal, numCuotas, fechaInicio)\nFecha formato: yyyy-MM-dd";
        try {
            return new BPago().credito(Integer.parseInt(p[0].trim()),
                    Double.parseDouble(p[1].trim()), Integer.parseInt(p[2].trim()), p[3].trim());
        } catch (NumberFormatException e) { return "ERROR: ventaId y numCuotas enteros, monto decimal."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByVenta(String params) {
        try {
            int ventaId = Integer.parseInt(params.trim());
            List<String[]> list = new BPago().findByVenta(ventaId);
            if (list == null || list.isEmpty()) return "No hay pagos para la venta ID: " + ventaId;
            StringBuilder sb = new StringBuilder("=== PAGOS VENTA #" + ventaId + " ===\n");
            for (String[] p : list)
                sb.append(String.format("Pago ID: %s | %s | Bs. %s | Cuotas: %s | Fecha: %s\n",
                          p[0], p[1], p[2], p[3], p[4]));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El ventaId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BPago().findAll();
            if (list == null || list.isEmpty()) return "No hay pagos registrados.";
            StringBuilder sb = new StringBuilder("=== PAGOS ===\n");
            for (String[] p : list)
                sb.append(String.format("Pago #%s | Venta: #%s | %s | Bs. %s | Cuotas: %s\n",
                          p[0], p[1], p[2], p[3], p[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }
}
