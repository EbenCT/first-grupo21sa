package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DVenta;
import java.util.List;

public class BVenta {

    private final DVenta dVenta;

    public BVenta() {
        ConfigDB cfg = new ConfigDB();
        this.dVenta = new DVenta(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(int pedidoId, int vendedorId) throws Exception {
        String[] r = dVenta.save(pedidoId, vendedorId);
        if (r == null) throw new Exception("No se pudo registrar la venta. Verifique pedidoId/vendedorId.");
        return String.format("=== VENTA REGISTRADA ===\nVenta ID: %s | Total: Bs. %s | Fecha: %s\n" +
                "Pedido #%d -> Estado: CONFIRMADO\n" +
                "Use: pago contado (%s, %.2f, yyyy-MM-dd) o pago credito (%s, %.2f, cuotas, fechaInicio)",
                r[0], r[1], r[2], pedidoId, r[0], Double.parseDouble(r[1]), r[0], Double.parseDouble(r[1]));
    }

    public List<String[]> findAll()                             { return dVenta.findAll(); }
    public String[]       findById(int id)                      { return dVenta.findById(id); }
    public List<String[]> findByFecha(String ini, String fin)   { return dVenta.findByFecha(ini, fin); }
    public List<String[]> findByProducto(int productoId)        { return dVenta.findByProducto(productoId); }
    public double         totalMes(int anio, int mes)           { return dVenta.totalMes(anio, mes); }
}
