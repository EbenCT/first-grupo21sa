package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BPago;
import java.util.List;

public class HandleCuota {

    public static String execute(String action, String params) {
        switch (action) {
            case "pagarCuota":  return pagarCuota(params);
            case "findByPago":  return findByPago(params);
            case "vencidas":    return vencidas();
            default:            return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String pagarCuota(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 3) return "ERROR: Uso: cuota pagarCuota (pagoId, numCuota, fechaPago)\nFecha formato: yyyy-MM-dd";
        try {
            return new BPago().pagarCuota(Integer.parseInt(p[0].trim()),
                    Integer.parseInt(p[1].trim()), p[2].trim());
        } catch (NumberFormatException e) { return "ERROR: pagoId y numCuota deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByPago(String params) {
        try {
            int pagoId = Integer.parseInt(params.trim());
            List<String[]> list = new BPago().findCuotasByPago(pagoId);
            if (list == null || list.isEmpty()) return "No hay cuotas para el pago ID: " + pagoId;
            StringBuilder sb = new StringBuilder("=== CUOTAS PAGO #" + pagoId + " ===\n");
            double pendiente = 0;
            for (String[] c : list) {
                String icono = "PAGADO".equals(c[3]) ? "[✓]" : "[!]";
                sb.append(String.format("%s Cuota #%s | Bs. %s | Vence: %s | %s",
                          icono, c[0], c[1], c[2], c[3]));
                if (c[4] != null) sb.append(" | Pagado: " + c[4]);
                sb.append("\n");
                if ("PENDIENTE".equals(c[3])) pendiente += Double.parseDouble(c[1]);
            }
            sb.append(String.format("Saldo pendiente: Bs. %.2f", pendiente));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El pagoId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String vencidas() {
        try {
            List<String[]> list = new BPago().cuotasVencidas();
            if (list == null || list.isEmpty()) return "No hay cuotas vencidas. Todo al dia!";
            StringBuilder sb = new StringBuilder("=== CUOTAS VENCIDAS ===\n");
            double total = 0;
            for (String[] c : list) {
                sb.append(String.format("[VENCIDA] Pago #%s | Cuota #%s | Bs. %s | Vencio: %s | Cliente: %s\n",
                          c[0], c[1], c[2], c[3], c[4]));
                total += Double.parseDouble(c[2]);
            }
            sb.append(String.format("\nTotal pendiente vencido: Bs. %.2f | Cuotas: %d", total, list.size()));
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }
}
