package com.tecnoweb.grupo21sa;

import com.tecnoweb.grupo21sa.command.CommandInterpreter;

/**
 * Prueba local de todos los CUs sin depender del correo.
 * Ejecuta cada comando y muestra la respuesta directamente en consola.
 *
 * Uso: mvn compile exec:java -Dexec.mainClass="com.tecnoweb.grupo21sa.TestLocal"
 */
public class TestLocal {

    private static int total = 0;
    private static int ok = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        System.out.println("=======================================================");
        System.out.println(" PRUEBAS LOCALES — Sistema First Grupo21sa");
        System.out.println(" Ejecutando todos los CUs contra BD local (Docker)");
        System.out.println("=======================================================\n");

        // === HELP ===
        test("HELP", "help");

        // === CU1: USUARIOS ===
        header("CU1 — USUARIOS");
        test("Crear usuario PROPIETARIO",
             "usuario save (99001, Admin, Sistema, admin@first.com, 70000001, admin123, PROPIETARIO)");
        test("Crear usuario VENDEDOR",
             "usuario save (99002, Maria, Lopez, maria@first.com, 70000002, vende456, VENDEDOR)");
        test("Crear usuario CLIENTE",
             "usuario save (99003, Carlos, Mendez, carlos@gmail.com, 70000003, client789, CLIENTE)");
        test("Crear segundo CLIENTE",
             "usuario save (99004, Ana, Torres, ana@gmail.com, 70000004, ana12345, CLIENTE)");
        test("Listar todos los usuarios",
             "usuario findAll ()");
        test("Buscar usuario por ID",
             "usuario findById (1)");
        test("Buscar usuarios por rol CLIENTE",
             "usuario findByRol (CLIENTE)");
        test("Actualizar usuario",
             "usuario update (3, 99003, Carlos, Mendez, carlos2@gmail.com, 70000003, newpass123, CLIENTE)");
        test("Desactivar usuario",
             "usuario delete (4)");
        test("Verificar que ya no aparece",
             "usuario findAll ()");

        // === CU2: CATEGORIAS ===
        header("CU2 — CATEGORIAS");
        test("Crear categoria HOMBRE",
             "categoria save (HOMBRE, Ropa y accesorios para hombre)");
        test("Crear categoria MUJER",
             "categoria save (MUJER, Ropa y accesorios para mujer)");
        test("Crear categoria NINOS",
             "categoria save (NINOS, Ropa y accesorios para ninos)");
        test("Listar categorias",
             "categoria findAll ()");

        // === CU2: PRODUCTOS ===
        header("CU2 — PRODUCTOS");
        test("Crear producto 1 — Camisa Oxford",
             "producto save (1, Camisa Oxford Azul, Camisa formal de algodon, 150.00, M, https://img.com/camisa.jpg, PRD-0001)");
        test("Crear producto 2 — Jean Slim",
             "producto save (1, Jean Slim Negro, Jean elastizado corte slim, 180.00, 32, https://img.com/jean.jpg, PRD-0002)");
        test("Crear producto 3 — Blusa Floral",
             "producto save (2, Blusa Floral Rosa, Blusa manga corta estampada, 120.00, S, https://img.com/blusa.jpg, PRD-0003)");
        test("Crear producto 4 — Polo Ninos",
             "producto save (3, Polo Pique Blanco, Polo escolar para ninos, 80.00, 8, https://img.com/polo.jpg, PRD-0004)");
        test("Listar todos los productos",
             "producto findAll ()");
        test("Buscar producto por ID",
             "producto findById (1)");
        test("Buscar productos por categoria HOMBRE (id=1)",
             "producto findByCategoria (1)");
        test("Buscar productos por talla M",
             "producto findByTalla (M)");
        test("Actualizar stock del producto 1 (+50)",
             "producto updateStock (1, 50)");
        test("Actualizar stock del producto 2 (+30)",
             "producto updateStock (2, 30)");
        test("Actualizar stock del producto 3 (+20)",
             "producto updateStock (3, 20)");
        test("Actualizar stock del producto 4 (+40)",
             "producto updateStock (4, 40)");
        test("Actualizar producto",
             "producto update (1, 1, Camisa Oxford Celeste, Camisa formal premium, 165.00, M, https://img.com/camisa2.jpg, PRD-0001)");

