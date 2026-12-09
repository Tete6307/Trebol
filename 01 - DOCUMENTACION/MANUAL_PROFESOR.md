# Manual para el profesor · Sprint 1 de Trebol

> Proyecto integrado de 2.º DAM · Rama `sprint-1` · Diciembre de 2026
> Este manual explica qué se ha hecho en el Sprint 1, cómo ponerlo en marcha y cómo comprobarlo. Todo lo que aparece aquí corresponde a código y configuración que existen en la rama.

---

## 1. Introducción

### Qué se ha hecho
El Sprint 1 de Jira (**"Sprint 1 · Cimientos"**) construye la base técnica de la tienda online: el modelo de datos, la base de datos PostgreSQL, el entorno Docker y una API REST en Java con Spring Boot para gestionar **categorías** y **productos con stock web propio**.

### Objetivos conseguidos
| Tarea Jira | Contenido | Resultado |
|---|---|---|
| SCRUM-18 | Modelo entidad-relación (subtareas 60, 61, 62) | Diagrama E-R con cardinalidades, paso a tablas y justificación de 3FN |
| SCRUM-19 | Scripts SQL de tablas y datos de ejemplo | 2 scripts, comprobados sobre una base vacía |
| SCRUM-14 | Docker Compose con PostgreSQL | `docker-compose.yml` con PostgreSQL, backend y pgAdmin (opcional) |
| SCRUM-15 | Backend Java por capas (subtareas 56–59) | Proyecto Spring Boot con conexión a PostgreSQL y `GET /health` |
| SCRUM-23 | Variables de entorno y perfiles dev/prod | `.env` y perfiles `dev` y `prod` |
| SCRUM-24 | API REST de categorías (CRUD) | 5 endpoints con validación de nombre único |
| SCRUM-25 | API REST de productos (subtareas 63–66) | CRUD, filtros, paginación y cambio de stock (nunca negativo) |
| SCRUM-28 | Validación y gestión de errores | Errores en JSON con su código HTTP |

### Qué queda fuera de este sprint
Por indicación del profesor, en este sprint **no hay login ni autenticación** (SCRUM-29 y SCRUM-46) ni frontend React (SCRUM-16). Tampoco se implementan pedidos, pagos, transportistas ni envíos: esas tablas existen en el modelo, pero todavía no tienen API.

---

## 2. Herramientas utilizadas

| Herramienta | Versión | Para qué |
|---|---|---|
| Java (JDK) | 21 o superior (compilado para Java 21; probado con JDK 25) | Lenguaje del backend |
| Spring Boot | 4.1.3 (Spring Framework 7, Spring Web MVC, Spring Data JPA, Bean Validation) | Framework del backend |
| Hibernate | 7.4 | ORM (mapea las tablas a clases Java) |
| PostgreSQL | 17 (imagen Docker `postgres:17-alpine`) | Base de datos |
| Maven | 3.9.16, mediante *Maven Wrapper* (`mvnw`) | Compilación y dependencias (no hace falta instalarlo) |
| Docker / Docker Compose | Docker Desktop actual | Contenedores de base de datos y backend |
| pgAdmin 4 | Imagen `dpage/pgadmin4` (opcional) | Ver la base de datos desde el navegador |
| Postman | Cualquier versión reciente | Probar la API (colección incluida) |
| JUnit 6 + Spring Test + `embedded-postgres` 2.2.3 | — | Pruebas automáticas con un PostgreSQL real embebido |
| Git / GitHub, Jira | — | Control de versiones y seguimiento del sprint |

---

## 3. Instalación y configuración

### 3.1. Requisitos
1. **Docker Desktop**, para levantar todo con contenedores (opción recomendada).
2. **JDK 21 o superior**, solo si se quiere compilar o ejecutar las pruebas fuera de Docker.
3. **Postman**, para la colección de pruebas.

Comprobación:
```powershell
docker --version
docker compose version
java -version
```

