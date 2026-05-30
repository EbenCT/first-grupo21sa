package com.tecnoweb.grupo21sa.command.handler;

import com.tecnoweb.grupo21sa.business.BCategoria;
import java.util.List;

public class HandleCategoria {

    public static String execute(String action, String params) {
        switch (action) {
            case "save":    return save(params);
            case "findAll": return findAll();
            default:        return "ERROR: Accion no reconocida para categoria: " + action;
        }
    }

    private static String save(String params) {
        String[] p = params.split(",\\s*", 2);
        if (p.length != 2) return "ERROR: Uso: categoria save (nombre, descripcion)\n" +
                "Nombres validos: HOMBRE, MUJER, NINOS";
        try { return new BCategoria().save(p[0].trim(), p[1].trim()); }
        catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }

    private static String findAll() {
        try {
            List<String[]> list = new BCategoria().findAll();
            if (list == null || list.isEmpty()) return "No hay categorias registradas.";
            StringBuilder sb = new StringBuilder("=== CATEGORIAS ===\n");
            for (String[] c : list)
                sb.append(String.format("ID: %s | %s | %s\n", c[0], c[1], c[2]));
            sb.append("Total: ").append(list.size());
            return sb.toString();
        } catch (Exception e) { return "ERROR: " + e.getMessage(); }
    }
}
