# Trebol

Proyecto de tienda online y gestión administrativa de pedidos con envío a domicilio.

## Alcance funcional visible en el diseño actual

### Tienda online
- Catálogo y navegación por categorías.
- Búsqueda de productos.
- Carrito de compra y resumen de importes.
- Recogida de datos de contacto y dirección de envío.
- Confirmación del pedido.

### Administración
- Acceso al sistema.
- Panel resumen.
- Gestión de pedidos y sus estados.
- Gestión de productos y control de stock.

## Sprint 1 (rama `sprint-1`)

Backend Spring Boot con PostgreSQL y Docker: modelo de datos, API de categorías y productos, y pruebas. Instalación, uso y comprobación en [`01 - DOCUMENTACION/MANUAL_PROFESOR.md`](01%20-%20DOCUMENTACION/MANUAL_PROFESOR.md).

## Estructura del proyecto

- `01 - DOCUMENTACION/`: documentación general.
- `02 - DISENIO/`: referencias de diseño y enlace a Figma.
- `03 - DESARROLLO/backend/`: backend Spring Boot (el frontend aún no existe).
- `04 - BASE DE DATOS/`: modelo E-R (`MODELO_ER.md`) y scripts SQL (`scripts/`).
- `05 - INFRAESTRUCTURA/`: Docker Compose y plantilla de variables de entorno (`.env.example`).
- `06 - PRUEBAS/postman/`: colección de Postman (las pruebas automáticas están en `03 - DESARROLLO/backend/src/test/`).
- `07 - HISTORICO/`: prototipos y material de etapas anteriores.
- `08 - ENTREGAS ACADEMICAS/`: entregas organizadas por bloque.
- `09 - RECURSOS/`: recursos auxiliares.
- `BovedaObsidian/`: documentación viva del proyecto.

## Histórico Click & Collect

El prototipo anterior se conserva en `07 - HISTORICO/Prototipo web antiguo/index.html`. Es una referencia histórica y no define el flujo vigente.

## Pendiente de concretar

El diseño visual no determina por sí solo la empresa transportista, las reglas definitivas de cálculo de envío, la pasarela de pago ni el seguimiento externo del paquete. Estos aspectos deben especificarse antes de implementarlos.