        // === CU3: CATALOGOS ===
        header("CU3 — CATALOGOS");
        test("Crear catalogo DESTACADO",
             "catalogo save (Coleccion Verano 2026, DESTACADO, Los mejores productos de temporada)");
        test("Agregar producto 1 al catalogo",
             "catalogo addProducto (1, 1)");
        test("Agregar producto 3 al catalogo",
             "catalogo addProducto (1, 3)");
        test("Listar catalogos",
             "catalogo findAll ()");
        test("Ver catalogo con productos",
             "catalogo findById (1)");
        test("Quitar producto del catalogo",
             "catalogo removeProducto (1, 3)");

        // === CU3: PROMOCIONES ===
        header("CU3 — PROMOCIONES");
        test("Crear promocion 20% descuento",
             "promocion save (Oferta Invierno, 20 porciento en ropa de hombre, 20.0, 2026-06-01, 2026-07-31)");
        test("Agregar producto a promocion",
             "promocion addProducto (1, 1)");
        test("Agregar segundo producto a promocion",
             "promocion addProducto (1, 2)");
        test("Listar promociones vigentes",
             "promocion findAll ()");

        // === CU4: PEDIDOS ===
        header("CU4 — PEDIDOS");
        test("Crear pedido para cliente ID 3",
             "pedido save (3, Av. Banzer 500, 70000003, Frente al mercado Los Pozos)");
        test("Agregar producto al pedido (Camisa x2)",
             "pedido addProducto (1, 1, 2)");
        test("Agregar producto al pedido (Jean x1)",
             "pedido addProducto (1, 2, 1)");
        test("Ver detalle del pedido",
             "pedido findById (1)");
        test("Listar todos los pedidos",
             "pedido findAll ()");
        test("Buscar pedidos del usuario 3",
             "pedido findByUsuario (3)");
        test("Buscar pedidos PENDIENTE",
             "pedido findByEstado (PENDIENTE)");
        test("Actualizar estado a CONFIRMADO",
             "pedido updateEstado (1, CONFIRMADO)");

        // === CU5: INVENTARIO ===
        header("CU5 — INVENTARIO");
        test("Ingreso inventario producto 1 (50 uds a Bs. 80)",
             "inventario ingreso (1, 50, 80.00, PEPS, 1, Compra inicial lote enero)");
        test("Ingreso inventario producto 1 (30 uds a Bs. 85)",
             "inventario ingreso (1, 30, 85.00, PEPS, 1, Segundo lote febrero)");
        test("Salida inventario producto 1 (10 uds)",
             "inventario salida (1, 10, 80.00, PEPS, 2, Venta mostrador)");
        test("Stock actual producto 1",
             "inventario stockActual (1)");
        test("Movimientos del producto 1",
             "inventario findByProducto (1)");
        test("Costo promedio producto 1",
             "inventario costoPromedio (1)");
        test("Valor PEPS producto 1",
             "inventario valorPEPS (1)");
        test("Valor UEPS producto 1",
             "inventario valorUEPS (1)");
        test("Todos los movimientos",
             "inventario findAll ()");

        // === CU6: VENTAS ===
        header("CU6 — VENTAS");
        test("Registrar venta del pedido 1 (vendedor ID 2)",
             "venta save (1, 2)");
        test("Listar ventas",
             "venta findAll ()");
        test("Ver venta por ID",
             "venta findById (1)");
        test("Total ventas del mes actual",
             "venta totalMes (2026, 5)");

        // === CU7: PAGOS ===
        header("CU7 — PAGOS (Contado)");
        test("Pago al contado de la venta 1",
             "pago contado (1, 510.00, 2026-05-25)");
        test("Ver pagos de la venta 1",
             "pago findByVenta (1)");
        test("Listar todos los pagos",
             "pago findAll ()");

