package com.tecnoweb.grupo21sa;

import com.tecnoweb.grupo21sa.command.CommandInterpreter;
import java.util.Scanner;

/**
 * Prueba interactiva paso a paso.
 * Ejecuta cada comando y espera ENTER para continuar.
 * 
 * Uso: mvn -q compile exec:java "-Dexec.mainClass=com.tecnoweb.grupo21sa.TestInteractivo"
 */
public class TestInteractivo {

    private static final Scanner sc = new Scanner(System.in);
    private static int paso = 0;
    private static int total = 0;

    public static void main(String[] args) {
        cls();
        System.out.println("==========================================================");
        System.out.println("   SISTEMA FIRST - Grupo21sa | PRUEBAS INTERACTIVAS");
        System.out.println("   Presiona ENTER para avanzar al siguiente comando");
        System.out.println("   Escribe 'saltar' para ir al siguiente CU");
        System.out.println("   Escribe 'salir' para terminar");
        System.out.println("==========================================================");
        esperar("Presiona ENTER para comenzar...");

        // =============================================
        // HELP
        // =============================================
        seccion("COMANDO HELP");
        paso("Ver todos los comandos disponibles",
             "help");

        // =============================================
        // CU1: USUARIOS
        // =============================================
        seccion("CU1 — GESTION DE USUARIOS");

        paso("Crear PROPIETARIO — Leonardo Osinaga",
             "usuario save (11111111, Leonardo, Osinaga, leo@gmail.com, 70111111, admin123, PROPIETARIO)");

        paso("Crear VENDEDOR — Ivana Lengstorff",
             "usuario save (22222222, Ivana, Lengstorff, ivana@gmail.com, 70222222, vende456, VENDEDOR)");

        paso("Crear CLIENTE — Luis Anez",
             "usuario save (33333333, Luis, Anez, luis@gmail.com, 70333333, client789, CLIENTE)");

        paso("Crear segundo CLIENTE — Maria Torres",
             "usuario save (44444444, Maria, Torres, maria@gmail.com, 70444444, maria123, CLIENTE)");

        paso("Listar TODOS los usuarios (deberian ser 5 con el admin)",
             "usuario findAll ()");

        paso("Buscar usuario por ID (ID 2 = Leonardo)",
             "usuario findById (2)");

        paso("Filtrar solo CLIENTES",
             "usuario findByRol (CLIENTE)");

        paso("Actualizar datos de Luis (cambiar email)",
             "usuario update (4, 33333333, Luis, Anez Cortez, luis_nuevo@gmail.com, 70333333, newpass, CLIENTE)");

        paso("Desactivar a Maria (soft delete)",
             "usuario delete (5)");

        paso("Verificar: Maria ya NO aparece en la lista",
             "usuario findAll ()");

        revisar("USUARIO: Verifica en TablePlus que la tabla 'usuario' tiene 5 filas, Maria con activo=false");

        // =============================================
        // CU2: CATEGORIAS Y PRODUCTOS
        // =============================================
        seccion("CU2 — CATEGORIAS Y PRODUCTOS");

        paso("Ver categorias (ya existen 3 del schema: HOMBRE, MUJER, NINOS)",
             "categoria findAll ()");

        paso("Crear producto 1: Camisa Oxford Azul (categoria HOMBRE, id=1)",
             "producto save (1, Camisa Oxford Azul, Camisa formal de algodon premium, 150.00, M, https://img.com/camisa.jpg, PRD-0001)");

        paso("Crear producto 2: Jean Slim Negro (categoria HOMBRE, id=1)",
             "producto save (1, Jean Slim Negro, Jean elastizado corte slim fit, 180.00, 32, https://img.com/jean.jpg, PRD-0002)");

        paso("Crear producto 3: Blusa Floral Rosa (categoria MUJER, id=2)",
             "producto save (2, Blusa Floral Rosa, Blusa manga corta estampada, 120.00, S, https://img.com/blusa.jpg, PRD-0003)");

        paso("Crear producto 4: Polo Escolar Blanco (categoria NINOS, id=3)",
             "producto save (3, Polo Escolar Blanco, Polo pique para ninos, 80.00, 8, https://img.com/polo.jpg, PRD-0004)");

        paso("Dar stock al producto 1: +50 unidades",
             "producto updateStock (1, 50)");
        paso("Dar stock al producto 2: +30 unidades",
             "producto updateStock (2, 30)");
        paso("Dar stock al producto 3: +20 unidades",
             "producto updateStock (3, 20)");
        paso("Dar stock al producto 4: +40 unidades",
             "producto updateStock (4, 40)");

        paso("Listar TODOS los productos con stock actualizado",
             "producto findAll ()");

        paso("Buscar por ID (producto 1)",
             "producto findById (1)");

        paso("Filtrar productos categoria HOMBRE (id=1)",
             "producto findByCategoria (1)");

        paso("Filtrar productos talla M",
             "producto findByTalla (M)");

        paso("Actualizar producto 1 (cambiar nombre a Camisa Oxford Celeste)",
             "producto update (1, 1, Camisa Oxford Celeste, Camisa formal premium edicion 2026, 165.00, M, https://img.com/camisa2.jpg, PRD-0001)");

        revisar("PRODUCTO: Verifica en TablePlus tabla 'producto' → 4 filas, producto 1 con nombre actualizado y stock=50");

        // =============================================
        // CU3: CATALOGOS Y PROMOCIONES
        // =============================================
        seccion("CU3 — CATALOGOS Y PROMOCIONES");

        paso("Crear catalogo 'Coleccion Verano 2026' tipo DESTACADO",
             "catalogo save (Coleccion Verano 2026, DESTACADO, Los mejores productos de la temporada)");

        paso("Agregar Camisa Oxford al catalogo (catalogo=1, producto=1)",
             "catalogo addProducto (1, 1)");

        paso("Agregar Blusa Floral al catalogo (catalogo=1, producto=3)",
             "catalogo addProducto (1, 3)");

        paso("Listar catalogos",
             "catalogo findAll ()");

        paso("Ver catalogo con detalle de productos",
             "catalogo findById (1)");

        paso("Quitar Blusa Floral del catalogo",
             "catalogo removeProducto (1, 3)");

        paso("Verificar: catalogo solo tiene 1 producto ahora",
             "catalogo findById (1)");

        paso("Crear promocion: 20% descuento en camisas",
             "promocion save (Oferta Invierno, 20 porciento descuento en camisas, 20.0, 2026-06-01, 2026-07-31)");

        paso("Agregar Camisa Oxford a la promocion",
             "promocion addProducto (1, 1)");

        paso("Agregar Jean Slim a la promocion",
             "promocion addProducto (1, 2)");

        paso("Listar promociones vigentes",
             "promocion findAll ()");

        revisar("CATALOGO/PROMO: Verifica tablas 'catalogo', 'catalogo_producto', 'promocion', 'producto_promocion'");

        // =============================================
        // CU4: PEDIDOS
        // =============================================
        seccion("CU4 — GESTION DE PEDIDOS");

        paso("Crear pedido como CLIENTE Luis (id=4)",
             "pedido save (4, Av. Banzer 500 3er anillo, 70333333, Frente al mercado Los Pozos)");

        paso("Agregar 2 Camisas Oxford al pedido (pedido=1, producto=1, cant=2)",
             "pedido addProducto (1, 1, 2)");

        paso("Agregar 1 Jean Slim al pedido (pedido=1, producto=2, cant=1)",
             "pedido addProducto (1, 2, 1)");

        paso("Ver detalle completo del pedido (con total calculado)",
             "pedido findById (1)");

        paso("Listar TODOS los pedidos",
             "pedido findAll ()");

        paso("Buscar pedidos del cliente Luis (id=4)",
             "pedido findByUsuario (4)");

        paso("Buscar pedidos en estado PENDIENTE",
             "pedido findByEstado (PENDIENTE)");

        paso("Cambiar estado a CONFIRMADO",
             "pedido updateEstado (1, CONFIRMADO)");

        paso("Verificar: pedido ahora CONFIRMADO",
             "pedido findById (1)");

        revisar("PEDIDO: Verifica tablas 'pedido' (estado=CONFIRMADO) y 'detalle_pedido' (2 filas)");

        // =============================================
        // CU5: INVENTARIO
        // =============================================
        seccion("CU5 — INVENTARIO (PEPS / UEPS / PROMEDIO)");

        paso("INGRESO: 100 unidades del producto 1 a Bs.80 c/u (tecnica PEPS, usuario Ivana=3)",
             "inventario ingreso (1, 100, 80.00, PEPS, 3, Compra lote enero proveedor ABC)");

        paso("INGRESO: 50 unidades del producto 1 a Bs.90 c/u (precio mayor, mismo producto)",
             "inventario ingreso (1, 50, 90.00, PEPS, 3, Segundo lote febrero precio mayor)");

        paso("SALIDA: 20 unidades del producto 1 a Bs.80 (venta mostrador)",
             "inventario salida (1, 20, 80.00, PEPS, 3, Venta mostrador)");

        paso("Consultar stock actual del producto 1",
             "inventario stockActual (1)");

        paso("Costo Promedio Ponderado del producto 1",
             "inventario costoPromedio (1)");

        paso("Valuacion PEPS (FIFO) — primeros en entrar, primeros en salir",
             "inventario valorPEPS (1)");

        paso("Valuacion UEPS (LIFO) — ultimos en entrar, primeros en salir",
             "inventario valorUEPS (1)");

        paso("Historial de movimientos del producto 1",
             "inventario findByProducto (1)");

        paso("TODOS los movimientos del sistema",
             "inventario findAll ()");

        revisar("INVENTARIO: Verifica tabla 'inventario' (3 movimientos) y 'producto' (stock_actual del prod 1)");

        // =============================================
        // CU6: VENTAS
        // =============================================
        seccion("CU6 — VENTAS");

        paso("Registrar venta del pedido 1 (vendedor Ivana=3). Total se calcula automaticamente del detalle",
             "venta save (1, 3)");

        paso("Listar ventas",
             "venta findAll ()");

        paso("Ver detalle de la venta 1",
             "venta findById (1)");

        paso("Ventas del producto 1 (Camisa Oxford)",
             "venta findByProducto (1)");

        paso("Total ventas del mes mayo 2026",
             "venta totalMes (2026, 5)");

        revisar("VENTA: Verifica tabla 'venta' (total auto-calculado) y 'pedido' (estado=CONFIRMADO)");

        // =============================================
        // CU7: PAGOS — CONTADO
        // =============================================
        seccion("CU7 — PAGOS (CONTADO)");

        paso("Pago al CONTADO de la venta 1 (monto total, fecha hoy)",
             "pago contado (1, 510.00, 2026-05-27)");

        paso("Ver pago de la venta 1",
             "pago findByVenta (1)");

        paso("Listar TODOS los pagos",
             "pago findAll ()");

        revisar("PAGO CONTADO: Verifica tabla 'pago' (modalidad=CONTADO, num_cuotas=1)");

        // =============================================
        // CU7: PAGOS — CREDITO
        // =============================================
        seccion("CU7 — PAGOS (CREDITO CON CUOTAS)");

        paso("Primero crear un segundo pedido para probar credito",
             "pedido save (4, Calle Junin 200, 70333333, Al lado del banco union)");

        paso("Agregar 3 Blusas Florales al pedido 2",
             "pedido addProducto (2, 3, 3)");

        paso("Ver detalle del pedido 2",
             "pedido findById (2)");

        paso("Registrar venta del pedido 2",
             "venta save (2, 3)");

        paso("Pago a CREDITO: Bs.360 en 3 cuotas desde 2026-06-01",
             "pago credito (2, 360.00, 3, 2026-06-01)");

        paso("Ver las 3 cuotas generadas automaticamente",
             "cuota findByPago (2)");

        paso("Pagar la PRIMERA cuota (pago=2, cuota #1, fecha=2026-06-01)",
             "cuota pagarCuota (2, 1, 2026-06-01)");

        paso("Ver cuotas actualizadas: cuota 1 = PAGADO, cuotas 2 y 3 = PENDIENTE",
             "cuota findByPago (2)");

        paso("Consultar cuotas vencidas (no deberia haber porque son futuras)",
             "cuota vencidas ()");

        revisar("CUOTAS: Verifica tabla 'pago' (2 filas) y 'cuota' (3 filas: 1 PAGADO, 2 PENDIENTE)");

        // =============================================
        // CU8: REPORTES
        // =============================================
        seccion("CU8 — REPORTES Y ESTADISTICAS");

        paso("DASHBOARD general del sistema",
             "reporte dashboard ()");

        paso("Reporte: ventas del mes mayo 2026",
             "reporte ventasMes (2026, 5)");

        paso("Reporte: ganancias anuales 2026",
             "reporte gananciasAnio (2026)");

        paso("Reporte: top 10 productos mas vendidos",
             "reporte productosMasVendidos ()");

        paso("Reporte: productos con stock bajo (limite 25 unidades)",
             "reporte stockBajo (25)");

        paso("Reporte: pedidos pendientes de atencion",
             "reporte pedidosPendientes ()");

        paso("Reporte: cuotas vencidas",
             "reporte cuotasVencidas ()");

        paso("Reporte: top 10 clientes frecuentes",
             "reporte clientesFrecuentes ()");

        // =============================================
        // PRUEBAS DE ERROR
        // =============================================
        seccion("PRUEBAS DE VALIDACION Y ERRORES");

        paso("Error: formato incorrecto (sin parentesis)",
             "hola mundo");

        paso("Error: entidad que no existe",
             "dinosaurio save (1, 2, 3)");

        paso("Error: accion que no existe",
             "usuario volar (1)");

        paso("Error: parametros insuficientes",
             "usuario save (solo_un_param)");

        paso("Error: rol invalido",
             "usuario save (999, Test, Test, t@t.com, 700, pass123, INVALIDO)");

        paso("Error: producto que no existe",
             "producto delete (9999)");

        // =============================================
        // FIN
        // =============================================
        System.out.println("\n");
        System.out.println("==========================================================");
        System.out.println("   PRUEBAS COMPLETADAS");
        System.out.println("==========================================================");
        System.out.println("   Total comandos ejecutados: " + total);
        System.out.println("   Sistema First - Grupo21sa");
        System.out.println("==========================================================");
    }

