package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DReporte;

import java.time.LocalDate;
import java.util.List;

public class BReporte {

    private final DReporte dReporte;

    public BReporte() {
        ConfigDB cfg = new ConfigDB();
        this.dReporte = new DReporte(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String dashboard() {
        LocalDate hoy = LocalDate.now();
        int anio = hoy.getYear();
        int mes  = hoy.getMonthValue();
        String[] meses = {"","Enero","Febrero","Marzo","Abril","Mayo","Junio",
                          "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};

        double totalMes       = dReporte.totalVentasMes(anio, mes);
        long   ventasMes      = dReporte.countVentasMes(anio, mes);
        long   pendientes     = dReporte.countPedidosPendientes();
        long   cuotasVenc     = dReporte.countCuotasVencidas();
        long   clientes       = dReporte.countUsuarios("CLIENTE");
        long   vendedores     = dReporte.countUsuarios("VENDEDOR");

        return String.format(
            "========================================\n" +
            "   DASHBOARD - SISTEMA FIRST - Grupo21sa\n" +
            "   %s %d\n" +
            "========================================\n" +
            "  Ventas del mes  : %d ventas\n" +
            "  Recaudado (mes) : Bs. %.2f\n" +
            "----------------------------------------\n" +
            "  Pedidos PENDIENTES : %d\n" +
            "  Cuotas VENCIDAS    : %d\n" +
            "----------------------------------------\n" +
            "  Clientes activos  : %d\n" +
            "  Vendedores activos: %d\n" +
            "========================================",
            meses[mes], anio, ventasMes, totalMes, pendientes, cuotasVenc, clientes, vendedores);
    }

    public String ventasMes(int anio, int mes) {
        double total = dReporte.totalVentasMes(anio, mes);
        long count   = dReporte.countVentasMes(anio, mes);
        String[] meses = {"","Enero","Febrero","Marzo","Abril","Mayo","Junio",
                          "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        return String.format("=== REPORTE VENTAS %s %d ===\nTotal ventas: %d\nTotal recaudado: Bs. %.2f\nTicket promedio: Bs. %.2f",
                mes >= 1 && mes <= 12 ? meses[mes] : "Mes " + mes, anio,
                count, total, count > 0 ? total / count : 0);
    }

    public String productosMasVendidos() {
        List<String[]> list = dReporte.productosMasVendidos();
        if (list == null || list.isEmpty()) return "No hay datos de ventas aun.";
        StringBuilder sb = new StringBuilder("=== TOP 10 PRODUCTOS MAS VENDIDOS ===\n");
        int i = 1;
        for (String[] p : list)
            sb.append(String.format("%d. %s [%s] | Unidades: %s | Ingreso: Bs. %s\n",
                      i++, p[0], p[1], p[2], p[3]));
        return sb.toString();
    }

    public String stockBajo(int limite) {
        List<String[]> list = dReporte.stockBajo(limite);
        if (list == null || list.isEmpty()) return "No hay productos con stock <= " + limite + ". Stock saludable!";
        StringBuilder sb = new StringBuilder("=== ALERTA: STOCK BAJO (limite: " + limite + " unidades) ===\n");
        for (String[] p : list)
            sb.append(String.format("[ALERTA] ID:%s | %s [%s] | Stock: %s unidades\n",
                      p[0], p[1], p[2], p[3]));
        sb.append("Total productos con stock bajo: ").append(list.size());
        return sb.toString();
    }

    public String pedidosPendientes() {
        List<String[]> list = dReporte.pedidosPendientes();
        if (list == null || list.isEmpty()) return "No hay pedidos pendientes.";
        StringBuilder sb = new StringBuilder("=== PEDIDOS PENDIENTES DE ATENCION ===\n");
        for (String[] p : list)
            sb.append(String.format("Pedido #%s | Cliente: %s | Fecha: %s | Tel: %s\n",
                      p[0], p[1], p[2], p[3]));
        sb.append("Total pendientes: ").append(list.size());
        return sb.toString();
    }

    public String cuotasVencidas() {
        List<String[]> list = dReporte.cuotasVencidas();
        if (list == null || list.isEmpty()) return "No hay cuotas vencidas.";
        StringBuilder sb = new StringBuilder("=== CUOTAS VENCIDAS ===\n");
        double total = 0;
        for (String[] c : list) {
            sb.append(String.format("Pago #%s | Cuota #%s | Bs. %s | Vencio: %s | %s\n",
                      c[0], c[1], c[2], c[3], c[4]));
            total += Double.parseDouble(c[2]);
        }
        sb.append(String.format("Total por cobrar: Bs. %.2f", total));
        return sb.toString();
    }

    public String clientesFrecuentes() {
        List<String[]> list = dReporte.clientesFrecuentes();
        if (list == null || list.isEmpty()) return "No hay datos de clientes frecuentes aun.";
        StringBuilder sb = new StringBuilder("=== TOP 10 CLIENTES FRECUENTES ===\n");
        int i = 1;
        for (String[] c : list)
            sb.append(String.format("%d. %s | %s | Pedidos: %s | Total gastado: Bs. %s\n",
                      i++, c[0], c[1], c[2], c[3]));
        return sb.toString();
    }

    public String gananciasAnio(int anio) {
        List<String[]> list = dReporte.gananciasAnio(anio);
        if (list == null || list.isEmpty()) return "No hay ventas registradas en el anio " + anio + ".";
        String[] meses = {"","Enero","Febrero","Marzo","Abril","Mayo","Junio",
                          "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
        StringBuilder sb = new StringBuilder("=== GANANCIAS ANUALES " + anio + " ===\n");
        double totalAnual = 0;
        long totalVentas = 0;
        for (String[] m : list) {
            int mes = Integer.parseInt(m[0]);
            String nombreMes = mes >= 1 && mes <= 12 ? meses[mes] : "Mes " + mes;
            sb.append(String.format("  %-12s | %s ventas | Bs. %s\n", nombreMes, m[1], m[2]));
            totalAnual += Double.parseDouble(m[2]);
            totalVentas += Long.parseLong(m[1]);
        }
        sb.append(String.format("-------------------------------\n  TOTAL %d: %d ventas | Bs. %.2f",
                anio, totalVentas, totalAnual));
        return sb.toString();
    }
}
