package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BPromocion;
import java.util.List;

public class HandlePromocion {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":        return save(params);
            case "addProducto": return addProducto(params);
            case "findAll":     return findAll();
            case "delete":      return delete(params);
            default:            return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String save(String params) {
        // nombre, descripcion, descuento, fechaInicio(yyyy-MM-dd), fechaFin(yyyy-MM-dd)
        String[] p = params.split(",\\s*", 5);
        if (p.length != 5) return "ERROR: Uso: promocion save (nombre, descripcion, descuento, fechaInicio, fechaFin)\n" +
                "Fechas en formato: yyyy-MM-dd | Ejemplo: 2026-06-01";
        try {
            double descuento = Double.parseDouble(p[2].trim());
            return new BPromocion().save(p[0].trim(), p[1].trim(), descuento, p[3].trim(), p[4].trim());
        } catch (NumberFormatException e) { return "ERROR: El descuento debe ser numerico (ej: 15.5)."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String addProducto(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: promocion addProducto (promocionId, productoId)";
        try { return new BPromocion().addProducto(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim())); }
        catch (NumberFormatException e) { return "ERROR: Los IDs deben ser enteros."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BPromocion().findAll();
            if (list == null || list.isEmpty()) return "No hay promociones activas vigentes.";
            StringBuilder sb = new StringBuilder("=== PROMOCIONES VIGENTES ===\n");
            for (String[] p : list)
                sb.append(String.format("ID: %s | %s | Descuento: %s%% | %s al %s | Productos: %s\n",
                          p[0], p[1], p[2], p[3], p[4], p[5]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String delete(String params) {
        try { return new BPromocion().delete(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
