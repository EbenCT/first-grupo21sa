package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DInventario;
import java.util.Arrays;
import java.util.List;

public class BInventario {

    private final DInventario dInventario;

    public BInventario() {
        ConfigDB cfg = new ConfigDB();
        this.dInventario = new DInventario(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String ingreso(int productoId, int usuarioId, int cantidad, double costo,
                          String tecnica, String observacion) throws Exception {
        validarTecnica(tecnica);
        if (cantidad <= 0) throw new Exception("La cantidad debe ser mayor a 0.");
        if (costo < 0)     throw new Exception("El costo no puede ser negativo.");
        String[] r = dInventario.registrar(productoId, usuarioId, "INGRESO",
                                            cantidad, costo, tecnica, observacion);
        if (r == null) throw new Exception("Error al registrar ingreso.");
        int stock = dInventario.getStockActual(productoId);
        return String.format("=== INGRESO REGISTRADO ===\nMov. ID: %s | Producto: %d\n" +
                "Cantidad: +%d | Costo: Bs. %.2f | Tecnica: %s\nStock actual: %d",
                r[0], productoId, cantidad, costo, tecnica.toUpperCase(), stock);
    }

    public String salida(int productoId, int usuarioId, int cantidad, double costo,
                         String tecnica, String observacion) throws Exception {
        validarTecnica(tecnica);
        if (cantidad <= 0) throw new Exception("La cantidad debe ser mayor a 0.");
        int stock = dInventario.getStockActual(productoId);
        if (stock < cantidad) throw new Exception("Stock insuficiente. Stock actual: " + stock);
        String[] r = dInventario.registrar(productoId, usuarioId, "SALIDA",
                                            cantidad, costo, tecnica, observacion);
        if (r == null) throw new Exception("Error al registrar salida.");
        int stockFinal = dInventario.getStockActual(productoId);
        return String.format("=== SALIDA REGISTRADA ===\nMov. ID: %s | Producto: %d\n" +
                "Cantidad: -%d | Tecnica: %s | Stock restante: %d",
                r[0], productoId, cantidad, tecnica.toUpperCase(), stockFinal);
    }

    public String stockActual(int productoId) {
        int stock = dInventario.getStockActual(productoId);
        if (stock < 0) return "Producto ID " + productoId + " no encontrado.";
        return String.format("=== STOCK PRODUCTO #%d ===\nUnidades disponibles: %d", productoId, stock);
    }

    public String costoPromedio(int productoId) {
        double cp = dInventario.costoPromedio(productoId);
        return String.format("=== COSTO PROMEDIO PONDERADO ===\nProducto ID: %d\nCosto promedio: Bs. %.2f",
                productoId, cp);
    }

    public String valorPEPS(int productoId) {
        double v = dInventario.valorPEPS(productoId);
        return String.format("=== VALUACION PEPS (Primero en Entrar, Primero en Salir) ===\n" +
                "Producto ID: %d | Costo unitario vigente PEPS: Bs. %.2f", productoId, v);
    }

    public String valorUEPS(int productoId) {
        double v = dInventario.valorUEPS(productoId);
        return String.format("=== VALUACION UEPS (Ultimo en Entrar, Primero en Salir) ===\n" +
                "Producto ID: %d | Costo unitario vigente UEPS: Bs. %.2f", productoId, v);
    }

    public List<String[]> findByProducto(int productoId) { return dInventario.findByProducto(productoId); }
    public List<String[]> findAll()                      { return dInventario.findAll(); }

    private void validarTecnica(String tecnica) throws Exception {
        if (!Arrays.asList("PEPS","UEPS","PROMEDIO").contains(tecnica.trim().toUpperCase()))
            throw new Exception("Tecnica invalida. Use: PEPS, UEPS o PROMEDIO.");
    }
}
