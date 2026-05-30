-- ============================================================
-- SCHEMA: Sistema First - Grupo21sa
-- BD: db_grupo21sa @ db.tecnoweb.org.bo:5432
-- ============================================================

-- CU1: USUARIOS (Propietario, Vendedor, Cliente)
CREATE TABLE IF NOT EXISTS USUARIO (
    id          SERIAL PRIMARY KEY,
    ci          VARCHAR(20) NOT NULL,
    nombre      VARCHAR(100) NOT NULL,
    apellido    VARCHAR(100) NOT NULL,
    email       VARCHAR(255) UNIQUE NOT NULL,
    telefono    VARCHAR(20),
    password    VARCHAR(255) NOT NULL,
    rol         VARCHAR(20) NOT NULL CHECK (rol IN ('PROPIETARIO','VENDEDOR','CLIENTE')),
    activo      BOOLEAN DEFAULT TRUE
);

-- CU2: CATEGORIAS DE PRODUCTOS (Hombre, Mujer, Ninos)
CREATE TABLE IF NOT EXISTS CATEGORIA (
    id          SERIAL PRIMARY KEY,
    nombre      VARCHAR(50) NOT NULL,
    descripcion TEXT,
    activo      BOOLEAN DEFAULT TRUE
);

-- CU2: PRODUCTOS (con imagen y QR)
CREATE TABLE IF NOT EXISTS PRODUCTO (
    id              SERIAL PRIMARY KEY,
    categoria_id    INTEGER NOT NULL REFERENCES CATEGORIA(id),
    nombre          VARCHAR(200) NOT NULL,
    descripcion     TEXT,
    precio_unitario DECIMAL(10,2) NOT NULL CHECK (precio_unitario > 0),
    talla           VARCHAR(50),
    imagen_url      VARCHAR(500),
    qr_code         VARCHAR(100) UNIQUE,
    stock_actual    INTEGER DEFAULT 0,
    activo          BOOLEAN DEFAULT TRUE
);

-- CU3: CATALOGOS (Destacado, Nuevo, Promocion, Temporada)
CREATE TABLE IF NOT EXISTS CATALOGO (
    id          SERIAL PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    tipo        VARCHAR(30) CHECK (tipo IN ('DESTACADO','NUEVO','PROMOCION','TEMPORADA')),
    descripcion TEXT,
    activo      BOOLEAN DEFAULT TRUE
);

-- CU3: RELACION CATALOGO-PRODUCTO (M:N)
CREATE TABLE IF NOT EXISTS CATALOGO_PRODUCTO (
    id          SERIAL PRIMARY KEY,
    catalogo_id INTEGER NOT NULL REFERENCES CATALOGO(id),
    producto_id INTEGER NOT NULL REFERENCES PRODUCTO(id),
    UNIQUE(catalogo_id, producto_id)
);

-- CU3: PROMOCIONES (descuentos porcentuales)
CREATE TABLE IF NOT EXISTS PROMOCION (
    id           SERIAL PRIMARY KEY,
    nombre       VARCHAR(100) NOT NULL,
    descripcion  TEXT,
    descuento    DECIMAL(5,2) NOT NULL CHECK (descuento > 0 AND descuento <= 100),
    fecha_inicio DATE NOT NULL,
    fecha_fin    DATE NOT NULL,
    activo       BOOLEAN DEFAULT TRUE
);

-- CU3: RELACION PRODUCTO-PROMOCION (M:N)
CREATE TABLE IF NOT EXISTS PRODUCTO_PROMOCION (
    id           SERIAL PRIMARY KEY,
    producto_id  INTEGER NOT NULL REFERENCES PRODUCTO(id),
    promocion_id INTEGER NOT NULL REFERENCES PROMOCION(id),
    UNIQUE(producto_id, promocion_id)
);

-- CU4: PEDIDOS (cabecera)
CREATE TABLE IF NOT EXISTS PEDIDO (
    id          SERIAL PRIMARY KEY,
    usuario_id  INTEGER NOT NULL REFERENCES USUARIO(id),
    fecha       TIMESTAMP DEFAULT NOW(),
    estado      VARCHAR(20) DEFAULT 'PENDIENTE'
                CHECK (estado IN ('PENDIENTE','CONFIRMADO','ENVIADO','ENTREGADO')),
    direccion   VARCHAR(300) NOT NULL,
    telefono    VARCHAR(20) NOT NULL,
    referencia  TEXT,
    activo      BOOLEAN DEFAULT TRUE
);

