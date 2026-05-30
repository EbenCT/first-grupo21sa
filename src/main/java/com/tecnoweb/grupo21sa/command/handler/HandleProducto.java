package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BProducto;
import java.util.List;

public class HandleProducto {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":           return save(params);
            case "update":         return update(params);
            case "delete":         return delete(params);
            case "findAll":        return findAll();
            case "findById":       return findById(params);
            case "findByCategoria":return findByCategoria(params);
            case "findByTalla":    return findByTalla(params);
            case "updateStock":    return updateStock(params);
            default:               return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String save(String params) {
        // catId, nombre, descripcion, precio, talla, imagenUrl, qrCode
        String[] p = params.split(",\\s*", 7);
        if (p.length != 7) return "ERROR: Uso: producto save (catId, nombre, descripcion, precio, talla, imagenUrl, qrCode)";
        try {
            int catId = Integer.parseInt(p[0].trim());
            double precio = Double.parseDouble(p[3].trim());
            return new BProducto().save(catId, p[1].trim(), p[2].trim(), precio, p[4].trim(), p[5].trim(), p[6].trim());
        } catch (NumberFormatException e) { return "ERROR: catId debe ser entero y precio decimal."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String update(String params) {
        // id, catId, nombre, descripcion, precio, talla, imagenUrl, qrCode
        String[] p = params.split(",\\s*", 8);
        if (p.length != 8) return "ERROR: Uso: producto update (id, catId, nombre, descripcion, precio, talla, imagenUrl, qrCode)";
        try {
            int id = Integer.parseInt(p[0].trim());
            int catId = Integer.parseInt(p[1].trim());
            double precio = Double.parseDouble(p[4].trim());
            return new BProducto().update(id, catId, p[2].trim(), p[3].trim(), precio, p[5].trim(), p[6].trim(), p[7].trim());
        } catch (NumberFormatException e) { return "ERROR: id/catId deben ser enteros y precio decimal."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String delete(String params) {
        try {
            return new BProducto().delete(Integer.parseInt(params.trim()));
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BProducto().findAll();
            if (list == null || list.isEmpty()) return "No hay productos registrados.";
            StringBuilder sb = new StringBuilder("=== PRODUCTOS ===\n");
            for (String[] p : list)
                sb.append(String.format("ID: %s | %s [%s] | Talla: %s | Bs. %s | Stock: %s\n",
                          p[0], p[1], p[8], p[4], p[3], p[7]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findById(String params) {
        try {
            String[] p = new BProducto().findById(Integer.parseInt(params.trim()));
            if (p == null) return "No se encontro producto con ID: " + params.trim();
            return String.format("=== PRODUCTO #%s ===\nNombre: %s [%s]\nDesc: %s\n" +
                    "Precio: Bs. %s | Talla: %s | Stock: %s\nQR: %s | Imagen: %s",
                    p[0], p[1], p[8], p[2], p[3], p[4], p[7], p[6], p[5]);
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByCategoria(String params) {
        try {
            int catId = Integer.parseInt(params.trim());
            List<String[]> list = new BProducto().findByCategoria(catId);
            if (list == null || list.isEmpty()) return "No hay productos en la categoria ID: " + catId;
            StringBuilder sb = new StringBuilder("=== PRODUCTOS CATEGORIA: " + list.get(0)[5] + " ===\n");
            for (String[] p : list)
                sb.append(String.format("ID: %s | %s | Talla: %s | Bs. %s | Stock: %s\n",
                          p[0], p[1], p[3], p[2], p[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El categoriaId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByTalla(String params) {
        try {
            String talla = params.trim().toUpperCase();
            List<String[]> list = new BProducto().findByTalla(talla);
            if (list == null || list.isEmpty()) return "No hay productos con talla: " + talla;
            StringBuilder sb = new StringBuilder("=== PRODUCTOS TALLA: " + talla + " ===\n");
            for (String[] p : list)
                sb.append(String.format("ID: %s | %s [%s] | Bs. %s | Stock: %s\n",
                          p[0], p[1], p[5], p[2], p[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String updateStock(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: producto updateStock (id, cantidad)\nUse cantidad negativa para reducir.";
        try {
            int id = Integer.parseInt(p[0].trim());
            int cantidad = Integer.parseInt(p[1].trim());
            return new BProducto().updateStock(id, cantidad);
        } catch (NumberFormatException e) { return "ERROR: id y cantidad deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
