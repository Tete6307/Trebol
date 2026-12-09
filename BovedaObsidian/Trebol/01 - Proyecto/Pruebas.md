# Pruebas

Casos de prueba, resultados e incidencias.

## Sprint 1 (09/12/2026, integrado en `main` con el commit `523c7f3`)
| Prueba | Dónde | Resultado |
|---|---|---|
| 23 pruebas de integración (esquema, `/health`, unicidad de categoría, categorías, productos, errores) con PostgreSQL embebido | `03 - DESARROLLO/backend/src/test` (`mvnw test`) | ✅ 23/23 |
| Arranque del jar con el perfil `dev` contra PostgreSQL con los scripts | Manual | ✅ `/health` OK |
| Colección de Postman (21 peticiones) | `06 - PRUEBAS/postman/` | ✅ 21/21 códigos HTTP (se lanzaron las peticiones; los scripts JS de Postman no se ejecutaron) |
| Perfil `prod` y `mvnw.cmd spring-boot:run` (ruta con espacios) | Manual | ✅ `/health` OK |
| `docker compose up` (Docker Desktop 4.102, PostgreSQL 17.12) | Lista de comprobación del apartado 6 del manual y colección Postman | ✅ 09/12: contenedores *healthy*, 9 tablas, `/health` OK, persistencia, Postman 21/21 |

Incidencias: en el sandbox de Claude, Tomcat no pudo abrir su *socket* interno. La prueba manual se repitió fuera del sandbox y funcionó. No afecta al proyecto.
