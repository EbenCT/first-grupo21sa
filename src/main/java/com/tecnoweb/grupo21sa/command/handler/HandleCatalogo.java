package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BCatalogo;
import com.tecnoweb.grupo21sa.business.BPromocion;
import java.util.List;

public class HandleCatalogo {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":          return save(params);
            case "addProducto":   return addProducto(params);
            case "removeProducto":return removeProducto(params);
            case "findAll":       return findAll();
            case "findById":      return findById(params);
            default:              return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String save(String params) {
        String[] p = params.split(",\\s*", 3);
        if (p.length != 3) return "ERROR: Uso: catalogo save (nombre, tipo, descripcion)\nTipos: DESTACADO, NUEVO, PROMOCION, TEMPORADA";
        try { return new BCatalogo().save(p[0].trim(), p[1].trim(), p[2].trim()); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String addProducto(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: catalogo addProducto (catalogoId, productoId)";
        try { return new BCatalogo().addProducto(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim())); }
        catch (NumberFormatException e) { return "ERROR: Los IDs deben ser enteros."; }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String removeProducto(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: catalogo removeProducto (catalogoId, productoId)";
        try { return new BCatalogo().removeProducto(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim())); }
        catch (NumberFormatException e) { return "ERROR: Los IDs deben ser enteros."; }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BCatalogo().findAll();
            if (list == null || list.isEmpty()) return "No hay catalogos registrados.";
            StringBuilder sb = new StringBuilder("=== CATALOGOS ===\n");
            for (String[] c : list)
                sb.append(String.format("ID: %s | %s [%s] | Productos: %s | %s\n",
                          c[0], c[1], c[2], c[4], c[3]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findById(String params) {
        try {
            int id = Integer.parseInt(params.trim());
            BCatalogo b = new BCatalogo();
            String[] c = b.findById(id);
            if (c == null) return "No se encontro catalogo con ID: " + id;
            List<String[]> prods = b.findProductosByCatalogo(id);
            StringBuilder sb = new StringBuilder(String.format(
                    "=== CATALOGO #%s: %s [%s] ===\n%s\nProductos (%d):\n",
                    c[0], c[1], c[2], c[3], prods.size()));
            for (String[] p : prods)
                sb.append(String.format("  - ID:%s | %s | Talla: %s | Bs. %s | Stock: %s\n",
                          p[0], p[1], p[3], p[2], p[4]));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }
}
