package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BReporte;

public class HandleReporte {

    public static String execute(String action, String params) {
        switch (action) {
            case "dashboard":           return dashboard();
            case "ventasMes":           return ventasMes(params);
            case "productosMasVendidos":return productosMasVendidos();
            case "stockBajo":           return stockBajo(params);
            case "pedidosPendientes":   return pedidosPendientes();
            case "cuotasVencidas":      return cuotasVencidas();
            case "clientesFrecuentes":  return clientesFrecuentes();
            case "gananciasAnio":       return gananciasAnio(params);
            default:                    return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String dashboard() {
        try { return new BReporte().dashboard(); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String ventasMes(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: reporte ventasMes (anio, mes)";
        try {
            return new BReporte().ventasMes(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()));
        } catch (NumberFormatException e) { return "ERROR: anio y mes deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String productosMasVendidos() {
        try { return new BReporte().productosMasVendidos(); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String stockBajo(String params) {
        try {
            int limite = params.trim().isEmpty() ? 5 : Integer.parseInt(params.trim());
            return new BReporte().stockBajo(limite);
        } catch (NumberFormatException e) { return "ERROR: El limite debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String pedidosPendientes() {
        try { return new BReporte().pedidosPendientes(); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String cuotasVencidas() {
        try { return new BReporte().cuotasVencidas(); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String clientesFrecuentes() {
        try { return new BReporte().clientesFrecuentes(); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String gananciasAnio(String params) {
        try {
            return new BReporte().gananciasAnio(Integer.parseInt(params.trim()));
        } catch (NumberFormatException e) { return "ERROR: El anio debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
