# Pruebas

Casos de prueba, resultados e incidencias.

## Sprint 1 (09/12/2026)
| Prueba | Dónde | Resultado |
|---|---|---|
| 22 pruebas de integración (esquema, `/health`, categorías, productos, errores) con PostgreSQL embebido | `03 - DESARROLLO/backend/src/test` (`mvnw test`) | ✅ 22/22 |
| Arranque del jar con el perfil `dev` contra PostgreSQL con los scripts | Manual | ✅ `/health` OK |
| Colección de Postman (21 peticiones) | `06 - PRUEBAS/postman/` | ✅ 21/21 códigos HTTP (se lanzaron las peticiones; los scripts JS de Postman no se ejecutaron) |
| `docker compose up` | — | ⏳ no comprobado: el equipo de desarrollo no tiene Docker |

Incidencias: en el sandbox de Claude, Tomcat no pudo abrir su *socket* interno. La prueba manual se repitió fuera del sandbox y funcionó. No afecta al proyecto.
