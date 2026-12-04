# Contexto

> General y estable. Estado → [[ESTADO_ACTUAL]] · Decisiones → [[DECISIONES]] · Pendiente → [[PENDIENTE]].

**Trebol**: proyecto integrado de 2º CFGS DAM (IES Belén). Plataforma web para una tienda física real (negocio familiar). Fuente: propuesta en PDF (ver [[INDICE]]).

## Negocio (fuente: estudio del entorno, entrega 1)
- Comercio minorista B2C de textil y hogar (ropa, zapatos, pijamas, sábanas) en Rute (Subbética, Córdoba); clientela de pueblos cercanos.
- La caja usa **Software DELSOL**; Trebol debe ser totalmente independiente de él (sin integración).
- Ventajas buscadas: canal propio sin comisiones de terceros, probar productos/marcas nuevas en la web antes de comprar stock.

## Objetivo
Vender por internet con un **stock web independiente del ERP** de la caja: el dueño decide qué cantidad va a la web.

## Enfoque de trabajo actual
Tienda online con **envío a domicilio** (la propuesta original era Click & Collect; ver [[DECISIONES]]).

## Alcance
- **Tienda pública** (responsive, móvil): catálogo por categorías, búsqueda, carrito, datos y dirección de envío, confirmación de pedido.
- **Administración**: acceso, panel resumen, pedidos y estados, productos (fotos, precio, categoría) y stock web.
  - Alta de producto **rápida desde móvil/tablet**: hacer foto, nombre y precio, y subir del tirón.
  - Interfaz con **botones grandes** y pocos toques (criterio ergonómico del estudio del entorno).

## Tecnologías propuestas
Java (backend), PostgreSQL, Docker, React + HTML/CSS/JS, Git/GitHub, Trello, Jira (seguimiento con el tutor), IntelliJ IDEA, VS Code.