### 3.2. Obtener el código
```powershell
git clone https://github.com/Tete6307/Trebol.git
cd Trebol
git checkout sprint-1
```

### 3.3. Variables de entorno (credenciales)
Las credenciales **no están en el código**. Se toman de un fichero `.env` que no se sube a Git. Hay una plantilla:

```powershell
cd "05 - INFRAESTRUCTURA"
copy .env.example .env
```

Contenido de la plantilla (`05 - INFRAESTRUCTURA/.env.example`). Basta con cambiar las contraseñas:

| Variable | Significado | Valor por defecto |
|---|---|---|
| `POSTGRES_DB` / `POSTGRES_USER` / `POSTGRES_PASSWORD` | Base de datos, usuario y contraseña de PostgreSQL | `trebol` / `trebol` / *a elegir* |
| `DB_PORT` | Puerto de PostgreSQL en el equipo | `5432` |
| `SPRING_PROFILES_ACTIVE` | Perfil del backend: `dev` o `prod` | `dev` |
| `BACKEND_PORT` | Puerto de la API en el equipo | `8080` |
| `PGADMIN_EMAIL` / `PGADMIN_PASSWORD` / `PGADMIN_PORT` | Acceso a pgAdmin (opcional) | `admin@trebol.local` / *a elegir* / `5050` |

### 3.4. Configuración del backend
`03 - DESARROLLO/backend/src/main/resources/`:
- `application.yml`: configuración común. Lee `DB_URL`, `DB_USER` y `DB_PASSWORD` del entorno. `ddl-auto: validate` hace que Hibernate **no cree tablas**: solo comprueba que las entidades coinciden con el esquema creado por los scripts SQL. Paginación con un máximo de 100 elementos.
- `application-dev.yml`: perfil de desarrollo. Muestra en el log el SQL que se ejecuta.
- `application-prod.yml`: perfil de producción. `DB_URL` es obligatoria y el log es más discreto.

---

## 4. Funcionamiento

### 4.1. Estructura del backend (`03 - DESARROLLO/backend`)
Arquitectura por capas. Se usa **Repository (Spring Data JPA) en lugar de DAO** para no duplicar capas:

```
src/main/java/es/trebol/
├── TrebolApplication.java      Arranque de la aplicación
├── controller/                 Capa web: recibe las peticiones HTTP y devuelve JSON
│   ├── HealthController        GET /health
│   ├── CategoriaController      /api/categorias
│   └── ProductoController       /api/productos
├── service/                    Lógica de negocio (nombre único, regla de stock, transacciones)
├── repository/                 Acceso a datos con Spring Data JPA (+ filtros dinámicos ProductoSpecs)
├── entity/                     Entidades JPA: una por tabla del modelo
├── dto/                        Objetos de entrada/salida de la API (con validaciones)
└── exception/                  Excepciones propias y manejador global de errores
```

Flujo de una petición: `Controller` → valida el DTO → `Service` (reglas de negocio) → `Repository` → PostgreSQL. La respuesta vuelve como DTO en JSON.

### 4.2. Modelo de datos
Está documentado en [`04 - BASE DE DATOS/MODELO_ER.md`](../04%20-%20BASE%20DE%20DATOS/MODELO_ER.md) (diagrama E-R, cardinalidades y normalización). Resumen:

- **categoria** 1—N **producto**. Un producto tiene precio, **stock web propio** (sin relación con el ERP de la caja), tallas (`producto_talla`) e imágenes (`imagen_producto`).
- **cliente** 1—N **direccion_envio**; **pedido** (cliente, dirección y estado) 1—N **linea_pedido** (producto, talla, cantidad y precio en el momento de la compra).
- **usuario_admin**: queda preparado para el futuro login.
- Restricciones en la base de datos: `stock >= 0`, `precio >= 0`, `cantidad > 0`, nombre de categoría y email de cliente únicos, estados de pedido válidos, claves foráneas con `RESTRICT` o `CASCADE` según el caso.

