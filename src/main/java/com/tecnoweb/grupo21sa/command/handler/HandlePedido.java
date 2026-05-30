package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BPedido;
import java.util.List;

public class HandlePedido {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":          return save(params);
            case "addProducto":   return addProducto(params);
            case "removeProducto":return removeProducto(params);
            case "updateEstado":  return updateEstado(params);
            case "findAll":       return findAll();
            case "findById":      return findById(params);
            case "findByUsuario": return findByUsuario(params);
            case "findByEstado":  return findByEstado(params);
            case "delete":        return delete(params);
            default:              return "ERROR: Accion no reconocida: " + action;
        }
    }

    private static String save(String params) {
        String[] p = params.split(",\\s*", 4);
        if (p.length != 4) return "ERROR: Uso: pedido save (usuarioId, direccion, telefono, referencia)";
        try {
            return new BPedido().save(Integer.parseInt(p[0].trim()), p[1].trim(), p[2].trim(), p[3].trim());
        } catch (NumberFormatException e) { return "ERROR: usuarioId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String addProducto(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 3) return "ERROR: Uso: pedido addProducto (pedidoId, productoId, cantidad)";
        try {
            return new BPedido().addProducto(Integer.parseInt(p[0].trim()),
                    Integer.parseInt(p[1].trim()), Integer.parseInt(p[2].trim()));
        } catch (NumberFormatException e) { return "ERROR: Los IDs y cantidad deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String removeProducto(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: pedido removeProducto (pedidoId, productoId)";
        try {
            return new BPedido().removeProducto(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()));
        } catch (NumberFormatException e) { return "ERROR: Los IDs deben ser enteros."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String updateEstado(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 2) return "ERROR: Uso: pedido updateEstado (id, estado)\nEstados: PENDIENTE, CONFIRMADO, ENVIADO, ENTREGADO";
        try {
            return new BPedido().updateEstado(Integer.parseInt(p[0].trim()), p[1].trim());
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BPedido().findAll();
            if (list == null || list.isEmpty()) return "No hay pedidos registrados.";
            StringBuilder sb = new StringBuilder("=== PEDIDOS ===\n");
            for (String[] p : list)
                sb.append(String.format("ID: %s | %s | %s | Estado: %s | Total: Bs. %s\n",
                          p[0], p[1], p[2], p[3], p[6]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findById(String params) {
        try {
            int id = Integer.parseInt(params.trim());
            BPedido b = new BPedido();
            String[] p = b.findById(id);
            if (p == null) return "No se encontro pedido con ID: " + id;
            List<String[]> detalle = b.getDetalle(id);
            StringBuilder sb = new StringBuilder(String.format(
                    "=== PEDIDO #%s ===\nCliente: %s | Estado: %s\nFecha: %s\n" +
                    "Direccion: %s | Tel: %s\nReferencia: %s\n" +
                    "--------------------------------\n", p[0], p[1], p[3], p[2], p[4], p[5], p[6]));
            double total = 0;
            int i = 1;
            for (String[] d : detalle) {
                sb.append(String.format("%d. %s x%s = Bs. %s\n", i++, d[0], d[1], d[3]));
                total += Double.parseDouble(d[3]);
            }
            sb.append("--------------------------------\n");
            sb.append(String.format("TOTAL: Bs. %.2f", total));
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByUsuario(String params) {
        try {
            int usuarioId = Integer.parseInt(params.trim());
            List<String[]> list = new BPedido().findByUsuario(usuarioId);
            if (list == null || list.isEmpty()) return "No hay pedidos para el usuario ID: " + usuarioId;
            StringBuilder sb = new StringBuilder("=== MIS PEDIDOS ===\n");
            for (String[] p : list)
                sb.append(String.format("Pedido #%s | %s | %s | Total: Bs. %s\n",
                          p[0], p[1], p[2], p[4]));
            sb.append("Total pedidos: ").append(list.size());
            return sb.toString();
        } catch (NumberFormatException e) { return "ERROR: El usuarioId debe ser entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByEstado(String params) {
        try {
            String estado = params.trim().toUpperCase();
            List<String[]> list = new BPedido().findByEstado(estado);
            if (list == null || list.isEmpty()) return "No hay pedidos con estado: " + estado;
            StringBuilder sb = new StringBuilder("=== PEDIDOS " + estado + " ===\n");
            for (String[] p : list)
                sb.append(String.format("Pedido #%s | %s | %s | Tel: %s\n",
                          p[0], p[1], p[2], p[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String delete(String params) {
        try { return new BPedido().delete(Integer.parseInt(params.trim())); }
        catch (NumberFormatException e) { return "ERROR: El ID debe ser entero."; }
        catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }
}
