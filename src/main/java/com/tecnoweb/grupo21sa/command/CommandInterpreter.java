package com.tecnoweb.grupo21sa.command;

import com.tecnoweb.grupo21sa.command.handler.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Interpreta el Subject del correo y enruta al Handler correspondiente.
 * Sintaxis: {entidad} {accion} (param1, param2, ...)
 */
public class CommandInterpreter {

    // Mapa de entidades y sus acciones válidas
    private static final Map<String, String[]> COMMANDS = new HashMap<>();

    static {
        // CU1 - Usuarios
        COMMANDS.put("usuario", new String[]{"save","update","delete","findAll","findById","findByRol"});

        // CU2 - Categorias y Productos
        COMMANDS.put("categoria", new String[]{"save","findAll"});
        COMMANDS.put("producto",  new String[]{"save","update","delete","findAll","findById","findByCategoria","findByTalla","updateStock"});

        // CU3 - Catalogos y Promociones
        COMMANDS.put("catalogo",  new String[]{"save","addProducto","removeProducto","findAll","findById"});
        COMMANDS.put("promocion", new String[]{"save","addProducto","findAll","delete"});

        // CU4 - Pedidos
        COMMANDS.put("pedido",    new String[]{"save","addProducto","removeProducto","updateEstado","findAll","findById","findByUsuario","findByEstado","delete"});

        // CU5 - Inventario
        COMMANDS.put("inventario",new String[]{"ingreso","salida","findByProducto","findAll","stockActual","costoPromedio","valorPEPS","valorUEPS"});

        // CU6 - Ventas
        COMMANDS.put("venta",     new String[]{"save","findAll","findById","findByFecha","findByProducto","totalMes"});

        // CU7 - Pagos y Cuotas
        COMMANDS.put("pago",      new String[]{"contado","credito","findByVenta","findAll"});
        COMMANDS.put("cuota",     new String[]{"pagarCuota","findByPago","vencidas"});

        // CU8 - Reportes
        COMMANDS.put("reporte",   new String[]{"dashboard","ventasMes","productosMasVendidos","stockBajo","pedidosPendientes","cuotasVencidas","clientesFrecuentes","gananciasAnio"});
    }

    /**
     * Parsea el subject y ejecuta el comando correspondiente.
     * @param subject El asunto del correo recibido
     * @return Texto de respuesta para enviar al remitente
     */
    public static String interpret(String subject) {
        // Limpiar caracteres especiales problemáticos
        subject = subject.replaceAll("[^\\p{L}\\p{N}\\s\\(\\),./@_\\-]", "").trim();
        System.out.println("[CMD] Subject recibido: " + subject);

        // Comando especial HELP
        if (subject.equalsIgnoreCase("help")) {
            return getHelpMessage();
        }

        // Regex: entidad accion (params)
        String pattern = "([a-zA-Z]+)\\s+([a-zA-Z]+)\\s*\\((.*)\\)";
        java.util.regex.Pattern regex   = java.util.regex.Pattern.compile(pattern, java.util.regex.Pattern.DOTALL);
        java.util.regex.Matcher matcher = regex.matcher(subject);

        if (!matcher.matches()) {
            return "ERROR: Formato incorrecto.\n" +
                   "Use: {entidad} {accion} (parametros)\n" +
                   "Ejemplo: usuario findAll ()\n" +
                   "Escriba 'help' para ver todos los comandos.";
        }

        String entity  = matcher.group(1).trim().toLowerCase();
        String action  = matcher.group(2).trim();
        String params  = matcher.group(3).trim();

        if (!COMMANDS.containsKey(entity)) {
            return "ERROR: Entidad '" + entity + "' no reconocida.\n" +
                   "Entidades disponibles: " + String.join(", ", COMMANDS.keySet()) + "\n" +
                   "Escriba 'help' para ver todos los comandos.";
        }

        boolean validAction = false;
        for (String a : COMMANDS.get(entity)) {
            if (a.equals(action)) { validAction = true; break; }
        }
        if (!validAction) {
            return "ERROR: Accion '" + action + "' no valida para '" + entity + "'.\n" +
                   "Acciones disponibles: " + String.join(", ", COMMANDS.get(entity));
        }

        // Enrutar al handler correspondiente
        return route(entity, action, params);
    }

    private static String route(String entity, String action, String params) {
        switch (entity) {
            case "usuario":   return HandleUsuario.execute(action, params);
            case "categoria": return HandleCategoria.execute(action, params);
            case "producto":  return HandleProducto.execute(action, params);
            case "catalogo":  return HandleCatalogo.execute(action, params);
            case "promocion": return HandlePromocion.execute(action, params);
            case "pedido":    return HandlePedido.execute(action, params);
            case "inventario":return HandleInventario.execute(action, params);
            case "venta":     return HandleVenta.execute(action, params);
            case "pago":      return HandlePago.execute(action, params);
            case "cuota":     return HandleCuota.execute(action, params);
            case "reporte":   return HandleReporte.execute(action, params);
            default:          return "ERROR: Entidad no implementada: " + entity;
        }
    }