Las 9 tablas tienen su entidad JPA. Las de clientes y pedidos todavía no tienen API (sprints siguientes).

### 4.3. Conexión con PostgreSQL
Spring Boot crea un *pool* de conexiones (HikariCP) con `DB_URL`, `DB_USER` y `DB_PASSWORD`. En Docker, el backend se conecta al servicio `db` (`jdbc:postgresql://db:5432/trebol`) y no arranca hasta que PostgreSQL está sano (*healthcheck*). El esquema lo crean los scripts de `04 - BASE DE DATOS/scripts`, que PostgreSQL ejecuta automáticamente **la primera vez** que se crea el volumen de datos.

### 4.4. Reglas de negocio
- **Categorías**: el nombre es obligatorio y único, sin distinguir mayúsculas ni espacios (409 si se repite). No se puede borrar una categoría con productos (409).
- **Productos**: nombre, precio, stock y categoría son obligatorios. El precio no puede ser negativo y admite 2 decimales. **El stock nunca puede ser negativo**: se comprueba en la API (400), en el servicio y en la base de datos (`ck_producto_stock`). El administrador fija las unidades con `PATCH /stock`. `disponible` es `true` si hay stock.
- **Errores** (SCRUM-28): siempre tienen el mismo formato JSON:
  ```json
  { "timestamp": "...", "status": 400, "error": "Bad Request",
    "mensaje": "Los datos enviados no son válidos", "ruta": "/api/productos",
    "errores": { "stock": "El stock no puede ser negativo" } }
  ```
  Códigos: 400 (datos o parámetros no válidos, JSON mal formado), 404 (no existe), 405 (método no permitido), 409 (conflicto con los datos), 500 (error interno, sin detalles técnicos).

### 4.5. Endpoints
Base: `http://localhost:8080`

| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| GET | `/health` | Estado del servicio y de la conexión a la base de datos | 200 / 503 |
| GET | `/api/categorias` | Lista de categorías (por nombre) | 200 |
| GET | `/api/categorias/{id}` | Una categoría | 200 / 404 |
| POST | `/api/categorias` | Crear `{"nombre","descripcion"}` | 201 / 400 / 409 |
| PUT | `/api/categorias/{id}` | Editar | 200 / 400 / 404 / 409 |
| DELETE | `/api/categorias/{id}` | Borrar (si no tiene productos) | 204 / 404 / 409 |
| GET | `/api/productos` | Listado paginado. Filtros: `categoriaId`, `disponible` (true/false). Paginación: `page`, `size`, `sort` (p. ej. `precio,desc`) | 200 / 400 |
| GET | `/api/productos/{id}` | Un producto | 200 / 404 |
| POST | `/api/productos` | Crear `{"nombre","descripcion","precio","stock","categoriaId","tallas":[...]}` | 201 / 400 / 404 |
| PUT | `/api/productos/{id}` | Editar | 200 / 400 / 404 |
| PATCH | `/api/productos/{id}/stock` | Fijar stock `{"stock": n}` (n ≥ 0) | 200 / 400 / 404 |
| DELETE | `/api/productos/{id}` | Borrar | 204 / 404 / 409 |

Ejemplo de listado paginado:
```json
{ "contenido": [ { "id": 8, "nombre": "Edredón nórdico 150", "precio": 59.90, "stock": 3,
                   "disponible": true, "categoriaId": 3, "categoriaNombre": "Textil hogar",
                   "tallas": [], "fechaAlta": "..." } ],
  "pagina": 0, "tamanio": 2, "totalElementos": 8, "totalPaginas": 4 }
```

---

## 5. Puesta en marcha

### Opción A (recomendada): todo con Docker
Desde la carpeta `05 - INFRAESTRUCTURA`, con el `.env` ya creado (apartado 3.3):

