# Pendiente

## Por decidir
- [ ] Documentar (o no) ante el tutor el cambio Click & Collect → envío a domicilio; ¿convive con recogida en tienda?
- [ ] Pago: en tienda o pasarela online (cuál).
- [ ] Transportista, cálculo de envío y seguimiento del paquete.
- [ ] ¿Cuentas de cliente o compra sin registro?

## Planificación (estado tras el Sprint 1, 09/12/2026)
- Aplicado: stack y capas del backend, y Sprint 1 sin login ni React (ver [[DECISIONES]]).
- Sin aplicar en Jira (no se cambia el alcance sin el autor): pasar SCRUM-1/2 al backlog y cerrar el Sprint 0 (sigue activo); reformular DAO→Repository en SCRUM-15, 19, 24, 47, 48, 56, 57, 59, 63, 65 y el criterio de 25; quitar la fecha 15/11 de E5.
- Faltan en Jira: CORS, búsqueda por texto, doc de arquitectura, admin inicial, análisis de envíos (manual o transportista, **sin decidir**), pago y alojamiento.
- SCRUM-16 (React), SCRUM-29 y SCRUM-46 (login) siguen en el Sprint 1 de Jira, pero no se han hecho por decisión del profesor: el autor debe moverlos antes de cerrar el sprint.
- SCRUM-13 pedía repos separados backend/frontend y ramas `develop`/`feature/*`; existe un único repo con `main` y `sprint-1`. ¿Se acepta así?
- El Sprint 1 terminaba el 09/12: **cerrarlo lo decide el autor** tras revisarlo con el profesor.

## Por comprobar (Sprint 1)
- [x] Probar Docker (09/12): todo OK, ver apartado 9 de `MANUAL_PROFESOR.md`. SCRUM-14, 23, 58 y 15 pasados a Finalizado el 09/12, con comentario de cierre.
- [ ] Ejecutar la colección de Postman en la aplicación Postman (Runner).
- [ ] Opcional: arrancar el perfil `prod` dentro de Docker y registrar el servidor `db` desde la interfaz de pgAdmin.
- [x] Arrancar con el perfil `prod` (09/12, también con `mvnw.cmd spring-boot:run`).
- [x] Rama `sprint-1` subida (09/12/2026). El remoto usa `https://Tete6307@github.com/...` para que Git use la cuenta Tete6307.
- [x] Pull Request `sprint-1` → `main` abierto, sin fusionar: https://github.com/Tete6307/Trebol/pull/1 — pendiente de revisión del profesor.

## Consultar con el profesor
- [ ] ¿Se acepta un único repositorio (SCRUM-13 pedía repos separados backend/frontend y ramas `develop`/`feature/*`)?
- [ ] ¿SCRUM-16, 29 y 46 pasan al siguiente sprint o al backlog antes de cerrar el Sprint 1?
- [ ] ¿Basta con la colección de Postman en el repo o hay que entregar capturas o una exportación del Runner?
- [ ] Envío a domicilio frente a Click & Collect: sin aprobación académica documentada.

## Decisiones de modelo provisionales
- [ ] Lista definitiva de estados de pedido (ahora PENDIENTE, EN_PREPARACION, ENVIADO, ENTREGADO, CANCELADO).
- [ ] ¿Stock por talla? Ahora el stock es por producto.

## Tareas
- [ ] Rellenar notas de `01 - Proyecto/` en la bóveda (hechas Arquitectura, Desarrollo y Pruebas).
- [x] Modelo de datos (`04 - BASE DE DATOS/`).
- [x] Entorno Docker (`05 - INFRAESTRUCTURA/`), probado el 09/12.
- [x] Iniciar backend Java (`03 - DESARROLLO/backend`).
- [ ] Iniciar frontend React (`03 - DESARROLLO/frontend`).
- [ ] API de pedidos: comprobar que la dirección de envío pertenece al cliente del pedido (el esquema no lo impide; ver `04 - BASE DE DATOS/MODELO_ER.md`).

## Problemas conocidos
- El archivo Figma se titula "Trebol · Mockups Click & Collect" pero se describe como envío a domicilio.
- Repo propio: https://github.com/Tete6307/Trebol (privado). Trabajar en otro PC: `09 - RECURSOS/Configurar otro ordenador.md`.