    private static String getHelpMessage() {
        return "========================================\n" +
               " SISTEMA FIRST - Grupo21sa | COMANDOS\n" +
               "========================================\n" +
               "Formato: {entidad} {accion} (params)\n\n" +
               "--- CU1: USUARIOS ---\n" +
               "usuario save (ci, nombre, apellido, email, tel, pass, rol)\n" +
               "usuario update (id, ci, nombre, apellido, email, tel, pass, rol)\n" +
               "usuario delete (id)\n" +
               "usuario findAll ()\n" +
               "usuario findById (id)\n" +
               "usuario findByRol (rol)\n" +
               "  Roles: PROPIETARIO | VENDEDOR | CLIENTE\n\n" +
               "--- CU2: CATEGORIAS Y PRODUCTOS ---\n" +
               "categoria save (nombre, descripcion)\n" +
               "categoria findAll ()\n" +
               "producto save (catId, nombre, desc, precio, talla, imgUrl, qr)\n" +
               "producto update (id, catId, nombre, desc, precio, talla, imgUrl, qr)\n" +
               "producto delete (id)\n" +
               "producto findAll ()\n" +
               "producto findById (id)\n" +
               "producto findByCategoria (categoriaId)\n" +
               "producto findByTalla (talla)\n" +
               "producto updateStock (id, cantidad)\n\n" +
               "--- CU3: CATALOGOS Y PROMOCIONES ---\n" +
               "catalogo save (nombre, tipo, descripcion)\n" +
               "catalogo addProducto (catalogoId, productoId)\n" +
               "catalogo removeProducto (catalogoId, productoId)\n" +
               "catalogo findAll ()\n" +
               "catalogo findById (id)\n" +
               "  Tipos: DESTACADO | NUEVO | PROMOCION | TEMPORADA\n" +
               "promocion save (nombre, desc, descuento, fechaInicio, fechaFin)\n" +
               "promocion addProducto (promocionId, productoId)\n" +
               "promocion findAll ()\n" +
               "promocion delete (id)\n\n" +
               "--- CU4: PEDIDOS ---\n" +
               "pedido save (usuarioId, direccion, telefono, referencia)\n" +
               "pedido addProducto (pedidoId, productoId, cantidad)\n" +
               "pedido removeProducto (pedidoId, productoId)\n" +
               "pedido updateEstado (id, estado)\n" +
               "pedido findAll ()\n" +
               "pedido findById (id)\n" +
               "pedido findByUsuario (usuarioId)\n" +
               "pedido findByEstado (estado)\n" +
               "pedido delete (id)\n" +
               "  Estados: PENDIENTE | CONFIRMADO | ENVIADO | ENTREGADO\n\n" +
               "--- CU5: INVENTARIO ---\n" +
               "inventario ingreso (productoId, cantidad, costo, tecnica, usuarioId, observacion)\n" +
               "inventario salida (productoId, cantidad, costo, tecnica, usuarioId, observacion)\n" +
               "inventario stockActual (productoId)\n" +
               "inventario findByProducto (productoId)\n" +
               "inventario findAll ()\n" +
               "inventario costoPromedio (productoId)\n" +
               "inventario valorPEPS (productoId)\n" +
               "inventario valorUEPS (productoId)\n" +
               "  Tecnicas: PEPS | UEPS | PROMEDIO\n\n" +
               "--- CU6: VENTAS ---\n" +
               "venta save (pedidoId, vendedorId)\n" +
               "venta findAll ()\n" +
               "venta findById (id)\n" +
               "venta findByFecha (fechaInicio, fechaFin)\n" +
               "venta findByProducto (productoId)\n" +
               "venta totalMes (anio, mes)\n\n" +
               "--- CU7: PAGOS Y CUOTAS ---\n" +
               "pago contado (ventaId, montoTotal, fechaPago)\n" +
               "pago credito (ventaId, montoTotal, numCuotas, fechaInicio)\n" +
               "pago findByVenta (ventaId)\n" +
               "pago findAll ()\n" +
               "cuota pagarCuota (pagoId, numCuota, fechaPago)\n" +
               "cuota findByPago (pagoId)\n" +
               "cuota vencidas ()\n\n" +
               "--- CU8: REPORTES ---\n" +
               "reporte dashboard ()\n" +
               "reporte ventasMes (anio, mes)\n" +
               "reporte gananciasAnio (anio)\n" +
               "reporte productosMasVendidos ()\n" +
               "reporte stockBajo (limite)\n" +
               "reporte pedidosPendientes ()\n" +
               "reporte cuotasVencidas ()\n" +
               "reporte clientesFrecuentes ()\n\n" +
               "========================================\n" +
               "Sistema First | Grupo21sa - TecnoWeb\n" +
               "========================================";
    }
}
