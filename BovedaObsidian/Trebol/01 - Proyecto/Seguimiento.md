# Seguimiento

Tareas, hitos, decisiones y estado del trabajo.

## Sprint 1 · Cimientos — cerrado

- **Fechas (Jira)**: del 12/11/2026 al 09/12/2026. Se cerró en Jira el 09/12/2026.
- **Integración**: rama `sprint-1` → `main` con el [PR #1](https://github.com/Tete6307/Trebol/pull/1). Commit de fusión `523c7f3`, cuyo segundo padre es el commit revisado `bbac343`. La rama `sprint-1` se eliminó tras comprobar que estaba integrada. `main` es la rama de referencia.
- **Objetivo del sprint**: entorno, base de datos, API base (categorías y productos) y diseño adaptado al envío. El objetivo de Jira incluía también la autenticación de administrador, pero el profesor la sacó del sprint (ver [[DECISIONES]]).

### Completado (Finalizado en Jira)
| Tarea | Resultado |
|---|---|
| SCRUM-13 | Un único repositorio GitHub; `main` y una rama por sprint con Pull Request |
| SCRUM-14 | Docker Compose: PostgreSQL 17 con volumen persistente, backend y pgAdmin opcional |
| SCRUM-15 (56–59) | Backend Spring Boot por capas, conexión con PostgreSQL del contenedor y `GET /health` |
| SCRUM-17, 20, 21 | Diseño en Figma: mockups y flujo de compra con envío |
| SCRUM-18 (60–62) | Modelo E-R de 9 tablas en 3FN (`04 - BASE DE DATOS/MODELO_ER.md`) |
| SCRUM-19 | Scripts SQL de esquema y datos de ejemplo |
| SCRUM-23 | `.env` y perfiles `dev`/`prod` |
| SCRUM-24 | API REST de categorías (nombre único sin distinguir mayúsculas, también en la BD) |
| SCRUM-25 (63–66) | API REST de productos: CRUD, stock manual nunca negativo, filtros, paginación y colección de Postman |
| SCRUM-28 | Validación y errores JSON con su código HTTP |

Pruebas y resultados: [[Pruebas]]. Detalle técnico: [[Desarrollo]] y `01 - DOCUMENTACION/MANUAL_PROFESOR.md`.

### Sacado del sprint, en el backlog (Por hacer, sin sprint)
- **SCRUM-16** (frontend React): se hará en el **Sprint 2**, que aún no está creado.
- **SCRUM-29** (pantalla de login) y **SCRUM-46** (JWT y roles): pendientes para la fase en que se planifique el login.

Pendientes y dudas abiertas: [[PENDIENTE]].
