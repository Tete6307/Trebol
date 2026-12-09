# Decisiones

> Decisión — motivo — fuente. Lo no resuelto va en [[PENDIENTE]].

- **Stock web separado del ERP** — el dueño quiere controlar lo que hay en la web — propuesta (PDF).
- **Stack Java + PostgreSQL + Docker + React** — propuesto en la entrega 2 — propuesta (PDF).
- **Tienda pública + panel admin** — propuesta y Figma.
- **Envío a domicilio como enfoque de trabajo actual** — indicado por el autor el 2026-11-13; coincide con `README.md` y `02 - DISENIO/Figma.md`. Sustituye al Click & Collect de la propuesta (reserva online, recogida y pago en tienda). ⚠️ No consta aprobación académica del cambio ni su motivo.
- **Prototipo HTML Click & Collect = solo histórico** — no define el flujo vigente — `README.md`, `Figma.md`.
- **No implementar transportista, cálculo de envío, pasarela de pago ni seguimiento sin especificarlos** — `README.md`.
- **FashionStore (`08 - …/03 - Scrum y planificacion/`) es un ejercicio de grupo ajeno a Trebol** — contenido del PDF.
- **Backend con Spring Boot + Spring Web MVC + Spring Data JPA/Hibernate + PostgreSQL, por capas controller/service/repository (Repository sustituye a DAO)** — planificación acordada con el autor y confirmada en el encargo del Sprint 1 (09/12/2026) — `MANUAL_PROFESOR.md`.
- **Sin login ni autenticación en el Sprint 1** — el profesor confirmó que no es necesario — encargo del autor, 09/12/2026.
- **Versiones: Java 21 (destino), Spring Boot 4.1.3, PostgreSQL 17 en Docker, Maven Wrapper 3.9.16** — últimas estables disponibles en diciembre de 2026; JDK 21 es el previsto en `09 - RECURSOS/Configurar otro ordenador.md` — sprint-1.
- **El esquema lo crean los scripts SQL; Hibernate solo valida (`ddl-auto: validate`)** — una única fuente del esquema (SCRUM-19), que PostgreSQL ejecuta al crear el contenedor — sprint-1.
- **Un único repositorio GitHub (`Tete6307/Trebol`) para frontend y backend; no habrá repos separados (SCRUM-13)** — decisión definitiva del autor al cerrar el Sprint 1 — 09/12/2026.
- **Stock por producto, tallas en `producto_talla` sin stock propio** — SCRUM-18 pide el stock como campo del producto — `MODELO_ER.md`.
- **El total del pedido no se guarda (se calcula); `linea_pedido.precio_unitario` guarda el precio de la compra** — 3FN — `MODELO_ER.md`.
- **Pruebas de integración con PostgreSQL embebido (zonky) en lugar de Testcontainers** — no requieren Docker y prueban los scripts reales — sprint-1.
- **Los scripts SQL se copian dentro de una imagen `trebol-db` (basada en `postgres:17-alpine`) en vez de montarse como carpeta** — Docker Desktop no comparte unidades extraíbles (el proyecto está en un USB FAT32) y la carpeta aparecía vacía — prueba de Docker del 09/12.
- **Nombre de categoría único sin distinguir mayúsculas también en la BD (índice único `uk_categoria_nombre` sobre `LOWER(nombre)`, en lugar de `UNIQUE (nombre)`)** — la API ya aplicaba esa regla y la BD no la garantizaba — revisión previa a la fusión, 09/12.
- **Ramas: `main` como referencia y una rama por sprint integrada mediante Pull Request (en lugar de `develop`/`feature/*`)** — así se hizo el Sprint 1 (PR #1) — cierre del Sprint 1, 09/12/2026.
- **SCRUM-16 (React) pasa al Sprint 2; SCRUM-29 y SCRUM-46 (login) quedan en el backlog para una fase posterior** — decisión del autor al cerrar el Sprint 1 — 09/12/2026.
