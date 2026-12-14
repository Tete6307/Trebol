# MANUAL DE COMPROBACIÓN DEL PROYECTO TREBOL
## Sprint 1 – Cimientos

**Proyecto:** Trebol  
**Repositorio:** https://github.com/Tete6307/Trebol  
**Rama:** `main`

## 1. Objetivo

Este documento explica cómo poner en funcionamiento el proyecto Trebol y comprobar las funcionalidades desarrolladas durante el Sprint 1.

Se incluyen los pasos necesarios para iniciar la aplicación, comprobar la conexión con la base de datos y verificar el funcionamiento de la API REST mediante el navegador, Postman y las pruebas automáticas.

## 2. Requisitos previos

Antes de comenzar, es necesario tener instalados:

- Docker Desktop.
- Git.
- JDK 21 o superior (necesario para ejecutar las pruebas automáticas).
- Postman (opcional, pero recomendado para comprobar la API).

Docker Desktop debe estar abierto y mostrar que el motor está funcionando.

## 3. Descargar el proyecto

Abrir PowerShell y ejecutar:

```powershell
git clone https://github.com/Tete6307/Trebol.git
cd Trebol
```

El proyecto descargado contiene todo el trabajo del Sprint 1 en la rama `main`.

## 4. Configurar e iniciar el proyecto

### 4.2. Iniciar la aplicación

Desde la carpeta `05 - INFRAESTRUCTURA`, ejecutar:

```powershell
docker compose up -d --build
```

Este comando construye e inicia los contenedores de PostgreSQL y del backend.

Para comprobar que ambos servicios están funcionando:

```powershell
docker compose ps
```

**Resultado esperado:**
- `trebol-db`: debe aparecer como `healthy`.
- `trebol-backend`: debe aparecer como `Up`.

La primera ejecución puede tardar varios minutos.

## 5. Comprobar el funcionamiento

Una vez iniciados los servicios, se pueden realizar las siguientes comprobaciones desde el navegador.

### 5.1. Comprobar la conexión con la base de datos

Abrir:

http://localhost:8080/health

**Resultado esperado:** una respuesta JSON que indique:

- Estado: `OK`.
- Base de datos: `CONECTADA`.
- Motor: PostgreSQL 17.

Esto confirma que el backend está funcionando y conectado con PostgreSQL.

### 5.2. Comprobar las categorías

Abrir:

http://localhost:8080/api/categorias

**Resultado esperado:** aparecerán las categorías de ejemplo:

- Calzado.
- Ropa.
- Textil hogar.

### 5.3. Comprobar los productos

Abrir:

http://localhost:8080/api/productos

**Resultado esperado:** aparecerá un listado de productos con sus datos, precios, stock y categorías.

También se pueden comprobar los filtros:

- Productos agotados:  
  http://localhost:8080/api/productos?disponible=false

- Productos de la categoría 2:  
  http://localhost:8080/api/productos?categoriaId=2

- Listado paginado y ordenado por precio:  
  http://localhost:8080/api/productos?page=0&size=3&sort=precio,desc

## 6. Comprobar las operaciones de la API con Postman

En la carpeta del proyecto se encuentra la colección:

`06 - PRUEBAS/postman/Trebol-Sprint1.postman_collection.json`

Para utilizarla:

1. Abrir Postman.
2. Seleccionar **Import**.
3. Elegir el archivo de la colección.
4. Hacer clic derecho sobre la colección importada.
5. Seleccionar **Run collection**.
6. Pulsar **Run** para ejecutar las peticiones.

La colección contiene 21 peticiones organizadas en cuatro apartados:

- Health.
- Categorías.
- Productos.
- Limpieza.

Se comprueban operaciones de consulta, creación, modificación y eliminación, así como diferentes situaciones de error y validación.

**Resultado esperado:** las 21 peticiones deben obtener los códigos HTTP previstos.

La colección realiza también las operaciones de limpieza de los datos de prueba que crea.

## 7. Ejecutar las pruebas automáticas

Para comprobar adicionalmente el funcionamiento del backend, se pueden ejecutar las pruebas automáticas incluidas en el proyecto.

Desde PowerShell:

```powershell
cd "03 - DESARROLLO\backend"
.\mvnw.cmd test
```

Es necesario tener instalado JDK 21 o superior.

Estas pruebas comprueban:

- La creación de las 9 tablas y la carga de datos.
- La conexión con la base de datos.
- Las operaciones CRUD de categorías y productos.
- Las validaciones y restricciones del stock.
- Los filtros, la paginación y la gestión de errores.

**Resultado esperado:**

```text
Tests run: 23, Failures: 0, Errors: 0
BUILD SUCCESS
```

## 8. Finalizar la comprobación

Una vez terminadas las pruebas, se pueden detener los contenedores desde PowerShell:

```powershell
cd "05 - INFRAESTRUCTURA"
docker compose down
```

Este comando detiene y elimina los contenedores, pero conserva los datos almacenados en el volumen de PostgreSQL.

## 9. Resultado del Sprint 1

El Sprint 1 deja implementados y comprobables los siguientes elementos:

- Modelo de base de datos PostgreSQL con 9 tablas.
- Scripts SQL de creación y datos de ejemplo.
- Backend Java con Spring Boot.
- API REST de categorías y productos.
- Validaciones y gestión de errores.
- Configuración de Docker Compose.
- Variables de entorno y perfiles de desarrollo y producción.
- Pruebas automáticas y colección de Postman.