```powershell
docker compose up -d --build
```

Se levantan dos contenedores: `trebol-db` (PostgreSQL, que se crea con las tablas y los datos de ejemplo) y `trebol-backend` (la API en el puerto 8080). La primera vez tarda unos minutos porque descarga las imágenes y compila el backend.

Con pgAdmin (opcional):
```powershell
docker compose --profile pgadmin up -d
```

Parar y volver a arrancar (los datos se conservan):
```powershell
docker compose stop
docker compose start
```

Borrar todo, **incluidos los datos**, para empezar de cero (los scripts SQL se vuelven a ejecutar en el siguiente arranque):
```powershell
docker compose down -v
```

### Opción B: base de datos en Docker y backend desde el IDE o la consola
```powershell
cd "05 - INFRAESTRUCTURA"
docker compose up -d db
cd "..\03 - DESARROLLO\backend"
$env:DB_PASSWORD = "la_contraseña_del_.env"
.\mvnw.cmd spring-boot:run
```
Por defecto se conecta a `jdbc:postgresql://localhost:5432/trebol` con el usuario `trebol` y el perfil `dev`. En IntelliJ IDEA basta con abrir la carpeta `backend` como proyecto Maven y poner `DB_PASSWORD` en las variables de entorno de la configuración de ejecución.

---

## 6. Comprobación del trabajo

### 6.1. Contenedores
```powershell
docker compose ps
docker compose logs backend
```
`trebol-db` debe aparecer como `healthy` y el log del backend debe terminar con `Started TrebolApplication`.

### 6.2. Estado del servicio
Abrir en el navegador `http://localhost:8080/health`:
```json
{ "baseDatos": "CONECTADA", "motor": "PostgreSQL 17.x", "estado": "OK", "timestamp": "..." }
```

### 6.3. Acceder a PostgreSQL y ver las tablas
Por consola, dentro del contenedor:
```powershell
docker exec -it trebol-db psql -U trebol -d trebol
```
Comandos útiles dentro de `psql`:
```sql
\dt                                -- lista las 9 tablas
\d producto                        -- columnas y restricciones de producto
SELECT * FROM categoria;           -- Ropa, Calzado, Textil hogar
SELECT nombre, precio, stock FROM producto;
UPDATE producto SET stock = -1 WHERE id = 1;   -- falla: viola ck_producto_stock
\q
```
Con pgAdmin, abrir `http://localhost:5050` (credenciales del `.env`) y registrar un servidor con host `db`, puerto `5432`, usuario `trebol` y la contraseña del `.env`.

### 6.4. Probar los endpoints con Postman
1. En Postman: **Import** → `06 - PRUEBAS/postman/Trebol-Sprint1.postman_collection.json`.
2. La variable `baseUrl` de la colección vale `http://localhost:8080`.
3. Ejecutar la colección completa con **Run collection**, en orden. Tiene 21 peticiones en 4 carpetas (Health, Categorías, Productos, Limpieza). Cada petición comprueba su código HTTP y el contenido de la respuesta, incluidos los casos de error (400, 404, 409). La propia colección guarda los identificadores creados y al final borra lo que ha creado.

### 6.5. Pruebas automáticas
```powershell
cd "03 - DESARROLLO\backend"
.\mvnw.cmd test
```
Las pruebas **no necesitan Docker**: arrancan un PostgreSQL real embebido, le aplican los mismos scripts SQL del proyecto y prueban la aplicación completa. Son 22 pruebas en 3 clases:
- `EsquemaYHealthTest`: las 9 tablas existen, los datos de ejemplo se cargan, `/health` responde OK y la base de datos rechaza stock negativo y estados de pedido no válidos.
- `CategoriaApiTest`: CRUD completo, nombre duplicado (409), validaciones (400), 404, JSON mal formado y borrado de una categoría con productos (409).
- `ProductoApiTest`: CRUD completo, stock manual, stock negativo (400), campos obligatorios, filtros, paginación y orden.

