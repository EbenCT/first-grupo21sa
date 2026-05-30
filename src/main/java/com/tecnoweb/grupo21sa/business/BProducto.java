package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DProducto;
import java.util.List;

public class BProducto {

    private final DProducto dProducto;

    public BProducto() {
        ConfigDB cfg = new ConfigDB();
        this.dProducto = new DProducto(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(int catId, String nombre, String desc, double precio,
                       String talla, String imgUrl, String qr) throws Exception {
        if (nombre == null || nombre.isBlank()) throw new Exception("El nombre del producto no puede estar vacio.");
        if (precio <= 0) throw new Exception("El precio debe ser mayor a 0.");
        String[] r = dProducto.save(catId, nombre, desc, precio, talla, imgUrl, qr);
        if (r == null) throw new Exception("No se pudo registrar el producto. Verifique el ID de categoria.");
        return String.format("=== PRODUCTO REGISTRADO ===\n" +
                "ID: %s | Nombre: %s\nPrecio: Bs. %s | Talla: %s | Stock: %s\nQR: %s",
                r[0], r[1], r[2], r[3], r[5], r[4]);
    }

    public String update(int id, int catId, String nombre, String desc, double precio,
                         String talla, String imgUrl, String qr) throws Exception {
        if (precio <= 0) throw new Exception("El precio debe ser mayor a 0.");
        boolean ok = dProducto.update(id, catId, nombre, desc, precio, talla, imgUrl, qr);
        if (!ok) throw new Exception("No se encontro producto con ID: " + id);
        return "=== PRODUCTO ACTUALIZADO ===\nProducto ID: " + id + " actualizado correctamente.";
    }

    public String delete(int id) throws Exception {
        if (!dProducto.delete(id)) throw new Exception("No se encontro producto con ID: " + id);
        return "=== PRODUCTO DESACTIVADO ===\nProducto ID: " + id + " desactivado.";
    }

    public List<String[]> findAll()                       { return dProducto.findAll(); }
    public String[]       findById(int id)                { return dProducto.findById(id); }
    public List<String[]> findByCategoria(int categoriaId){ return dProducto.findByCategoria(categoriaId); }
    public List<String[]> findByTalla(String talla)       { return dProducto.findByTalla(talla); }

    public String updateStock(int id, int cantidad) throws Exception {
        if (!dProducto.updateStock(id, cantidad))
            throw new Exception("No se encontro producto con ID: " + id);
        int nuevoStock = dProducto.getStockActual(id);
        return String.format("=== STOCK ACTUALIZADO ===\nProducto ID: %d\n" +
                "Ajuste: %+d | Stock actual: %d", id, cantidad, nuevoStock);
    }
}