-- CU4: DETALLE DE PEDIDOS (lineas del pedido)
CREATE TABLE IF NOT EXISTS DETALLE_PEDIDO (
    id              SERIAL PRIMARY KEY,
    pedido_id       INTEGER NOT NULL REFERENCES PEDIDO(id),
    producto_id     INTEGER NOT NULL REFERENCES PRODUCTO(id),
    cantidad        INTEGER NOT NULL CHECK (cantidad > 0),
    precio_unitario DECIMAL(10,2) NOT NULL
);

-- CU5: INVENTARIO (ingresos y salidas con tecnica de costo)
CREATE TABLE IF NOT EXISTS INVENTARIO (
    id              SERIAL PRIMARY KEY,
    producto_id     INTEGER NOT NULL REFERENCES PRODUCTO(id),
    usuario_id      INTEGER NOT NULL REFERENCES USUARIO(id),
    tipo            VARCHAR(10) NOT NULL CHECK (tipo IN ('INGRESO','SALIDA')),
    cantidad        INTEGER NOT NULL CHECK (cantidad > 0),
    costo_unitario  DECIMAL(10,2),
    tecnica         VARCHAR(20) CHECK (tecnica IN ('PEPS','UEPS','PROMEDIO')),
    fecha           TIMESTAMP DEFAULT NOW(),
    observacion     TEXT
);

-- CU6: VENTAS (confirmacion de pedidos)
CREATE TABLE IF NOT EXISTS VENTA (
    id          SERIAL PRIMARY KEY,
    pedido_id   INTEGER NOT NULL UNIQUE REFERENCES PEDIDO(id),
    usuario_id  INTEGER NOT NULL REFERENCES USUARIO(id),
    fecha       TIMESTAMP DEFAULT NOW(),
    total       DECIMAL(10,2) NOT NULL,
    activo      BOOLEAN DEFAULT TRUE
);

-- CU7: PAGOS (contado o credito)
CREATE TABLE IF NOT EXISTS PAGO (
    id          SERIAL PRIMARY KEY,
    venta_id    INTEGER NOT NULL UNIQUE REFERENCES VENTA(id),
    modalidad   VARCHAR(10) NOT NULL CHECK (modalidad IN ('CONTADO','CREDITO')),
    monto_total DECIMAL(10,2) NOT NULL,
    num_cuotas  INTEGER NOT NULL DEFAULT 1,
    fecha_pago  DATE DEFAULT CURRENT_DATE,
    activo      BOOLEAN DEFAULT TRUE
);

-- CU7: CUOTAS (para pagos a credito)
CREATE TABLE IF NOT EXISTS CUOTA (
    id                SERIAL PRIMARY KEY,
    pago_id           INTEGER NOT NULL REFERENCES PAGO(id),
    num_cuota         INTEGER NOT NULL,
    monto             DECIMAL(10,2) NOT NULL,
    fecha_vencimiento DATE NOT NULL,
    estado            VARCHAR(10) DEFAULT 'PENDIENTE'
                      CHECK (estado IN ('PENDIENTE','PAGADO')),
    fecha_pago_real   DATE,
    UNIQUE(pago_id, num_cuota)
);

-- ============================================================
-- DATOS INICIALES DE PRUEBA
-- ============================================================

-- Propietario inicial del sistema
INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol)
VALUES ('00000001', 'Admin', 'Grupo21sa', 'admin@tecnoweb.org.bo', '70000000', 'admin123', 'PROPIETARIO')
ON CONFLICT (email) DO NOTHING;

-- Categorias base
INSERT INTO CATEGORIA (nombre, descripcion)
VALUES
    ('HOMBRE',  'Ropa y accesorios para hombre'),
    ('MUJER',   'Ropa y accesorios para mujer'),
    ('NINOS',   'Ropa y accesorios para ninos')
ON CONFLICT DO NOTHING;