Resultado esperado: `Tests run: 22, Failures: 0, Errors: 0` y `BUILD SUCCESS`.

---

## 7. Archivos importantes

| Ruta | Para qué sirve |
|---|---|
| `04 - BASE DE DATOS/MODELO_ER.md` | Modelo E-R, cardinalidades y normalización |
| `04 - BASE DE DATOS/scripts/01_esquema.sql` | Crea las 9 tablas con claves y restricciones |
| `04 - BASE DE DATOS/scripts/02_datos_ejemplo.sql` | 3 categorías y 8 productos de ejemplo |
| `05 - INFRAESTRUCTURA/docker-compose.yml` | Servicios `db`, `backend` y `pgadmin` |
| `05 - INFRAESTRUCTURA/.env.example` | Plantilla de variables de entorno |
| `03 - DESARROLLO/backend/pom.xml` | Dependencias y construcción Maven |
| `03 - DESARROLLO/backend/mvnw`, `mvnw.cmd` | Maven Wrapper (no hace falta instalar Maven) |
| `03 - DESARROLLO/backend/Dockerfile` | Imagen del backend (compila con Maven y ejecuta con JRE 21) |
| `03 - DESARROLLO/backend/src/main/resources/application*.yml` | Configuración y perfiles `dev` y `prod` |
| `03 - DESARROLLO/backend/src/main/java/es/trebol/` | Código fuente por capas |
| `03 - DESARROLLO/backend/src/test/java/es/trebol/` | Pruebas automáticas |
| `06 - PRUEBAS/postman/Trebol-Sprint1.postman_collection.json` | Colección de Postman |
| `.gitattributes` | Fuerza finales de línea LF en los ficheros que se usan en Linux (Docker) |

---

## 8. Estado y limitaciones

### Terminado y comprobado
| Comprobación | Cómo se ha hecho | Resultado |
|---|---|---|
| El proyecto compila | `mvnw package` con JDK 25 (destino Java 21) | ✅ |
| Los scripts SQL se ejecutan sobre una base vacía | En PostgreSQL embebido (pruebas y arranque manual) | ✅ sin errores |
| Las entidades coinciden con las tablas | Arranque con `ddl-auto: validate` | ✅ |
| Spring Boot arranca y conecta | El jar ejecutado con el perfil `dev` contra PostgreSQL; `/health` → `OK`, `CONECTADA` | ✅ |
| Endpoints y errores | 22 pruebas automáticas | ✅ 22/22 |
| Colección de Postman | Se lanzaron sus 21 peticiones en orden contra la API en marcha | ✅ 21/21 códigos HTTP correctos |

### No comprobado en el equipo de desarrollo
- **Docker**: el equipo donde se desarrolló el sprint no tiene Docker instalado. Por eso **no se ha podido ejecutar `docker compose up`** ni comprobar en Docker la persistencia del volumen ni la construcción de la imagen. Los ficheros siguen la configuración estándar de las imágenes oficiales. Las pruebas de base de datos se hicieron con un PostgreSQL **14** embebido; Docker usa la versión **17**, y el SQL empleado es compatible con ambas. **Se debe comprobar con el apartado 5, opción A, en un equipo con Docker Desktop.**
- **Postman**: la colección se comprobó lanzando sus peticiones y validando los códigos HTTP, pero los *scripts* de test de Postman (JavaScript) no se ejecutaron en la aplicación Postman.

### Pendiente para siguientes sprints
- Login y roles del administrador (SCRUM-29, SCRUM-46) y frontend React (SCRUM-16).
- API de clientes, pedidos e imágenes de producto (las tablas ya existen).
- Búsqueda de productos por texto y CORS para el frontend.
- Decisiones de negocio todavía abiertas: lista definitiva de estados de pedido, stock por talla, compra con o sin registro, gastos de envío, pago y transportista.
