# Manual para el profesor · Sprint 1 de Trebol

> Proyecto integrado de 2.º DAM · Rama `main` · **Sprint 1 cerrado el 09/12/2026** · Integrado con el [Pull Request #1](https://github.com/Tete6307/Trebol/pull/1) (commit de fusión `523c7f3`)
> Este manual explica qué se ha hecho en el Sprint 1, cómo ponerlo en marcha y cómo comprobarlo. Todo lo que aparece aquí corresponde a código y configuración que existen en `main`. El apartado 9 indica qué se ha probado y qué no, y el 10 resume el cierre del sprint.

**Revisión rápida (unos 15 minutos):** apartados 3.3 → 5.1 → 6. Si algo falla, consultar el apartado 7.

---

## 1. Introducción

### Qué se ha hecho
El Sprint 1 de Jira (**"Sprint 1 · Cimientos"**) construye la base técnica de la tienda online: el modelo de datos, la base de datos PostgreSQL, el entorno Docker y una API REST en Java con Spring Boot para gestionar **categorías** y **productos con stock web propio**.

### Objetivos del sprint
| Tarea Jira | Contenido | Resultado | Estado en Jira |
|---|---|---|---|
| SCRUM-18 | Modelo entidad-relación (subtareas 60–62) | Diagrama E-R con cardinalidades, paso a tablas y justificación de 3FN | Finalizado |
| SCRUM-19 | Scripts SQL de tablas y datos de ejemplo | 2 scripts, probados sobre una base vacía | Finalizado |
| SCRUM-15 | Backend Java por capas (subtareas 56–59) | Proyecto Spring Boot, conexión a PostgreSQL y `GET /health` | Finalizado (09/12, también la subtarea 58) |
| SCRUM-14 | Docker Compose con PostgreSQL | `docker-compose.yml` con PostgreSQL, backend y pgAdmin opcional | Finalizado (09/12) |
| SCRUM-23 | Variables de entorno y perfiles dev/prod | `.env` y perfiles `dev` y `prod` (los dos arrancados) | Finalizado (09/12) |
| SCRUM-24 | API REST de categorías (CRUD) | 5 endpoints con validación de nombre único | Finalizado |
| SCRUM-25 | API REST de productos (subtareas 63–66) | CRUD, filtros, paginación y stock manual (nunca negativo) | Finalizado |
| SCRUM-28 | Validación y gestión de errores | Errores en JSON con su código HTTP | Finalizado |
| SCRUM-13 | Repositorio GitHub y convención de ramas | Un único repositorio; `main` y una rama por sprint integrada por Pull Request | Finalizado (decisión del 09/12) |
| SCRUM-17, 20, 21 | Diseño en Figma (mockups y flujo de compra) | Hechas antes del desarrollo | Finalizado |

### Qué queda fuera de este sprint
Por indicación del profesor, en este sprint **no hay login ni autenticación** (SCRUM-29 y SCRUM-46). Tampoco hay frontend React (SCRUM-16). No se implementan pedidos, pagos, transportistas ni envíos: esas tablas existen en el modelo, pero todavía no tienen API.

---

## 2. Herramientas utilizadas

| Herramienta | Versión | Para qué |
|---|---|---|
| Java (JDK) | 21 o superior (compilado para Java 21; probado con JDK 25) | Lenguaje del backend |
| Spring Boot | 4.1.3 (Spring Framework 7, Spring Web MVC, Spring Data JPA, Bean Validation) | Framework del backend |
| Hibernate | 7.4 | ORM (relaciona las tablas con las clases Java) |
| PostgreSQL | 17 (imagen Docker `postgres:17-alpine`) | Base de datos |
| Maven | 3.9.16, mediante *Maven Wrapper* (`mvnw` / `mvnw.cmd`) | Compilación y dependencias (no hace falta instalarlo) |
| Docker Desktop / Docker Compose | Probado con Docker Desktop 4.102 (Engine 29.10, Compose 5.8) en Windows 11 con WSL 2 | Contenedores de base de datos y backend |
| pgAdmin 4 | Imagen `dpage/pgadmin4` (opcional) | Ver la base de datos desde el navegador |
| Postman | Cualquier versión reciente | Probar la API (colección incluida) |
| JUnit 6 + Spring Test + `embedded-postgres` 2.2.3 | — | Pruebas automáticas con un PostgreSQL real embebido |
| Git / GitHub, Jira | — | Control de versiones y seguimiento del sprint |

---

## 3. Instalación y configuración

### 3.1. Requisitos
| Programa | ¿Obligatorio? | Para qué |
|---|---|---|
| **Docker Desktop** | Sí, para la opción recomendada | Levantar PostgreSQL y el backend |
| **Git** | Sí | Descargar el repositorio |
| **JDK 21 o superior** | Solo para la opción B o para las pruebas automáticas | Ejecutar Spring Boot y `mvnw` fuera de Docker |
| **Postman** | Opcional (también se puede probar con el navegador o PowerShell) | Colección de pruebas |

**Docker Desktop en Windows 11.** Se descarga en https://www.docker.com/products/docker-desktop/. El instalador usa WSL 2: si lo pide, hay que aceptar instalar o actualizar WSL y reiniciar el equipo. Después hay que **abrir Docker Desktop** y esperar a que indique *Engine running* (icono de la ballena en la barra de tareas). Mientras Docker Desktop no esté abierto, los comandos `docker` fallan.

Comprobación (en PowerShell):
```powershell
docker --version
docker compose version
docker info
```
`docker info` debe mostrar datos del servidor (*Server*) y no un error de conexión. Para la opción B, comprobar también `java -version` (21 o superior).

### 3.2. Obtener el código
```powershell
git clone https://github.com/Tete6307/Trebol.git
cd Trebol
```
El clon queda en la rama `main`, que contiene el Sprint 1 completo. Todos los comandos siguientes se ejecutan en **PowerShell** desde la carpeta indicada en cada caso. Las carpetas tienen espacios en el nombre, por eso van entre comillas.

### 3.3. Variables de entorno (credenciales)
Las credenciales **no están en el código**. Se toman de un fichero `.env` que no se sube a Git. Se crea a partir de la plantilla:

```powershell
cd "05 - INFRAESTRUCTURA"
copy .env.example .env
notepad .env
```

En el Bloc de notas se pueden cambiar las contraseñas; con los valores de la plantilla también funciona. Variables:

| Variable | Significado | Valor en la plantilla |
|---|---|---|
| `POSTGRES_DB` / `POSTGRES_USER` / `POSTGRES_PASSWORD` | Base de datos, usuario y contraseña de PostgreSQL | `trebol` / `trebol` / `cambia_esta_contrasena` |
| `DB_PORT` | Puerto de PostgreSQL en el equipo | `5432` |
| `SPRING_PROFILES_ACTIVE` | Perfil del backend: `dev` o `prod` | `dev` |
| `BACKEND_PORT` | Puerto de la API en el equipo | `8080` |
| `PGADMIN_EMAIL` / `PGADMIN_PASSWORD` / `PGADMIN_PORT` | Acceso a pgAdmin (opcional) | `admin@trebol.com` / `cambia_esta_contrasena` / `5050` |

> El fichero debe llamarse exactamente `.env`, sin `.txt`. Para comprobarlo: `dir -Force` en esa carpeta.

### 3.4. Configuración del backend
`03 - DESARROLLO/backend/src/main/resources/`:
- `application.yml`: configuración común.
  - Lee `DB_URL`, `DB_USER` y `DB_PASSWORD` del entorno. La contraseña no tiene valor por defecto.
  - `ddl-auto: validate`: Hibernate **no crea tablas**, solo comprueba que las entidades coinciden con el esquema creado por los scripts SQL.
  - La paginación admite como máximo 100 elementos por página.
- `application-dev.yml`: perfil de desarrollo, el que se usa por defecto. Muestra en el log el SQL que se ejecuta.
- `application-prod.yml`: perfil de producción. `DB_URL` y `DB_USER` son obligatorias y el log es más discreto.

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
- **cliente** 1—N **direccion_envio**. Un **pedido** (cliente, dirección y estado) 1—N **linea_pedido** (producto, talla, cantidad y precio en el momento de la compra).
- **usuario_admin**: queda preparado para el futuro login.
- Restricciones en la base de datos:
  - `stock >= 0`, `precio >= 0` y `cantidad > 0`.
  - Nombre de categoría único sin distinguir mayúsculas (índice único sobre `LOWER(nombre)`) y email de cliente único.
  - Solo se admiten estados de pedido válidos.
  - Las claves foráneas usan `RESTRICT` o `CASCADE` según el caso.

Las 9 tablas tienen su entidad JPA. Las de clientes y pedidos todavía no tienen API (sprints siguientes).

### 4.3. Conexión con PostgreSQL
Spring Boot crea un *pool* de conexiones (HikariCP) con `DB_URL`, `DB_USER` y `DB_PASSWORD`. En Docker:
- El backend se conecta al servicio `db` (`jdbc:postgresql://db:5432/trebol`).
- No arranca hasta que PostgreSQL responde por TCP (*healthcheck* con `pg_isready`).
- El esquema lo crean los scripts de `04 - BASE DE DATOS/scripts`. Compose construye una imagen `trebol-db` (basada en `postgres:17-alpine`) con los scripts copiados dentro, y PostgreSQL los ejecuta automáticamente **solo la primera vez**, cuando el volumen de datos está vacío.
- Se copian al construir la imagen, y no con una carpeta compartida, porque Docker Desktop no puede compartir carpetas de unidades extraíbles (USB): así funciona esté donde esté el proyecto.

### 4.4. Reglas de negocio
- **Categorías**:
  - El nombre es obligatorio y único, sin distinguir mayúsculas ni espacios (409 si se repite). La base de datos aplica la misma regla.
  - No se puede borrar una categoría con productos (409).
- **Productos**:
  - Nombre, precio, stock y categoría son obligatorios.
  - El precio no puede ser negativo y admite 2 decimales.
  - **El stock nunca puede ser negativo**: lo impiden la API (400), el servicio y la base de datos (`ck_producto_stock`).
  - El administrador fija las unidades con `PATCH /stock`.
  - `disponible` es `true` si hay stock.
- **Errores** (SCRUM-28): siempre tienen el mismo formato JSON:
  ```json
  { "timestamp": "...", "status": 400, "error": "Bad Request",
    "mensaje": "Los datos enviados no son válidos", "ruta": "/api/productos",
    "errores": { "stock": "El stock no puede ser negativo" } }
  ```
  Códigos que devuelve la API:
  - 400: datos o parámetros no válidos, o JSON mal formado.
  - 404: el recurso no existe.
  - 405: método no permitido.
  - 409: conflicto con los datos existentes.
  - 500: error interno, sin detalles técnicos.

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
| PUT | `/api/productos/{id}` | Editar (mismos campos que crear) | 200 / 400 / 404 |
| PATCH | `/api/productos/{id}/stock` | Fijar stock `{"stock": n}` (n ≥ 0) | 200 / 400 / 404 |
| DELETE | `/api/productos/{id}` | Borrar | 204 / 404 / 409 |

**Ejemplos que se pueden abrir directamente en el navegador:**
- http://localhost:8080/health
- http://localhost:8080/api/categorias
- http://localhost:8080/api/productos?page=0&size=3&sort=precio,desc
- http://localhost:8080/api/productos?disponible=false (productos agotados: "Bata polar")
- http://localhost:8080/api/productos?categoriaId=2 (Calzado)

Respuesta de un listado paginado (resultado real con los datos de ejemplo, `size=2&sort=precio,desc`):
```json
{ "contenido": [
    { "id": 8, "nombre": "Edredón nórdico 150", "descripcion": "Edredón nórdico para cama de 150 cm",
      "precio": 59.90, "stock": 3, "disponible": true, "categoriaId": 3,
      "categoriaNombre": "Textil hogar", "tallas": [], "fechaAlta": "..." },
    { "id": 5, "nombre": "Deportiva running", "precio": 49.00, "stock": 5, "disponible": true,
      "categoriaId": 2, "categoriaNombre": "Calzado", "tallas": ["40","41","42","43"], "...": "..." } ],
  "pagina": 0, "tamanio": 2, "totalElementos": 8, "totalPaginas": 4 }
```

**Ejemplos de escritura desde PowerShell** (sin Postman):
```powershell
# Crear una categoría (devuelve el objeto creado con su id)
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/categorias -ContentType "application/json" -Body '{"nombre":"Complementos","descripcion":"Bolsos y cinturones"}'

# Crear un producto en la categoría 2 (Calzado)
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/productos -ContentType "application/json" -Body '{"nombre":"Sandalia","precio":19.99,"stock":4,"categoriaId":2,"tallas":["38","39"]}'

# Cambiar el stock del producto 1
Invoke-RestMethod -Method Patch -Uri http://localhost:8080/api/productos/1/stock -ContentType "application/json" -Body '{"stock":7}'

# Stock negativo: la API responde 400 (PowerShell lo muestra como error, que es lo esperado)
Invoke-RestMethod -Method Patch -Uri http://localhost:8080/api/productos/1/stock -ContentType "application/json" -Body '{"stock":-1}'
```

---

## 5. Puesta en marcha

### 5.1. Opción A (recomendada): todo con Docker
Con Docker Desktop abierto y el `.env` creado (apartado 3.3), desde la carpeta `05 - INFRAESTRUCTURA`:

| Acción | Comando |
|---|---|
| **Iniciar** (construye las imágenes y levanta todo) | `docker compose up -d --build` |
| **Ver el estado** | `docker compose ps` |
| **Ver los logs** de todo / del backend / de la BD | `docker compose logs` · `docker compose logs -f backend` · `docker compose logs db` |
| **Detener** (conserva los datos) | `docker compose stop` |
| **Volver a arrancar** | `docker compose start` |
| **Quitar los contenedores** (conserva los datos) | `docker compose down` |
| **Borrar todo, incluidos los datos** (vuelve a ejecutar los scripts SQL en el siguiente arranque) | `docker compose down -v` |
| **Iniciar también pgAdmin** (opcional) | `docker compose --profile pgadmin up -d` |

Con `logs -f` el log se sigue en directo; se sale con `Ctrl + C` sin parar el contenedor.

Qué ocurre al iniciar:
1. **La primera vez tarda varios minutos**: Docker descarga las imágenes de PostgreSQL, Maven y Java, y compila el backend dentro del contenedor.
2. Se crea `trebol-db` (PostgreSQL 17). Como el volumen está vacío, ejecuta `01_esquema.sql` y `02_datos_ejemplo.sql` (en el log: `running /docker-entrypoint-initdb.d/01_esquema.sql`).
3. Cuando PostgreSQL está listo (*healthy*), arranca `trebol-backend` en el puerto 8080.

`docker compose ps` debe mostrar algo como:
```
NAME             SERVICE   STATUS
trebol-backend   backend   Up ...
trebol-db        db        Up ... (healthy)
```
El backend está listo cuando `docker compose logs backend` muestra `Started TrebolApplication`.

### 5.2. Opción B: base de datos en Docker y Spring Boot fuera de Docker
Sirve para ejecutar el backend desde la consola o desde IntelliJ IDEA. Requiere un JDK 21 o superior.

```powershell
cd "05 - INFRAESTRUCTURA"
docker compose up -d db
cd "..\03 - DESARROLLO\backend"
$env:DB_PASSWORD = "cambia_esta_contrasena"   # la misma POSTGRES_PASSWORD del .env
.\mvnw.cmd spring-boot:run
```
- Por defecto se conecta a `jdbc:postgresql://localhost:5432/trebol` con el usuario `trebol` y el perfil `dev`. Si se cambió `DB_PORT`, `POSTGRES_DB` o `POSTGRES_USER`, hay que definir también `$env:DB_URL` y `$env:DB_USER`.
- Para el perfil de producción: `$env:SPRING_PROFILES_ACTIVE = "prod"` antes de `mvnw.cmd`.
- Se detiene con `Ctrl + C`. La primera ejecución descarga Maven y las dependencias, y tarda unos minutos.
- **En IntelliJ IDEA**: *Open* → carpeta `03 - DESARROLLO/backend` (proyecto Maven). En la configuración de ejecución de `TrebolApplication`, añadir `DB_PASSWORD=...` en *Environment variables*.
- Si el contenedor `trebol-backend` de la opción A está en marcha, ocupa el puerto 8080: hay que pararlo antes con `docker compose stop backend`.

---

## 6. Comprobación del trabajo

Lista de comprobación, con lo que se debe obtener en cada paso:

| # | Qué se comprueba | Cómo | Resultado esperado |
|---|---|---|---|
| 1 | Contenedores en marcha | `docker compose ps` | `trebol-db` *healthy* y `trebol-backend` *Up* |
| 2 | Backend conectado a la BD | Navegador: http://localhost:8080/health | `"estado":"OK"`, `"baseDatos":"CONECTADA"`, `"motor":"PostgreSQL 17..."` |
| 3 | Tablas creadas | `docker exec -it trebol-db psql -U trebol -d trebol -c "\dt"` | 9 tablas |
| 4 | Datos de ejemplo | http://localhost:8080/api/categorias | Calzado, Ropa, Textil hogar |
| 5 | Restricción de stock en la BD | Comando del apartado 6.2 | `ERROR: ... viola la restricción «ck_producto_stock»` (o *violates check constraint*) |
| 6 | API completa | Colección de Postman (6.3) | Todas las peticiones en verde |
| 7 | Persistencia de datos | Apartado 6.4 | La categoría creada sigue existiendo tras reiniciar |
| 8 | Pruebas automáticas | Apartado 6.5 | `Tests run: 23, Failures: 0, Errors: 0` |

### 6.1. Contenedores
```powershell
docker compose ps
docker compose logs backend
```

### 6.2. Acceder a PostgreSQL y ver las tablas
Consola `psql` dentro del contenedor. Si se cambió `POSTGRES_USER` o `POSTGRES_DB` en el `.env`, hay que usar esos valores:
```powershell
docker exec -it trebol-db psql -U trebol -d trebol
```
Dentro de `psql`:
```sql
\dt                                -- lista las 9 tablas
\d producto                        -- columnas y restricciones de producto
SELECT * FROM categoria;           -- Ropa, Calzado, Textil hogar
SELECT nombre, precio, stock FROM producto;
UPDATE producto SET stock = -1 WHERE id = 1;   -- debe fallar: viola ck_producto_stock
\q
```
**Con pgAdmin** (opcional): `docker compose --profile pgadmin up -d` y abrir http://localhost:5050.
1. Entrar con `PGADMIN_EMAIL` y `PGADMIN_PASSWORD` del `.env`.
2. *Add New Server* → pestaña *Connection*: host `db`, puerto `5432`, base de datos `trebol`, usuario `trebol` y la `POSTGRES_PASSWORD` del `.env`.

### 6.3. Probar los endpoints con Postman
1. En Postman: **Import** → `06 - PRUEBAS/postman/Trebol-Sprint1.postman_collection.json`.
2. La variable `baseUrl` de la colección ya vale `http://localhost:8080`.
3. Clic derecho en la colección → **Run collection** → **Run** (en el orden de la colección).

Son 21 peticiones en 4 carpetas: Health, Categorías, Productos y Limpieza. Cada una comprueba su código HTTP y el contenido de la respuesta, incluidos los casos de error (400, 404, 409). La colección guarda sola los identificadores que crea y al final borra lo que ha creado, así que se puede ejecutar varias veces.

### 6.4. Comprobar que los datos persisten
```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/categorias -ContentType "application/json" -Body '{"nombre":"Prueba persistencia"}'
docker compose down
docker compose up -d
```
Cuando el backend vuelva a estar listo (unos segundos), http://localhost:8080/api/categorias debe seguir mostrando "Prueba persistencia". Se puede borrar con `Invoke-RestMethod -Method Delete -Uri http://localhost:8080/api/categorias/<id>`.

### 6.5. Pruebas automáticas
Requieren un JDK 21 o superior, pero **no Docker**: arrancan un PostgreSQL real embebido, le aplican los mismos scripts SQL y prueban la aplicación completa.
```powershell
cd "03 - DESARROLLO\backend"
.\mvnw.cmd test
```
Son 23 pruebas en 3 clases:
- `EsquemaYHealthTest`: las 9 tablas existen, los datos de ejemplo se cargan, `/health` responde OK y la base de datos rechaza stock negativo, categorías duplicadas aunque cambien las mayúsculas (`ROPA` frente a `Ropa`) y estados de pedido no válidos.
- `CategoriaApiTest`: CRUD completo, nombre duplicado (409), validaciones (400), 404, JSON mal formado y borrado de una categoría con productos (409).
- `ProductoApiTest`: CRUD completo, stock manual, stock negativo (400), campos obligatorios, filtros, paginación y orden.

Resultado esperado: `Tests run: 23, Failures: 0, Errors: 0` y `BUILD SUCCESS`.

---

## 7. Solución de problemas habituales

| Síntoma | Causa | Solución |
|---|---|---|
| `error during connect` / `open //./pipe/dockerDesktopLinuxEngine` / `Cannot connect to the Docker daemon` | Docker Desktop no está abierto o no ha terminado de arrancar | Abrir Docker Desktop y esperar a *Engine running* |
| Docker Desktop pide WSL o indica que la virtualización está desactivada | Falta WSL 2 o la virtualización de la BIOS | Ejecutar `wsl --update` en PowerShell como administrador, reiniciar y, si hace falta, activar la virtualización (VT-x/AMD-V) en la BIOS |
| `Falta POSTGRES_PASSWORD en .env` (o `POSTGRES_DB`, `POSTGRES_USER`) | No existe `.env` en `05 - INFRAESTRUCTURA` o se llama `.env.txt` | Repetir el apartado 3.3 y comprobar el nombre con `dir -Force` |
| `no configuration file provided: not found` | El comando no se lanza desde `05 - INFRAESTRUCTURA` | `cd "05 - INFRAESTRUCTURA"` o añadir `-f "05 - INFRAESTRUCTURA\docker-compose.yml"` |
| `Bind for 0.0.0.0:5432 failed: port is already allocated` (o 8080, 5050) | Otro programa (por ejemplo, un PostgreSQL instalado en Windows) usa ese puerto | Cambiar `DB_PORT` (p. ej. `5433`), `BACKEND_PORT` o `PGADMIN_PORT` en `.env` y repetir `docker compose up -d`. Con la opción B, ajustar también `$env:DB_URL` |
| El backend se reinicia una y otra vez; en `docker compose logs backend` aparece `password authentication failed` | Se cambió la contraseña del `.env` después del primer arranque: el volumen conserva la contraseña antigua | `docker compose down -v` y `docker compose up -d --build` (borra los datos de prueba) |
| No aparecen tablas o faltan los datos de ejemplo | El volumen ya existía y los scripts solo se ejecutan con el volumen vacío | `docker compose down -v` y `docker compose up -d --build` |
| Se ha modificado un script SQL y no se nota | Los scripts van dentro de la imagen `trebol-db` y solo se ejecutan con el volumen vacío | `docker compose down -v` y `docker compose up -d --build` |
| El backend termina con `Schema-validation: missing table` | La BD no tiene el esquema (ver la fila anterior) | `docker compose down -v` y `docker compose up -d --build` |
| `docker` no se reconoce, o `docker-credential-desktop: executable file not found` | La consola se abrió antes de instalar Docker Desktop y no tiene su PATH | Cerrar y abrir una consola nueva |
| La primera construcción tarda mucho o falla descargando dependencias | Descarga de imágenes y dependencias de Maven (necesita Internet) | Esperar; si falla por la red, repetir `docker compose up -d --build` |
| `/health` no responde justo después de iniciar | El backend aún está arrancando | Esperar a `Started TrebolApplication` en `docker compose logs -f backend` |
| pgAdmin no arranca y su log dice que el email no es válido | Email con dominio reservado (p. ej. `.local`) | Usar un email normal en `PGADMIN_EMAIL`, como el de la plantilla |
| `mvnw.cmd`: `JAVA_HOME not found` o versión de Java menor que 21 | Falta el JDK 21+ o no está en el PATH | Instalar un JDK 21+ y abrir una consola nueva; comprobar con `java -version` |
| `.\mvnw.cmd test` falla al arrancar PostgreSQL embebido | Antivirus o permisos sobre la carpeta temporal de Windows | Repetir en una consola nueva; la evaluación principal (opción A) no depende de estas pruebas |

---

## 8. Archivos importantes

| Ruta | Para qué sirve |
|---|---|
| `04 - BASE DE DATOS/MODELO_ER.md` | Modelo E-R, cardinalidades y normalización |
| `04 - BASE DE DATOS/scripts/01_esquema.sql` | Crea las 9 tablas con claves y restricciones |
| `04 - BASE DE DATOS/scripts/02_datos_ejemplo.sql` | 3 categorías y 8 productos de ejemplo |
| `05 - INFRAESTRUCTURA/docker-compose.yml` | Servicios `db`, `backend` y `pgadmin` |
| `05 - INFRAESTRUCTURA/.env.example` | Plantilla de variables de entorno |
| `03 - DESARROLLO/backend/pom.xml` | Dependencias y construcción con Maven |
| `03 - DESARROLLO/backend/mvnw`, `mvnw.cmd` | Maven Wrapper (no hace falta instalar Maven) |
| `03 - DESARROLLO/backend/Dockerfile` | Imagen del backend (compila con Maven y ejecuta con JRE 21) |
| `03 - DESARROLLO/backend/src/main/resources/application*.yml` | Configuración y perfiles `dev` y `prod` |
| `03 - DESARROLLO/backend/src/main/java/es/trebol/` | Código fuente por capas |
| `03 - DESARROLLO/backend/src/test/java/es/trebol/` | Pruebas automáticas |
| `06 - PRUEBAS/postman/Trebol-Sprint1.postman_collection.json` | Colección de Postman |
| `.gitattributes` | Fuerza finales de línea LF en los ficheros que se usan en Linux (Docker) |

---

## 9. Estado y limitaciones

### Probado en el equipo de desarrollo (Windows 11, JDK 25)
| Comprobación | Cómo se ha hecho | Resultado |
|---|---|---|
| El proyecto compila | `mvnw package` (destino Java 21) | ✅ |
| Los scripts SQL se ejecutan sobre una base vacía | PostgreSQL 14 embebido (pruebas y arranque manual) y PostgreSQL 17 en Docker | ✅ sin errores |
| Las entidades coinciden con las tablas | Arranque con `ddl-auto: validate` | ✅ |
| Spring Boot arranca y conecta (perfil `dev`) | El jar contra PostgreSQL; `/health` → `OK`, `CONECTADA` | ✅ |
| Perfil `prod` y opción B (`mvnw.cmd spring-boot:run`) | Arranque con `SPRING_PROFILES_ACTIVE=prod` desde una ruta con espacios | ✅ `/health` OK |
| Endpoints, validaciones y errores | 23 pruebas automáticas | ✅ 23/23 |
| Colección de Postman | Se lanzaron sus 21 peticiones en orden contra la API en marcha (también contra Docker) | ✅ 21/21 códigos HTTP correctos |
| **Docker** (09/12, Docker Desktop 4.102, Engine 29.10.1, Compose 5.8.1, WSL 2) | Pasos 1 a 7 del apartado 6: `docker compose config`, `up -d --build`, contenedores *healthy*, scripts ejecutados, 9 tablas, datos de ejemplo, `/health` con `PostgreSQL 17.12`, restricción de stock, persistencia tras `down` + `up` y pgAdmin (`/login` responde) | ✅ |

### Sin probar todavía
- **Postman**: la colección se comprobó lanzando sus peticiones y validando los códigos HTTP, pero los tests JavaScript no se han ejecutado en la propia aplicación Postman.
- **pgAdmin**: arranca y muestra su página de acceso, pero no se ha probado a registrar el servidor `db` desde su interfaz.
- **Docker con el perfil `prod`**: el perfil `prod` se probó fuera de Docker; en Docker solo se ha usado `dev` (`SPRING_PROFILES_ACTIVE` del `.env`).

### Pendiente para siguientes sprints
- Frontend React (SCRUM-16): **Sprint 2**, en el mismo repositorio.
- Login y roles del administrador (SCRUM-29, SCRUM-46): en el backlog, para la fase en que se planifique el login.
- API de clientes, pedidos e imágenes de producto (las tablas ya existen). La API de pedidos deberá comprobar que la dirección de envío pertenece al cliente del pedido (ver `MODELO_ER.md`).
- Búsqueda de productos por texto y CORS para el frontend.
- Decisiones de negocio todavía abiertas:
  - Lista definitiva de estados de pedido.
  - Stock por talla.
  - Compra con o sin registro.
  - Gastos de envío, pago y transportista.

---

## 10. Cierre del Sprint 1

- **Jira**: "Sprint 1 · Cimientos" (12/11–09/12/2026) se cerró el 09/12/2026 con sus 12 tareas y todas sus subtareas en Finalizado.
- **GitHub**: el trabajo se desarrolló en la rama `sprint-1` y se integró en `main` con el [Pull Request #1](https://github.com/Tete6307/Trebol/pull/1). El commit de fusión es `523c7f3`, y su segundo padre es el commit revisado `bbac343`. La rama `sprint-1` se eliminó después de comprobar que estaba integrada por completo.
- **Decisiones de planificación**:
  - SCRUM-13: un único repositorio para frontend y backend.
  - SCRUM-16 (frontend React): al backlog, para el Sprint 2.
  - SCRUM-29 y SCRUM-46 (login): al backlog, pendientes para una fase posterior. Se conservan sus descripciones y criterios.

