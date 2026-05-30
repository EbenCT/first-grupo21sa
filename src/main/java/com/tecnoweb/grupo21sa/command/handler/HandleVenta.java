package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BVenta;
import java.util.List;

public class HandleVenta {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":           return save(params);
            case "findAll":        return findAll();
            case "findById":       return findById(params);
            case "findByFecha":    return findByFecha(params);
            case "findByProducto": return findByProducto(params);
            case "totalMes":       return totalMes(params);
            default:               return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String save(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: venta save (pedidoId, vendedorId)";
        try {
            return new BVenta().save(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()));
        } catch (NumberFormatException e) { return "ERROR: Los IDs deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BVenta().findAll();
            if (list == null || list.isEmpty()) return "No hay ventas registradas.";
            StringBuilder sb = new StringBuilder("=== VENTAS ===\n");
            for (String[] v : list)
                sb.append(String.format("Venta #%s | Pedido: #%s | Vendedor: %s | Bs. %s | %s\n",
                          v[0], v[1], v[2], v[3], v[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findById(String params) {
        try {
            String[] v = new BVenta().findById(Integer.parseInt(params.trim()));
            if (v == null) return "No se encontro venta con ID: " + params.trim();
            return String.format("=== VENTA #%s ===\nPedido: #%s | Vendedor: %s\nTotal: Bs. %s | Fecha: %s",
                    v[0], v[1], v[2], v[3], v[4]);
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByFecha(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: venta findByFecha (fechaInicio, fechaFin)\nFormato: yyyy-MM-dd";
        try {
            List<String[]> list = new BVenta().findByFecha(p[0].trim(), p[1].trim());
            if (list == null || list.isEmpty()) return "No hay ventas en ese rango de fechas.";
            StringBuilder sb = new StringBuilder("=== VENTAS " + p[0].trim() + " al " + p[1].trim() + " ===\n");
            double total = 0;
            for (String[] v : list) {
                sb.append(String.format("Venta #%s | Bs. %s | %s\n", v[0], v[1], v[2]));
                total += Double.parseDouble(v[1]);
            }
            sb.append(String.format("Total periodo: Bs. %.2f | Ventas: %d", total, list.size()));
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String totalMes(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: venta totalMes (anio, mes)";
        try {
            int anio = Integer.parseInt(p[0].trim());
            int mes  = Integer.parseInt(p[1].trim());
            double total = new BVenta().totalMes(anio, mes);
            String[] meses = {"","Enero","Febrero","Marzo","Abril","Mayo","Junio",
                              "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
            return String.format("=== TOTAL VENTAS %s %d ===\nTotal: Bs. %.2f",
                    mes >= 1 && mes <= 12 ? meses[mes] : "Mes " + mes, anio, total);
        } catch (NumberFormatException e) { return "ERROR: anio y mes deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByProducto(String params) {
        try {
            int productoId = Integer.parseInt(params.trim());
            List<String[]> list = new BVenta().findByProducto(productoId);
            if (list == null || list.isEmpty()) return "No hay ventas del producto ID: " + productoId;
            StringBuilder sb = new StringBuilder("=== VENTAS DEL PRODUCTO #" + productoId + " ===\n");
            double total = 0;
            int totalUnidades = 0;
            for (String[] v : list) {
                sb.append(String.format("Venta #%s | %s | Cant: %s | Precio: Bs. %s | Subtotal: Bs. %s\n",
                          v[0], v[1], v[2], v[3], v[4]));
                total += Double.parseDouble(v[4]);
                totalUnidades += Integer.parseInt(v[2]);
            }
            sb.append(String.format("Total: %d unidades vendidas | Ingreso: Bs. %.2f", totalUnidades, total));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
