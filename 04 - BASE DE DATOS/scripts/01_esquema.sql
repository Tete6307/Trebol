-- =====================================================================
-- Trebol · Esquema de base de datos (PostgreSQL 16)
-- Sprint 1 · SCRUM-18 (modelo E-R) y SCRUM-19 (scripts SQL)
--
-- Se ejecuta automáticamente al crear el contenedor de PostgreSQL
-- (carpeta montada en /docker-entrypoint-initdb.d) y en las pruebas
-- automáticas del backend. Pensado para una base de datos vacía.
-- =====================================================================

-- ---------------------------------------------------------------------
-- Catálogo
-- ---------------------------------------------------------------------
CREATE TABLE categoria (
    id           BIGSERIAL     PRIMARY KEY,
    nombre       VARCHAR(80)   NOT NULL,
    descripcion  VARCHAR(255)
);

-- Nombre único sin distinguir mayúsculas ("Ropa" = "ROPA"), la misma regla que aplica la API.
-- Sustituye a un UNIQUE (nombre), que sí distinguía mayúsculas.
CREATE UNIQUE INDEX uk_categoria_nombre ON categoria (LOWER(nombre));

-- El stock es propio de la tienda web: no tiene relación con el ERP de la caja.
CREATE TABLE producto (
    id            BIGSERIAL      PRIMARY KEY,
    nombre        VARCHAR(150)   NOT NULL,
    descripcion   VARCHAR(1000),
    precio        NUMERIC(10, 2) NOT NULL,
    stock         INTEGER        NOT NULL DEFAULT 0,
    categoria_id  BIGINT         NOT NULL,
    fecha_alta    TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_producto_categoria FOREIGN KEY (categoria_id)
        REFERENCES categoria (id) ON DELETE RESTRICT,
    CONSTRAINT ck_producto_precio CHECK (precio >= 0),
    CONSTRAINT ck_producto_stock  CHECK (stock >= 0)
);

CREATE INDEX ix_producto_categoria ON producto (categoria_id);

-- Tallas disponibles de cada producto (atributo multivaluado -> tabla propia, 1FN).
CREATE TABLE producto_talla (
    producto_id  BIGINT       NOT NULL,
    talla        VARCHAR(10)  NOT NULL,
    CONSTRAINT pk_producto_talla PRIMARY KEY (producto_id, talla),
    CONSTRAINT fk_producto_talla_producto FOREIGN KEY (producto_id)
        REFERENCES producto (id) ON DELETE CASCADE
);

CREATE TABLE imagen_producto (
    id           BIGSERIAL     PRIMARY KEY,
    producto_id  BIGINT        NOT NULL,
    url          VARCHAR(500)  NOT NULL,
    orden        INTEGER       NOT NULL DEFAULT 0,
    CONSTRAINT fk_imagen_producto FOREIGN KEY (producto_id)
        REFERENCES producto (id) ON DELETE CASCADE,
    CONSTRAINT ck_imagen_orden CHECK (orden >= 0)
);

CREATE INDEX ix_imagen_producto ON imagen_producto (producto_id);

-- ---------------------------------------------------------------------
-- Clientes y pedidos (solo modelo de datos en el Sprint 1; sin API todavía)
-- ---------------------------------------------------------------------
CREATE TABLE cliente (
    id         BIGSERIAL     PRIMARY KEY,
    nombre     VARCHAR(100)  NOT NULL,
    apellidos  VARCHAR(150),
    email      VARCHAR(150)  NOT NULL,
    telefono   VARCHAR(20),
    CONSTRAINT uk_cliente_email UNIQUE (email)
);

CREATE TABLE direccion_envio (
    id             BIGSERIAL     PRIMARY KEY,
    cliente_id     BIGINT        NOT NULL,
    direccion      VARCHAR(200)  NOT NULL,
    codigo_postal  VARCHAR(10)   NOT NULL,
    localidad      VARCHAR(100)  NOT NULL,
    provincia      VARCHAR(100)  NOT NULL,
    CONSTRAINT fk_direccion_cliente FOREIGN KEY (cliente_id)
        REFERENCES cliente (id) ON DELETE CASCADE
);

CREATE INDEX ix_direccion_cliente ON direccion_envio (cliente_id);

-- Estados provisionales: la lista definitiva está pendiente de confirmar.
CREATE TABLE pedido (
    id                  BIGSERIAL    PRIMARY KEY,
    cliente_id          BIGINT       NOT NULL,
    direccion_envio_id  BIGINT       NOT NULL,
    fecha               TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado              VARCHAR(20)  NOT NULL DEFAULT 'PENDIENTE',
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (cliente_id)
        REFERENCES cliente (id) ON DELETE RESTRICT,
    CONSTRAINT fk_pedido_direccion FOREIGN KEY (direccion_envio_id)
        REFERENCES direccion_envio (id) ON DELETE RESTRICT,
    CONSTRAINT ck_pedido_estado CHECK (estado IN
        ('PENDIENTE', 'EN_PREPARACION', 'ENVIADO', 'ENTREGADO', 'CANCELADO'))
);

CREATE INDEX ix_pedido_cliente ON pedido (cliente_id);
CREATE INDEX ix_pedido_estado  ON pedido (estado);

-- precio_unitario guarda el precio en el momento de la compra (dato histórico,
-- no derivable del precio actual del producto).
CREATE TABLE linea_pedido (
    id               BIGSERIAL      PRIMARY KEY,
    pedido_id        BIGINT         NOT NULL,
    producto_id      BIGINT         NOT NULL,
    talla            VARCHAR(10),
    cantidad         INTEGER        NOT NULL,
    precio_unitario  NUMERIC(10, 2) NOT NULL,
    CONSTRAINT fk_linea_pedido FOREIGN KEY (pedido_id)
        REFERENCES pedido (id) ON DELETE CASCADE,
    CONSTRAINT fk_linea_producto FOREIGN KEY (producto_id)
        REFERENCES producto (id) ON DELETE RESTRICT,
    CONSTRAINT ck_linea_cantidad CHECK (cantidad > 0),
    CONSTRAINT ck_linea_precio   CHECK (precio_unitario >= 0)
);

CREATE INDEX ix_linea_pedido   ON linea_pedido (pedido_id);
CREATE INDEX ix_linea_producto ON linea_pedido (producto_id);

-- ---------------------------------------------------------------------
-- Administración (sin login en el Sprint 1; la tabla queda preparada)
-- ---------------------------------------------------------------------
CREATE TABLE usuario_admin (
    id             BIGSERIAL     PRIMARY KEY,
    usuario        VARCHAR(50)   NOT NULL,
    password_hash  VARCHAR(255)  NOT NULL,
    nombre         VARCHAR(100),
    activo         BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_usuario_admin_usuario UNIQUE (usuario)
);
