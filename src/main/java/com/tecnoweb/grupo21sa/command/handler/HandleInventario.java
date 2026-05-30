package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BInventario;
import java.util.List;

public class HandleInventario {

    public static String execute(String action, String params) {
        switch (action) {
            case "ingreso":        return ingreso(params);
            case "salida":         return salida(params);
            case "stockActual":    return stockActual(params);
            case "findByProducto": return findByProducto(params);
            case "findAll":        return findAll();
            case "costoPromedio":  return costoPromedio(params);
            case "valorPEPS":      return valorPEPS(params);
            case "valorUEPS":      return valorUEPS(params);
            default:               return "ERROR: Accion no reconocida: " + action;
        }
    }

    // productoId, cantidad, costo, tecnica, usuarioId, observacion
    private static String ingreso(String params) {
        String[] p = params.split(",\\s*", 6);
        if (p.length < 5) return "ERROR: Uso: inventario ingreso (productoId, cantidad, costo, tecnica, usuarioId, observacion)";
        try {
            String obs = p.length == 6 ? p[5].trim() : "Ingreso manual";
            return new BInventario().ingreso(
                Integer.parseInt(p[0].trim()), Integer.parseInt(p[4].trim()),
                Integer.parseInt(p[1].trim()), Double.parseDouble(p[2].trim()),
                p[3].trim(), obs);
        } catch (NumberFormatException e) { return "ERROR: productoId, cantidad y usuarioId deben ser enteros; costo decimal."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String salida(String params) {
        String[] p = params.split(",\\s*", 6);
        if (p.length < 5) return "ERROR: Uso: inventario salida (productoId, cantidad, costo, tecnica, usuarioId, observacion)";
        try {
            String obs = p.length == 6 ? p[5].trim() : "Salida manual";
            return new BInventario().salida(
                Integer.parseInt(p[0].trim()), Integer.parseInt(p[4].trim()),
                Integer.parseInt(p[1].trim()), Double.parseDouble(p[2].trim()),
                p[3].trim(), obs);
        } catch (NumberFormatException e) { return "ERROR: productoId, cantidad y usuarioId deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String stockActual(String params) {
        try { return new BInventario().stockActual(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByProducto(String params) {
        try {
            int id = Integer.parseInt(params.trim());
            List<String[]> list = new BInventario().findByProducto(id);
            if (list == null || list.isEmpty()) return "No hay movimientos para el producto ID: " + id;
            StringBuilder sb = new StringBuilder("=== MOVIMIENTOS PRODUCTO #" + id + " ===\n");
            for (String[] m : list)
                sb.append(String.format("[%s] %s | Cant: %s | Costo: Bs.%s | %s\n",
                          m[0], m[1], m[2], m[3], m[5]));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BInventario().findAll();
            if (list == null || list.isEmpty()) return "No hay movimientos de inventario.";
            StringBuilder sb = new StringBuilder("=== ULTIMOS 100 MOVIMIENTOS ===\n");
            for (String[] m : list)
                sb.append(String.format("ID:%s | %s | %s | Cant:%s | Bs.%s | %s | %s\n",
                          m[0], m[1], m[2], m[3], m[4], m[5], m[6]));
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String costoPromedio(String params) {
        try { return new BInventario().costoPromedio(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String valorPEPS(String params) {
        try { return new BInventario().valorPEPS(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String valorUEPS(String params) {
        try { return new BInventario().valorUEPS(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El productoId debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
