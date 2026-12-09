# Pendiente

## Por decidir
- [ ] Documentar (o no) ante el tutor el cambio Click & Collect → envío a domicilio; ¿convive con recogida en tienda?
- [ ] Pago: en tienda o pasarela online (cuál).
- [ ] Transportista, cálculo de envío y seguimiento del paquete.
- [ ] ¿Cuentas de cliente o compra sin registro?

## Planificación (tras cerrar el Sprint 1, 09/12/2026)
- Sprint 1 cerrado e integrado en `main` (ver [[Seguimiento]]).
- [ ] Crear y planificar el Sprint 2 con SCRUM-16 (React) desde el backlog.
- [ ] Planificar la fase de login: SCRUM-29 y SCRUM-46, en el backlog.
- [ ] "SCRUM Sprint 0" sigue **activo** en Jira con SCRUM-1 y SCRUM-2 (Por hacer). Hay además un sprint vacío "SCRUM Sprint 1" en estado futuro. Decidir si se cierra o se borra y a dónde van esas dos tareas.
- [ ] Opcional en Jira: reformular DAO→Repository en SCRUM-47, 48 y otras aún abiertas; quitar la fecha 15/11 de E5.
- [ ] Faltan en Jira: CORS, búsqueda por texto, doc de arquitectura, admin inicial, análisis de envíos (manual o transportista, **sin decidir**), pago y alojamiento.

## Comprobaciones opcionales (Sprint 1, no son criterios de Jira)
- [ ] Ejecutar la colección de Postman en la aplicación Postman (Runner).
- [ ] Arrancar el perfil `prod` dentro de Docker y registrar el servidor `db` desde la interfaz de pgAdmin.

## Consultar con el profesor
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
