# Estado actual

> Revisado: 2026-12-09. ✅ implementado · 🧪 probado · 🔧 en desarrollo · ⏳ pendiente · 📐 solo diseño.

Sprint 1 ("Cimientos", Jira, 12/11–09/12/2026) desarrollado en la rama `sprint-1`, en revisión en el [PR #1](https://github.com/Tete6307/Trebol/pull/1) (sin fusionar con `main`). Hay backend; el frontend sigue vacío. En Jira (09/12) están en Finalizado todas las tareas desarrolladas; quedan SCRUM-13 (pendiente de decisión) y SCRUM-16, 29 y 46 (no desarrolladas). Detalle: `01 - DOCUMENTACION/MANUAL_PROFESOR.md`.

| Elemento | Estado |
|---|---|
| Modelo E-R, 9 tablas en 3FN (SCRUM-18) | ✅ `04 - BASE DE DATOS/MODELO_ER.md` |
| Scripts SQL de esquema y datos de ejemplo (SCRUM-19) | ✅🧪 se ejecutan sin errores (PostgreSQL 14 embebido y PostgreSQL 17 en Docker) |
| Docker Compose: PostgreSQL 17, backend y pgAdmin (SCRUM-14) | ✅🧪 probado con Docker Desktop 4.102 el 09/12 (scripts dentro de la imagen `trebol-db`, persistencia OK) |
| `.env` y perfiles `dev`/`prod` (SCRUM-23) | ✅🧪 los dos perfiles arrancados · `.env` usado por Docker Compose |
| Backend Spring Boot por capas, conexión y `/health` (SCRUM-15) | ✅🧪 (jar, `mvnw.cmd spring-boot:run` y contenedor Docker) |
| API de categorías (SCRUM-24) y productos con stock manual, filtros y paginación (SCRUM-25) | ✅🧪 23 pruebas automáticas |
| Validación y errores JSON (SCRUM-28) | ✅🧪 |
| Colección de Postman (SCRUM-66) | ✅🧪 21/21 códigos HTTP (los scripts JS no se ejecutaron en Postman) |
| Entidades JPA de cliente, dirección, pedido, línea y admin | ✅ solo el mapeo, sin API |
| Login/JWT (SCRUM-29, 46), React (SCRUM-16) | ⏳ fuera del Sprint 1 por decisión del profesor/autor |
| Tienda y admin en Figma | 📐 |
| Prototipo HTML Click & Collect | Histórico, estático |
| Entregas académicas 1 y 2 | Hechas |
