-- =============================================
-- DATOS DE PRUEBA — Sistema First Grupo21sa
-- Tienda de ropa "First" — Santa Cruz, Bolivia
-- =============================================

-- =============================================
-- USUARIOS (15 usuarios variados)
-- =============================================
-- El admin ya existe del schema (ID 1)

-- Propietarios (2)
INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('5678901', 'Leonardo', 'Osinaga Quiroz', 'leonardo@first.com.bo', '78945612', 'leo2026', 'PROPIETARIO');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('6789012', 'Ivana', 'Lengstorff Heredia', 'ivana@first.com.bo', '76543210', 'ivana2026', 'PROPIETARIO');

-- Vendedores (4)
INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('7890123', 'Carlos', 'Mendoza Rivera', 'carlos.v@first.com.bo', '70112233', 'carlos123', 'VENDEDOR');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('8901234', 'Andrea', 'Suarez Torrez', 'andrea.v@first.com.bo', '70223344', 'andrea123', 'VENDEDOR');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('9012345', 'Fernando', 'Rojas Mamani', 'fernando.v@first.com.bo', '70334455', 'fernando123', 'VENDEDOR');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('1234509', 'Sofia', 'Gutierrez Paz', 'sofia.v@first.com.bo', '70445566', 'sofia123', 'VENDEDOR');

