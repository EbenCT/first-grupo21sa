package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BUsuario;
import java.util.List;

public class HandleUsuario {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":      return save(params);
            case "update":    return update(params);
            case "delete":    return delete(params);
            case "findAll":   return findAll();
            case "findById":  return findById(params);
            case "findByRol": return findByRol(params);
            default:          return "ERROR: Accion no implementada: " + action;
        }
    }

    private static String save(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 7) return "ERROR: Se esperan 7 parametros.\n" +
                "Uso: usuario save (ci, nombre, apellido, email, telefono, password, rol)";
        try {
            return new BUsuario().save(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(),
                                       p[4].trim(), p[5].trim(), p[6].trim());
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String update(String params) {
        String[] p = params.split(",\\s*");
        if (p.length != 8) return "ERROR: Se esperan 8 parametros.\n" +
                "Uso: usuario update (id, ci, nombre, apellido, email, telefono, password, rol)";
        try {
            int id = Integer.parseInt(p[0].trim());
            return new BUsuario().update(id, p[1].trim(), p[2].trim(), p[3].trim(),
                                          p[4].trim(), p[5].trim(), p[6].trim(), p[7].trim());
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser un numero entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String delete(String params) {
        try {
            int id = Integer.parseInt(params.trim());
            return new BUsuario().delete(id);
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser un numero entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BUsuario().findAll();
            if (list == null || list.isEmpty()) return "No hay usuarios registrados.";
            StringBuilder sb = new StringBuilder("=== USUARIOS REGISTRADOS ===\n");
            for (String[] u : list)
                sb.append(String.format("ID: %s | CI: %s | Nombre: %s %s | Email: %s | Rol: %s\n",
                          u[0], u[1], u[2], u[3], u[4], u[6]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findById(String params) {
        try {
            int id = Integer.parseInt(params.trim());
            String[] u = new BUsuario().findById(id);
            if (u == null) return "No se encontro usuario con ID: " + id;
            return String.format("=== USUARIO #%s ===\nCI: %s | Nombre: %s %s\n" +
                    "Email: %s | Telefono: %s\nRol: %s | Activo: %s",
                    u[0], u[1], u[2], u[3], u[4], u[5], u[6], u[7].equals("true") ? "Si" : "No");
        } catch (NumberFormatException e) { return "ERROR: El ID debe ser un numero entero."; }
          catch (Exception e)             { return "ERROR: " + e.getMessage(); }
    }

    private static String findByRol(String params) {
        try {
            String rol = params.trim().toUpperCase();
            List<String[]> list = new BUsuario().findByRol(rol);
            if (list == null || list.isEmpty()) return "No hay usuarios con el rol: " + rol;
            StringBuilder sb = new StringBuilder("=== USUARIOS ROL: " + rol + " ===\n");
            for (String[] u : list)
                sb.append(String.format("ID: %s | %s %s | %s\n", u[0], u[2], u[3], u[4]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }
}
