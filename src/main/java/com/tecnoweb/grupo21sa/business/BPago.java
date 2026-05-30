package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DPago;
import java.util.List;

public class BPago {

    private final DPago dPago;

    public BPago() {
        ConfigDB cfg = new ConfigDB();
        this.dPago = new DPago(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String contado(int ventaId, double montoTotal, String fechaPago) throws Exception {
        if (montoTotal <= 0) throw new Exception("El monto debe ser mayor a 0.");
        String[] r = dPago.saveContado(ventaId, montoTotal, fechaPago);
        if (r == null) throw new Exception("No se pudo registrar el pago. Venta puede ya tener pago.");
        return String.format("=== PAGO AL CONTADO REGISTRADO ===\nPago ID: %s\nVenta: #%d | Monto: Bs. %s\nFecha: %s | Estado: PAGADO",
                r[0], ventaId, r[2], r[3]);
    }

    public String credito(int ventaId, double montoTotal, int numCuotas, String fechaInicio) throws Exception {
        if (montoTotal <= 0) throw new Exception("El monto debe ser mayor a 0.");
        if (numCuotas < 2 || numCuotas > 24) throw new Exception("Numero de cuotas debe estar entre 2 y 24.");
        String[] r = dPago.saveCredito(ventaId, montoTotal, numCuotas, fechaInicio);
        if (r == null) throw new Exception("No se pudo registrar el credito. Venta puede ya tener pago.");
        double montoCuota = montoTotal / numCuotas;
        return String.format("=== CREDITO REGISTRADO ===\nPago ID: %s | Venta: #%d\n" +
                "Monto Total: Bs. %.2f | Cuotas: %s x Bs. %.2f\nPrimera cuota: %s",
                r[0], ventaId, montoTotal, r[3], montoCuota, fechaInicio);
    }

    public String pagarCuota(int pagoId, int numCuota, String fechaPago) throws Exception {
        if (!dPago.pagarCuota(pagoId, numCuota, fechaPago))
            throw new Exception("Cuota no encontrada o ya pagada.");
        return String.format("=== CUOTA PAGADA ===\nPago ID: %d | Cuota #%d | Fecha: %s",
                pagoId, numCuota, fechaPago);
    }

    public List<String[]> findByVenta(int ventaId)    { return dPago.findByVenta(ventaId); }
    public List<String[]> findAll()                   { return dPago.findAll(); }
    public List<String[]> findCuotasByPago(int pagoId){ return dPago.findCuotasByPago(pagoId); }
    public List<String[]> cuotasVencidas()            { return dPago.cuotasVencidas(); }
}