-- Clientes (8)
INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('1111111', 'Luis Alberto', 'Anez Cortez', 'luis.anez@gmail.com', '71001001', 'luis2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('2222222', 'Maria Fernanda', 'Vargas Lopez', 'maria.vargas@gmail.com', '71002002', 'maria2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('3333333', 'Roberto', 'Chaves Pena', 'roberto.chaves@hotmail.com', '71003003', 'roberto2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('4444444', 'Carmen Rosa', 'Flores Quispe', 'carmen.flores@gmail.com', '71004004', 'carmen2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('5555555', 'Diego', 'Montano Salazar', 'diego.montano@yahoo.com', '71005005', 'diego2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('6666666', 'Ana Patricia', 'Ribera Justiniano', 'ana.ribera@gmail.com', '71006006', 'ana2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('7777777', 'Jorge Luis', 'Peredo Sandoval', 'jorge.peredo@gmail.com', '71007007', 'jorge2026', 'CLIENTE');

INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('8888888', 'Valentina', 'Saucedo Arce', 'valentina.s@gmail.com', '71008008', 'vale2026', 'CLIENTE');

-- =============================================
-- PRODUCTOS (20 productos variados)
-- =============================================
-- Categorias ya existen: 1=HOMBRE, 2=MUJER, 3=NINOS

-- HOMBRE (7 productos)
INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Camisa Oxford Azul', 'Camisa formal de algodon egipcio, cuello button-down', 185.00, 'M', 'https://first.com.bo/img/camisa-oxford.jpg', 'PRD-H001', 45);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Jean Slim Fit Negro', 'Jean elastizado corte slim, lavado oscuro premium', 220.00, '32', 'https://first.com.bo/img/jean-slim.jpg', 'PRD-H002', 35);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Polo Ralph Classic', 'Polo pique manga corta, logo bordado', 150.00, 'L', 'https://first.com.bo/img/polo-ralph.jpg', 'PRD-H003', 60);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Chaqueta Cuero Marron', 'Chaqueta de cuero genuino, forro interno suave', 650.00, 'L', 'https://first.com.bo/img/chaqueta-cuero.jpg', 'PRD-H004', 12);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Pantalon Chino Beige', 'Pantalon casual de algodon, corte recto', 175.00, '34', 'https://first.com.bo/img/chino-beige.jpg', 'PRD-H005', 40);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Camiseta Basica Blanca', 'Camiseta cuello redondo 100% algodon pima', 65.00, 'M', 'https://first.com.bo/img/camiseta-blanca.jpg', 'PRD-H006', 100);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (1, 'Bermuda Cargo Verde', 'Bermuda con bolsillos laterales, tela drill', 130.00, 'L', 'https://first.com.bo/img/bermuda-cargo.jpg', 'PRD-H007', 25);

-- MUJER (8 productos)
INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Blusa Floral Rosa', 'Blusa manga corta estampada floral, tela gasa', 145.00, 'S', 'https://first.com.bo/img/blusa-floral.jpg', 'PRD-M001', 30);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Vestido Coctel Negro', 'Vestido corto elegante, escote V, tela crepe', 380.00, 'M', 'https://first.com.bo/img/vestido-coctel.jpg', 'PRD-M002', 15);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Jean Skinny Celeste', 'Jean cintura alta, elastizado, lavado claro', 195.00, '28', 'https://first.com.bo/img/jean-skinny.jpg', 'PRD-M003', 28);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Falda Plisada Beige', 'Falda midi plisada, cintura elastica', 160.00, 'S', 'https://first.com.bo/img/falda-plisada.jpg', 'PRD-M004', 20);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Blazer Ejecutivo Gris', 'Blazer entallado con forro, 2 botones', 420.00, 'M', 'https://first.com.bo/img/blazer-gris.jpg', 'PRD-M005', 10);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Top Crop Blanco', 'Top corto manga larga, algodon stretch', 85.00, 'S', 'https://first.com.bo/img/top-crop.jpg', 'PRD-M006', 50);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Cardigan Lana Rosa', 'Cardigan tejido suave, botones frontales', 210.00, 'M', 'https://first.com.bo/img/cardigan-rosa.jpg', 'PRD-M007', 18);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (2, 'Pantalon Palazzo Negro', 'Pantalon ancho fluido, cintura alta', 190.00, 'M', 'https://first.com.bo/img/palazzo-negro.jpg', 'PRD-M008', 22);

-- NINOS (5 productos)
INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (3, 'Polo Escolar Blanco', 'Polo pique uniforme, algodon reforzado', 55.00, '8', 'https://first.com.bo/img/polo-escolar.jpg', 'PRD-N001', 80);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (3, 'Jean Nino Azul', 'Jean clasico para ninos, cintura ajustable', 120.00, '10', 'https://first.com.bo/img/jean-nino.jpg', 'PRD-N002', 45);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (3, 'Conjunto Deportivo Rojo', 'Polera + pantalon deportivo, tela dry-fit', 165.00, '12', 'https://first.com.bo/img/conjunto-deport.jpg', 'PRD-N003', 30);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (3, 'Vestido Nina Floreado', 'Vestido casual con lazo, estampado flores', 140.00, '6', 'https://first.com.bo/img/vestido-nina.jpg', 'PRD-N004', 25);

INSERT INTO PRODUCTO (categoria_id, nombre, descripcion, precio, talla, imagen_url, codigo_qr, stock_actual)
VALUES (3, 'Pijama Dinosaurios', 'Pijama 2 piezas estampado, algodon suave', 95.00, '8', 'https://first.com.bo/img/pijama-dinos.jpg', 'PRD-N005', 35);

-- =============================================
-- CATALOGOS (3 catalogos con productos)
-- =============================================
INSERT INTO CATALOGO (nombre, tipo, descripcion) VALUES ('Coleccion Verano 2026', 'TEMPORADA', 'Los mejores looks para la temporada de calor');
INSERT INTO CATALOGO (nombre, tipo, descripcion) VALUES ('Novedades Junio', 'NUEVO', 'Ultimas tendencias recien llegadas');
INSERT INTO CATALOGO (nombre, tipo, descripcion) VALUES ('Lo Mas Vendido', 'DESTACADO', 'Los favoritos de nuestros clientes');

INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (1, 6);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (1, 7);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (1, 8);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (1, 14);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (2, 4);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (2, 9);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (2, 15);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (3, 1);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (3, 2);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (3, 3);
INSERT INTO CATALOGO_PRODUCTO (catalogo_id, producto_id) VALUES (3, 10);

-- =============================================
-- PROMOCIONES (3 promociones con productos)
-- =============================================
INSERT INTO PROMOCION (nombre, descripcion, porcentaje_descuento, fecha_inicio, fecha_fin)
VALUES ('Oferta Invierno 2026', '25% de descuento en chaquetas y blazers', 25.00, '2026-06-01', '2026-07-31');

INSERT INTO PROMOCION (nombre, descripcion, porcentaje_descuento, fecha_inicio, fecha_fin)
VALUES ('Back to School', '15% en uniformes y ropa escolar', 15.00, '2026-01-15', '2026-02-28');

INSERT INTO PROMOCION (nombre, descripcion, porcentaje_descuento, fecha_inicio, fecha_fin)
VALUES ('Hot Sale Mayo', '30% en camisetas y tops basicos', 30.00, '2026-05-01', '2026-05-31');

INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (1, 4);
INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (1, 13);
INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (2, 16);
INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (2, 17);
INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (3, 6);
INSERT INTO PRODUCTO_PROMOCION (promocion_id, producto_id) VALUES (3, 14);

-- =============================================
-- INVENTARIO (movimientos de stock)
-- =============================================
-- Ingresos iniciales (usuario 4 = Carlos vendedor)
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (1, 'INGRESO', 50, 95.00, 'PEPS', 4, 'Compra inicial proveedor TextilBolivia Lote-001');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (1, 'INGRESO', 30, 100.00, 'PEPS', 4, 'Segundo lote proveedor TextilBolivia Lote-002');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (2, 'INGRESO', 40, 120.00, 'PEPS', 4, 'Compra jeans DenimCruz Lote-045');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (3, 'INGRESO', 70, 75.00, 'PROMEDIO', 5, 'Compra polos ImportadoraSCZ');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (4, 'INGRESO', 15, 380.00, 'UEPS', 4, 'Compra chaquetas cuero CuerosFinos');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (8, 'INGRESO', 35, 72.00, 'PEPS', 5, 'Compra blusas ModaFloral');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (9, 'INGRESO', 20, 210.00, 'PEPS', 5, 'Compra vestidos EleganciaBO');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (16, 'INGRESO', 100, 28.00, 'PROMEDIO', 4, 'Compra polos escolares UniformesSCZ');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (10, 'INGRESO', 30, 105.00, 'PEPS', 5, 'Compra jeans skinny DenimCruz');

-- Algunas salidas
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (1, 'SALIDA', 15, 95.00, 'PEPS', 4, 'Venta mostrador semana 1 mayo');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (3, 'SALIDA', 20, 75.00, 'PROMEDIO', 5, 'Venta online mayo');
INSERT INTO INVENTARIO (producto_id, tipo, cantidad, costo_unitario, tecnica_valuacion, usuario_id, observacion)
VALUES (16, 'SALIDA', 30, 28.00, 'PROMEDIO', 4, 'Venta uniformes colegio Santa Cruz');

-- =============================================
-- PEDIDOS (6 pedidos con detalles)
-- =============================================
-- Pedido 1: Luis compra ropa de hombre
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (8, 'Av. Banzer 3er anillo #500', '71001001', 'Frente al mercado Los Pozos, edificio azul', 'CONFIRMADO');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (1, 1, 2, 185.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (1, 2, 1, 220.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (1, 6, 3, 65.00);

-- Pedido 2: Maria compra ropa de mujer
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (9, 'Calle Junin #200, zona central', '71002002', 'Al lado del Banco Union, puerta verde', 'CONFIRMADO');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (2, 9, 1, 380.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (2, 10, 1, 195.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (2, 14, 2, 85.00);

-- Pedido 3: Roberto compra para sus hijos
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (10, 'Barrio Equipetrol, calle 10', '71003003', 'Casa con porton blanco', 'CONFIRMADO');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (3, 16, 4, 55.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (3, 17, 2, 120.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (3, 20, 1, 95.00);

-- Pedido 4: Carmen compra variado
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (11, 'Av. Cristo Redentor km 5', '71004004', 'Condominio Las Palmas, depto 4B', 'CONFIRMADO');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (4, 4, 1, 650.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (4, 13, 1, 420.00);

-- Pedido 5: Diego (pendiente aun)
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (12, 'Plan 3000 UV 120', '71005005', 'Cerca de la plaza principal', 'PENDIENTE');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (5, 3, 2, 150.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (5, 5, 1, 175.00);

-- Pedido 6: Ana (pendiente)
INSERT INTO PEDIDO (usuario_id, direccion, telefono, referencia, estado)
VALUES (13, 'Av. Santos Dumont 4to anillo', '71006006', 'Edificio Torres del Sol piso 8', 'PENDIENTE');

INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (6, 8, 2, 145.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (6, 11, 1, 160.00);
INSERT INTO DETALLE_PEDIDO (pedido_id, producto_id, cantidad, precio_unitario)
VALUES (6, 15, 1, 210.00);

-- =============================================
-- VENTAS (4 ventas de pedidos confirmados)
-- =============================================
INSERT INTO VENTA (pedido_id, usuario_id, total, fecha)
VALUES (1, 4, 785.00, '2026-05-10');

INSERT INTO VENTA (pedido_id, usuario_id, total, fecha)
VALUES (2, 5, 745.00, '2026-05-15');

INSERT INTO VENTA (pedido_id, usuario_id, total, fecha)
VALUES (3, 4, 555.00, '2026-05-18');

INSERT INTO VENTA (pedido_id, usuario_id, total, fecha)
VALUES (4, 5, 1070.00, '2026-05-22');

-- =============================================
-- PAGOS (4 pagos: 2 contado + 2 credito)
-- =============================================
-- Pago 1: Luis paga al contado
INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago)
VALUES (1, 'CONTADO', 785.00, 1, '2026-05-10');

-- Pago 2: Maria paga a credito en 3 cuotas
INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago)
VALUES (2, 'CREDITO', 745.00, 3, '2026-05-15');

-- Pago 3: Roberto paga al contado
INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago)
VALUES (3, 'CONTADO', 555.00, 1, '2026-05-18');

-- Pago 4: Carmen paga a credito en 4 cuotas
INSERT INTO PAGO (venta_id, modalidad, monto_total, num_cuotas, fecha_pago)
VALUES (4, 'CREDITO', 1070.00, 4, '2026-05-22');

-- =============================================
-- CUOTAS (para los pagos a credito)
-- =============================================
-- Cuotas de Maria (pago 2 = 745/3 = 248.33)
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado)
VALUES (2, 1, 248.33, '2026-06-15', 'PAGADO');
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado, fecha_pago)
VALUES (2, 2, 248.33, '2026-07-15', 'PENDIENTE', NULL);
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado, fecha_pago)
VALUES (2, 3, 248.34, '2026-08-15', 'PENDIENTE', NULL);

-- Cuotas de Carmen (pago 4 = 1070/4 = 267.50)
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado)
VALUES (4, 1, 267.50, '2026-06-22', 'PENDIENTE');
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado)
VALUES (4, 2, 267.50, '2026-07-22', 'PENDIENTE');
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado)
VALUES (4, 3, 267.50, '2026-08-22', 'PENDIENTE');
INSERT INTO CUOTA (pago_id, num_cuota, monto, fecha_vencimiento, estado)
VALUES (4, 4, 267.50, '2026-09-22', 'PENDIENTE');

-- Marcar cuota 1 de Maria como pagada
UPDATE CUOTA SET estado='PAGADO', fecha_pago='2026-06-15' WHERE pago_id=2 AND num_cuota=1;
