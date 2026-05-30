package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DPromocion;
import java.util.List;

public class BPromocion {

    private final DPromocion dPromocion;

    public BPromocion() {
        ConfigDB cfg = new ConfigDB();
        this.dPromocion = new DPromocion(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(String nombre, String desc, double descuento,
                       String fechaInicio, String fechaFin) throws Exception {
        if (descuento <= 0 || descuento > 100)
            throw new Exception("Descuento invalido. Debe estar entre 1 y 100.");
        if (fechaInicio.compareTo(fechaFin) >= 0)
            throw new Exception("La fecha de inicio debe ser anterior a la fecha de fin.");
        String[] r = dPromocion.save(nombre, desc, descuento, fechaInicio, fechaFin);
        if (r == null) throw new Exception("No se pudo registrar la promocion.");
        return String.format("=== PROMOCION REGISTRADA ===\nID: %s | Nombre: %s\n" +
                "Descuento: %s%% | Vigencia: %s al %s", r[0], r[1], r[2], r[3], r[4]);
    }

    public String addProducto(int promocionId, int productoId) throws Exception {
        if (!dPromocion.addProducto(promocionId, productoId))
            throw new Exception("Error al agregar producto a la promocion.");
        return String.format("Producto ID %d agregado a la promocion ID %d.", productoId, promocionId);
    }

    public String delete(int id) throws Exception {
        if (!dPromocion.delete(id)) throw new Exception("No se encontro promocion con ID: " + id);
        return "Promocion ID: " + id + " desactivada.";
    }

    public List<String[]> findAll() { return dPromocion.findAll(); }
}