    // -----------------------------------------------
    // Ejecuta un comando y espera ENTER
    // -----------------------------------------------
    private static void paso(String descripcion, String comando) {
        paso++;
        total++;
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────");
        System.out.println("  │ PASO " + paso + ": " + descripcion);
        System.out.println("  │ CMD:  " + comando);
        System.out.println("  └─────────────────────────────────────────────────────");
        System.out.print("  >> Presiona ENTER para ejecutar (o 'saltar'/'salir'): ");
        String input = sc.nextLine().trim().toLowerCase();

        if (input.equals("salir")) {
            System.out.println("\n  Pruebas terminadas por el usuario.");
            System.exit(0);
        }
        if (input.equals("saltar")) {
            System.out.println("  [SALTADO]");
            return;
        }

        System.out.println("  ──────────── RESPUESTA ────────────");
        try {
            String result = CommandInterpreter.interpret(comando);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("  EXCEPCION: " + e.getMessage());
        }
        System.out.println("  ───────────────────────────────────");
    }

    // -----------------------------------------------
    // Muestra encabezado de seccion (CU)
    // -----------------------------------------------
    private static void seccion(String titulo) {
        paso = 0;
        System.out.println("\n");
        System.out.println("  ╔═════════════════════════════════════════════════════╗");
        System.out.println("  ║  " + titulo);
        System.out.println("  ╚═════════════════════════════════════════════════════╝");
    }

    // -----------------------------------------------
    // Pausa para revisar en TablePlus
    // -----------------------------------------------
    private static void revisar(String mensaje) {
        System.out.println();
        System.out.println("  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  👀 REVISA EN TABLEPLUS                              ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");
        System.out.println("  " + mensaje);
        System.out.print("  >> Presiona ENTER cuando termines de revisar... ");
        sc.nextLine();
    }

    // -----------------------------------------------
    // Esperar ENTER
    // -----------------------------------------------
    private static void esperar(String msg) {
        System.out.print("\n  " + msg + " ");
        sc.nextLine();
    }

    // -----------------------------------------------
    // Limpiar pantalla
    // -----------------------------------------------
    private static void cls() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
