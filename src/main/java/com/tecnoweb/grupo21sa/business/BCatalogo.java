package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DCatalogo;
import java.util.Arrays;
import java.util.List;

public class BCatalogo {

    private final DCatalogo dCatalogo;

    public BCatalogo() {
        ConfigDB cfg = new ConfigDB();
        this.dCatalogo = new DCatalogo(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(String nombre, String tipo, String descripcion) throws Exception {
        tipo = tipo.trim().toUpperCase();
        if (!Arrays.asList("DESTACADO","NUEVO","PROMOCION","TEMPORADA").contains(tipo))
            throw new Exception("Tipo invalido. Use: DESTACADO, NUEVO, PROMOCION o TEMPORADA.");
        String[] r = dCatalogo.save(nombre, tipo, descripcion);
        if (r == null) throw new Exception("No se pudo registrar el catalogo.");
        return String.format("=== CATALOGO REGISTRADO ===\nID: %s | Nombre: %s | Tipo: %s\nDesc: %s",
                r[0], r[1], r[2], r[3]);
    }

    public String addProducto(int catalogoId, int productoId) throws Exception {
        if (!dCatalogo.addProducto(catalogoId, productoId))
            throw new Exception("Error al agregar producto al catalogo.");
        return String.format("Producto ID %d agregado al catalogo ID %d.", productoId, catalogoId);
    }

    public String removeProducto(int catalogoId, int productoId) throws Exception {
        if (!dCatalogo.removeProducto(catalogoId, productoId))
            throw new Exception("No se encontro esa relacion catalogo-producto.");
        return String.format("Producto ID %d removido del catalogo ID %d.", productoId, catalogoId);
    }

    public List<String[]> findAll()                         { return dCatalogo.findAll(); }
    public String[]       findById(int id)                   { return dCatalogo.findById(id); }
    public List<String[]> findProductosByCatalogo(int catId) { return dCatalogo.findProductosByCatalogo(catId); }
}
