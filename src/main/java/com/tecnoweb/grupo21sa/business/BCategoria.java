package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DCategoria;
import java.util.Arrays;
import java.util.List;

public class BCategoria {

    private final DCategoria dCategoria;

    public BCategoria() {
        ConfigDB cfg = new ConfigDB();
        this.dCategoria = new DCategoria(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(String nombre, String descripcion) throws Exception {
        nombre = nombre.trim().toUpperCase();
        if (!Arrays.asList("HOMBRE","MUJER","NINOS").contains(nombre))
            throw new Exception("Nombre invalido. Use: HOMBRE, MUJER o NINOS.");
        String[] r = dCategoria.save(nombre, descripcion);
        if (r == null) throw new Exception("No se pudo registrar la categoria.");
        return String.format("=== CATEGORIA REGISTRADA ===\nID: %s | Nombre: %s\nDesc: %s",
                r[0], r[1], r[2]);
    }

    public List<String[]> findAll() { return dCategoria.findAll(); }

    public String[] findById(int id) { return dCategoria.findById(id); }
}
