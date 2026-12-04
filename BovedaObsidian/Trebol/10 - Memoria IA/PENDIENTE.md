# Pendiente

## Por decidir
- [ ] Documentar (o no) ante el tutor el cambio Click & Collect → envío a domicilio; ¿convive con recogida en tienda?
- [ ] Pago: en tienda o pasarela online (cuál).
- [ ] Transportista, cálculo de envío y seguimiento del paquete.
- [ ] ¿Cuentas de cliente o compra sin registro?

## Propuesta de planificación en revisión (sin aplicar en Jira ni en DECISIONES)
Acordado con el autor (13/11–04/12/2026), pendiente de su autorización formal:
- Backend: Spring Boot + Spring Web + Spring Data JPA/Hibernate + PostgreSQL. Capas controller/service/repository + paquetes entity, dto, config, exception, security, util. Repository sustituye a DAO.
- Sprint 1 (ver Jira): solo backend. Prioridad: SCRUM-18 E-R → SCRUM-14 Docker → SCRUM-15 Spring Boot → SCRUM-19 SQL → SCRUM-24/25 API + Postman → documentar arquitectura. Al 04/12 **nada empezado** (solo diseño hecho).
- Autenticación (SCRUM-46, 29, 47, 67–71) y React (SCRUM-16) fuera del Sprint 1. SCRUM-1/2 al backlog y cerrar Sprint 0.
- Faltan en Jira: entidad Categoría (subtarea de 24), CORS, filtros/paginación como historia propia, doc de arquitectura, admin inicial, análisis de envíos (manual vs transportista, **sin decidir**), pago y alojamiento.
- Reformular por DAO→Repository: SCRUM-15, 19, 24, 47, 48, 56, 57, 59, 63, 65 y criterio de 25. Quitar fecha 15/11 de E5.
- Pendiente de confirmar con el profesor: fecha/contenido de la evaluación de diciembre y **si exige login**.

## Tareas
- [ ] Rellenar notas de `01 - Proyecto/` en la bóveda.
- [ ] Modelo de datos (`04 - BASE DE DATOS/`).
- [ ] Entorno Docker (`05 - INFRAESTRUCTURA/`).
- [ ] Iniciar backend Java y frontend React (`03 - DESARROLLO/`).

## Problemas conocidos
- El archivo Figma se titula "Trebol · Mockups Click & Collect" pero se describe como envío a domicilio.
- `README.md` cita `02 - DISEÑO/`; la carpeta real es `02 - DISENIO/`.
- La raíz del proyecto no es repositorio Git (solo el prototipo histórico tiene `.git`). Se sincroniza con el repo general de 2º DAM. Trabajar en otro PC: `09 - RECURSOS/Configurar otro ordenador.md`.