        // Crear otro pedido + venta para probar crédito
        header("CU7 — PAGOS (Credito)");
        test("Crear segundo pedido",
             "pedido save (3, Calle Junin 200, 70000003, Al lado del banco)");
        test("Agregar productos al pedido 2",
             "pedido addProducto (2, 3, 3)");
        test("Registrar venta del pedido 2",
             "venta save (2, 2)");
        test("Pago a credito — 3 cuotas",
             "pago credito (2, 360.00, 3, 2026-06-01)");
        test("Ver cuotas del pago",
             "cuota findByPago (2)");
        test("Pagar primera cuota",
             "cuota pagarCuota (2, 1, 2026-06-01)");
        test("Ver cuotas actualizadas",
             "cuota findByPago (2)");
        test("Cuotas vencidas (no deberia haber)",
             "cuota vencidas ()");

        // === CU8: REPORTES ===
        header("CU8 — REPORTES");
        test("Dashboard general",
             "reporte dashboard ()");
        test("Ventas del mes mayo 2026",
             "reporte ventasMes (2026, 5)");
        test("Productos mas vendidos",
             "reporte productosMasVendidos ()");
        test("Stock bajo (limite 25)",
             "reporte stockBajo (25)");
        test("Pedidos pendientes",
             "reporte pedidosPendientes ()");
        test("Cuotas vencidas (reporte)",
             "reporte cuotasVencidas ()");
        test("Clientes frecuentes",
             "reporte clientesFrecuentes ()");
        test("Ganancias del anio 2026 (NUEVO)",
             "reporte gananciasAnio (2026)");
        test("Ventas del producto 1 (NUEVO)",
             "venta findByProducto (1)");

        // === ERRORES INTENCIONALES ===
        header("PRUEBAS DE ERROR");
        test("Formato incorrecto (sin parentesis)",
             "hola mundo");
        test("Entidad inexistente",
             "dinosaurio save (1, 2, 3)");
        test("Accion inexistente",
             "usuario volar (1)");
        test("Parametros insuficientes",
             "usuario save (solo_un_param)");
        test("Rol invalido",
             "usuario save (999, Test, Test, t@t.com, 700, pass123, INVALIDO)");
        test("Producto delete inexistente",
             "producto delete (9999)");

        // === RESUMEN ===
        System.out.println("\n=======================================================");
        System.out.println(" RESUMEN DE PRUEBAS");
        System.out.println("=======================================================");
        System.out.println("  Total ejecutados : " + total);
        System.out.println("  Exitosos (OK)    : " + ok);
        System.out.println("  Con error (FAIL) : " + fail);
        System.out.println("  Tasa de exito    : " + (total > 0 ? (ok * 100 / total) + "%" : "N/A"));
        System.out.println("=======================================================");

        if (fail > 0) {
            System.out.println("\n  ⚠️  Hay " + fail + " prueba(s) con errores. Revise los detalles arriba.");
        } else {
            System.out.println("\n  ✅ TODAS LAS PRUEBAS PASARON CORRECTAMENTE!");
        }
    }

    private static void test(String description, String subject) {
        total++;
        System.out.println("─────────────────────────────────────────");
        System.out.println("TEST #" + total + ": " + description);
        System.out.println("CMD  : " + subject);
        System.out.println("─────────────────────────────────────────");
        try {
            String result = CommandInterpreter.interpret(subject);
            System.out.println(result);

            // Considerar errores de BD como fallo, pero errores de validación como OK
            if (result.startsWith("ERROR:") && !description.startsWith("Formato")
                && !description.startsWith("Entidad") && !description.startsWith("Accion")
                && !description.startsWith("Parametros") && !description.startsWith("Rol")
                && !description.startsWith("Producto delete inex")) {
                fail++;
                System.out.println(">>> RESULTADO: ❌ FAIL\n");
            } else {
                ok++;
                System.out.println(">>> RESULTADO: ✅ OK\n");
            }
        } catch (Exception e) {
            fail++;
            System.out.println(">>> EXCEPCION: " + e.getMessage());
            System.out.println(">>> RESULTADO: ❌ FAIL\n");
        }
    }

    private static void header(String title) {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║  " + title);
        System.out.println("╚═══════════════════════════════════════════╝");
    }
}
