# Modelo entidad-relación · Trebol

Sprint 1 · SCRUM-18 (subtareas SCRUM-60, 61 y 62). El esquema físico está en [`scripts/01_esquema.sql`](scripts/01_esquema.sql) y los datos de ejemplo en [`scripts/02_datos_ejemplo.sql`](scripts/02_datos_ejemplo.sql).

## Diagrama E-R

El diagrama usa notación *crow's foot* (pata de gallo) en Mermaid; GitHub y Obsidian lo dibujan directamente.

```mermaid
erDiagram
    CATEGORIA ||--o{ PRODUCTO : "agrupa"
    PRODUCTO ||--o{ PRODUCTO_TALLA : "se ofrece en"
    PRODUCTO ||--o{ IMAGEN_PRODUCTO : "tiene"
    CLIENTE ||--o{ DIRECCION_ENVIO : "registra"
    CLIENTE ||--o{ PEDIDO : "realiza"
    DIRECCION_ENVIO ||--o{ PEDIDO : "es destino de"
    PEDIDO ||--|{ LINEA_PEDIDO : "contiene"
    PRODUCTO ||--o{ LINEA_PEDIDO : "aparece en"

    CATEGORIA {
        bigint id PK
        varchar nombre UK
        varchar descripcion
    }
    PRODUCTO {
        bigint id PK
        varchar nombre
        varchar descripcion
        numeric precio "precio >= 0"
        int stock "stock >= 0, stock web propio"
        bigint categoria_id FK
        timestamp fecha_alta
    }
    PRODUCTO_TALLA {
        bigint producto_id PK, FK
        varchar talla PK
    }
    IMAGEN_PRODUCTO {
        bigint id PK
        bigint producto_id FK
        varchar url
        int orden
    }
    CLIENTE {
        bigint id PK
        varchar nombre
        varchar apellidos
        varchar email UK
        varchar telefono
    }
    DIRECCION_ENVIO {
        bigint id PK
        bigint cliente_id FK
        varchar direccion
        varchar codigo_postal
        varchar localidad
        varchar provincia
    }
    PEDIDO {
        bigint id PK
        bigint cliente_id FK
        bigint direccion_envio_id FK
        timestamp fecha
        varchar estado
    }
    LINEA_PEDIDO {
        bigint id PK
        bigint pedido_id FK
        bigint producto_id FK
        varchar talla
        int cantidad "cantidad > 0"
        numeric precio_unitario
    }
    USUARIO_ADMIN {
        bigint id PK
        varchar usuario UK
        varchar password_hash
        varchar nombre
        boolean activo
    }
```

## Entidades y cardinalidades

| Relación | Cardinalidad | Regla de borrado |
|---|---|---|
| Categoría – Producto | 1 : N (un producto pertenece a una sola categoría) | `RESTRICT`: no se borra una categoría con productos |
| Producto – Talla | 1 : N | `CASCADE` |
| Producto – Imagen | 1 : N | `CASCADE` |
| Cliente – Dirección de envío | 1 : N | `CASCADE` |
| Cliente – Pedido | 1 : N | `RESTRICT` |
| Dirección de envío – Pedido | 1 : N (cada pedido va a una dirección) | `RESTRICT` |
| Pedido – Línea de pedido | 1 : N (al menos una línea por pedido) | `CASCADE` |
| Producto – Línea de pedido | 1 : N | `RESTRICT`: no se borra un producto ya vendido |

`USUARIO_ADMIN` no se relaciona con el resto: solo sirve para el acceso al panel (el login no se implementa en el Sprint 1).

## Paso a modelo relacional y normalización (3FN)

- **1FN**: todos los atributos son atómicos. Las tallas, que son un atributo multivaluado del producto, van en la tabla `producto_talla`; las imágenes, en `imagen_producto`.
- **2FN**: la única clave compuesta es la de `producto_talla` (`producto_id`, `talla`), que no tiene más atributos. El resto de tablas usan clave subrogada simple.
- **3FN**: no hay dependencias transitivas. Los datos de la categoría solo están en `categoria`, los del cliente solo en `cliente` y la dirección solo en `direccion_envio`. El total del pedido **no se guarda**: se calcula a partir de sus líneas.
- `linea_pedido.precio_unitario` no es redundante: guarda el precio en el momento de la compra, que puede cambiar después en `producto.precio`.

## Reglas de negocio reflejadas en el esquema

- **Stock web independiente del ERP**: `producto.stock` es un campo propio y no hay ninguna tabla ni clave relacionada con el software de caja. La restricción `ck_producto_stock` impide que sea negativo.
- Precios con `NUMERIC(10,2)` y siempre `>= 0`.
- Nombre de categoría único **sin distinguir mayúsculas** (índice único `uk_categoria_nombre` sobre `LOWER(nombre)`), la misma regla que aplica la API. Email de cliente único.

## Puntos provisionales

Están pendientes de decisión (ver `PENDIENTE.md` de la bóveda) y no condicionan el Sprint 1:
- Los estados de pedido (`PENDIENTE`, `EN_PREPARACION`, `ENVIADO`, `ENTREGADO`, `CANCELADO`) son provisionales.
- Si hará falta un stock por talla. Ahora el stock es por producto, como indica SCRUM-18.
- Si habrá cuentas de cliente o compra sin registro. La tabla `cliente` sirve para ambos casos porque no guarda credenciales.
- Los gastos de envío, el pago y el transportista no se modelan porque no están decididos.

## Regla pendiente para la API de pedidos

`pedido` guarda `cliente_id` y `direccion_envio_id` por separado, y el esquema **no impide** que la dirección pertenezca a otro cliente. Cuando se implemente la API de pedidos, el servicio deberá comprobar que `direccion_envio.cliente_id` coincide con el `cliente_id` del pedido y rechazar el pedido en caso contrario. Opcionalmente, también podrá reforzarse en la base de datos con una clave foránea compuesta `(direccion_envio_id, cliente_id)`. En el Sprint 1 no se modifica el esquema de pedidos.
