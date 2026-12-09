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

## Estado: Sprint 1 finalizado (09/12/2026)

El Sprint 1 ("Cimientos") está **cerrado en Jira** y su trabajo está integrado en `main`, la rama de referencia, mediante el [Pull Request #1](https://github.com/Tete6307/Trebol/pull/1) (commit de fusión `523c7f3`).

- **Hecho**: modelo de datos (9 tablas en 3FN), scripts SQL, Docker Compose (PostgreSQL 17, backend y pgAdmin opcional), variables de entorno y perfiles `dev`/`prod`, y backend Spring Boot con `GET /health` y API REST de categorías y productos (stock manual, filtros, paginación y errores en JSON).
- **Pruebas**: 23 pruebas automáticas, colección de Postman (21 peticiones) y comprobación completa en Docker Desktop. El detalle está en el manual.
- **Siguiente**: frontend React (SCRUM-16) en el Sprint 2. El login (SCRUM-29, SCRUM-46) queda en el backlog para una fase posterior.

Instalación, uso y comprobación: [`01 - DOCUMENTACION/MANUAL_PROFESOR.md`](01%20-%20DOCUMENTACION/MANUAL_PROFESOR.md). Proyecto en un **único repositorio** (frontend y backend juntos).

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
