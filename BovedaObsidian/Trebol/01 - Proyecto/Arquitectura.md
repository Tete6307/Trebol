# Arquitectura

Arquitectura técnica y decisiones de diseño del sistema. Estado real tras el Sprint 1 (backend; aún no hay frontend).

## Vista general
```
[Cliente HTTP / Postman / (futuro React)] → API REST Spring Boot (:8080) → PostgreSQL 17 (:5432)
                                             contenedor trebol-backend        contenedor trebol-db
```
- Entorno Docker: `05 - INFRAESTRUCTURA/docker-compose.yml` (servicios `db`, `backend` y `pgadmin` opcional).
- Credenciales en `.env` (plantilla `.env.example`). Perfiles Spring `dev` y `prod`.

## Backend (`03 - DESARROLLO/backend`)
- Java 21, Spring Boot 4.1.3 (Web MVC, Data JPA/Hibernate 7, Validation) y Maven Wrapper.
- Capas: `controller` → `service` → `repository` (Spring Data JPA, **sin DAO**) → BD. Paquetes `entity`, `dto` y `exception`. No hacen falta `config` ni `util`.
- El esquema lo crean los scripts SQL. Hibernate solo lo valida (`ddl-auto: validate`).
- Errores en un formato JSON común (`GlobalExceptionHandler`).

## Datos
Modelo E-R y normalización: `04 - BASE DE DATOS/MODELO_ER.md`. Stock web propio en `producto.stock`, sin relación con el ERP.

Detalle de uso y comprobación: `01 - DOCUMENTACION/MANUAL_PROFESOR.md`. Decisiones: [[DECISIONES]].
