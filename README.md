# Consultorio Dental API - Backend

Sistema backend y API REST desarrollado con **Java 21**, **Spring Boot 3** y **MariaDB** para la gestión integral de citas odontológicas de un consultorio dental.

---

## 📋 Tecnologías Utilizadas

- **Lenguaje:** Java 21 (LTS)
- **Framework:** Spring Boot 3.3.4
- **Persistencia:** Spring Data JPA / Hibernate
- **Controlador de Base de Datos:** MariaDB Java Client (`mariadb-java-client`) 3.4.1
- **Validación:** Jakarta Bean Validation (`spring-boot-starter-validation`)
- **Gestor de Construcción:** Maven con Maven Wrapper (`mvnw` / `mvnw.cmd`) incluido
- **Pruebas de API:** Postman Collection v2.1
- **Control de Versiones:** Git & GitHub

---

## 🗄️ Estructura de la Base de Datos

El sistema se conecta a la base de datos MariaDB existente llamada `consultorio`, utilizando la tabla `citas`:

| Campo | Tipo SQL | Mapeo Java | Restricciones / Reglas |
| :--- | :--- | :--- | :--- |
| `id` | `INT(11)` | `Long` | Clave primaria, autoincremental |
| `fecha_cita` | `DATE` | `LocalDate` | Obligatorio, formato `YYYY-MM-DD` |
| `hora_cita` | `TIME` | `LocalTime` | Obligatorio, formato `HH:mm:ss` o `HH:mm` |
| `paciente` | `VARCHAR(100)` | `String` | Obligatorio, máximo 100 caracteres |
| `estado` | `ENUM` | `String` | Obligatorio, únicamente `'pendiente'` o `'atendido'` |
| `monto` | `DECIMAL(10,2)`| `BigDecimal` | Obligatorio, no negativo (`>= 0.00`) |

> 🔒 **Integridad de Datos Garantizada:** La propiedad `spring.jpa.hibernate.ddl-auto=none` está configurada para asegurar que Hibernate nunca altere, modifique ni borre la tabla ni los 20 registros iniciales existentes.

---

## 🚀 Endpoints de la API REST

Prefijo base: `http://localhost:8080/api/citas`

| Método | Ruta | Código HTTP | Descripción |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/citas` | `200 OK` | Listar todas las citas registradas |
| **GET** | `/api/citas/{id}` | `200 OK` / `404 Not Found` | Buscar una cita específica por su identificador |
| **POST** | `/api/citas` | `201 Created` / `400 Bad Request` | Registrar una nueva cita con validación |
| **PUT** | `/api/citas/{id}` | `200 OK` / `404 Not Found` / `400 Bad Request` | Actualizar los datos de una cita existente |
| **DELETE** | `/api/citas/{id}` | `200 OK` / `404 Not Found` | Eliminar una cita por su identificador |

### Ejemplos de Cargas JSON

#### 1. Registrar Cita (POST `/api/citas`):
```json
{
  "fecha_cita": "2026-11-15",
  "hora_cita": "10:30:00",
  "paciente": "Javier Morales",
  "estado": "pendiente",
  "monto": 140.00
}
```

#### 2. Respuesta Correcta (201 Created):
```json
{
  "id": 21,
  "fecha_cita": "2026-11-15",
  "hora_cita": "10:30:00",
  "paciente": "Javier Morales",
  "estado": "pendiente",
  "monto": 140.00
}
```

#### 3. Respuesta ante Datos Inválidos (400 Bad Request):
```json
{
  "timestamp": "2026-10-27T10:45:23",
  "status": 400,
  "error": "Bad Request",
  "mensaje": "Error en la validación de los datos enviados",
  "ruta": "/api/citas",
  "errores": {
    "paciente": "El nombre del paciente es obligatorio",
    "estado": "El estado únicamente puede ser 'pendiente' o 'atendido'",
    "monto": "El monto no puede ser negativo"
  }
}
```

#### 4. Respuesta cuando una cita no existe (404 Not Found):
```json
{
  "timestamp": "2026-10-27T10:44:21",
  "status": 404,
  "error": "Not Found",
  "mensaje": "No se encontró la cita con el ID: 999",
  "ruta": "/api/citas/999"
}
```

---

## 🛠️ Configuración de Conexión y Credenciales

El archivo `src/main/resources/application.properties` viene preconfigurado para conectarse de forma nativa a MariaDB local:

```properties
spring.datasource.url=jdbc:mariadb://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:consultorio}?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=${DB_USER:root}
spring.datasource.password=${DB_PASSWORD:}
```

### ¿Cómo personalizar las credenciales sin exponerlas en GitHub?

Tienes 2 opciones seguras:

1. **Variables de Entorno (Recomendado para producción o terminal):**
   ```powershell
   $env:DB_USER="tu_usuario"
   $env:DB_PASSWORD="tu_password"
   ```

2. **Archivo local privado:**
   Crea una copia del archivo `application-local.properties.example` y nómbrala `application-local.properties` con tus credenciales. Este archivo ya está incluido en `.gitignore` para no ser publicado en GitHub.

---

## 💻 Instrucciones para Visual Studio Code

### Paso 1: Abrir la carpeta del proyecto
1. Inicia **Visual Studio Code**.
2. Ve al menú superior: `Archivo` -> `Abrir carpeta...` (o `File` -> `Open Folder...`).
3. Selecciona la carpeta `consultorio-backend`.

### Paso 2: Extensiones recomendadas en VS Code
Para la mejor experiencia de desarrollo y autocompletado en Java y Spring Boot, instala estas extensiones desde la pestaña de Extensiones (`Ctrl + Shift + X`):
- **Extension Pack for Java** (de Microsoft)
- **Spring Boot Extension Pack** (de VMware)

### Paso 3: Ejecutar el Servidor
Puedes iniciar la aplicación de dos formas:

- **Opción A (Desde la Terminal integrada de VS Code):**
  Abre la terminal en VS Code (`Ctrl + ñ` o `Terminal` -> `Nueva terminal`) y ejecuta:
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```

- **Opción B (Directo desde VS Code):**
  Abre el archivo `src/main/java/com/consultorio/ConsultorioApplication.java` y haz clic en el botón **Run** (o `Ejecutar`) que aparece sobre el método `main`.

Cuando veas en la consola:
```text
Started ConsultorioApplication in X.XXX seconds
```
El servidor estará activo y escuchando en el puerto `8080`.

---

## 🧪 Pruebas con Postman

El proyecto incluye la colección lista para importar en la ruta:
`postman/Consultorio.postman_collection.json`

### Pasos para importar y ejecutar en Postman:
1. Abre **Postman**.
2. En la barra superior izquierda, haz clic en el botón **Import** (o `Importar`).
3. Arrastra el archivo `postman/Consultorio.postman_collection.json` o haz clic en **Choose Files** y selecciona dicho archivo dentro de tu carpeta de trabajo.
4. Verás aparecer la colección **Consultorio Dental API** con 9 peticiones configuradas:
   1. `1. Listar todas las citas` (Comprueba las 20 citas existentes y código 200)
   2. `2. Buscar cita por ID existente` (Comprueba ID 1 y código 200)
   3. `3. Buscar cita por ID inexistente (404 Not Found)`
   4. `4. Registrar nueva cita (201 Created)`
   5. `5. Registrar cita con validaciones fallidas (400 Bad Request)`
   6. `6. Actualizar cita existente (200 OK)`
   7. `7. Actualizar cita inexistente (404 Not Found)`
   8. `8. Eliminar cita (200 OK)`
   9. `9. Eliminar cita inexistente (404 Not Found)`
5. Cada petición cuenta con **Tests automáticos** en JavaScript integrados que verifican códigos de estado HTTP y formatos de respuesta. Puedes ejecutarlas una por una o correr la colección completa usando el **Collection Runner**.

---

## 📦 Ejecución de Pruebas Automatizadas en Terminal

Para correr las pruebas unitarias y de integración del proyecto:
```powershell
.\mvnw.cmd test
```

Para generar el archivo ejecutable `.jar`:
```powershell
.\mvnw.cmd clean package
```
El archivo JAR ejecutable se generará en `target/consultorio-backend-1.0.0.jar`.

---

## 🐙 Guía para Publicar en GitHub

El proyecto ya tiene `.gitignore` configurado para no subir archivos de compilación ni credenciales locales.

Sigue estos pasos en la terminal para subir tu proyecto al repositorio público `consultorio-backend`:

### 1. Crear el repositorio en GitHub
1. Ingresa a tu cuenta de [GitHub](https://github.com/).
2. Haz clic en el botón verde **New** (Nuevo repositorio).
3. En **Repository name**, escribe: `consultorio-backend`.
4. Selecciona **Public** (Público).
5. **IMPORTANTE:** No marques las casillas de "Add a README file", ni ".gitignore", ni licencia (ya los tenemos creados localmente).
6. Haz clic en **Create repository**.

### 2. Conectar y subir desde la terminal local
En la terminal de la carpeta `consultorio-backend`, ejecuta los siguientes comandos reemplazando `TU_USUARIO_GITHUB` por tu nombre de usuario real:

```powershell
# 1. Inicializar git si aún no está inicializado
git init

# 2. Agregar todos los archivos al seguimiento
git add .

# 3. Crear el primer commit
git commit -m "feat: implementacion completa del backend del consultorio dental con Spring Boot y MariaDB"

# 4. Establecer la rama principal como main
git branch -M main

# 5. Vincular con tu repositorio de GitHub (reemplaza TU_USUARIO_GITHUB con tu usuario)
git remote add origin https://github.com/TU_USUARIO_GITHUB/consultorio-backend.git

# 6. Subir los archivos a GitHub
git push -u origin main
```

---

## 👨‍🏫 Resumen de Cumplimiento de Requerimientos

- [x] Conexión a MariaDB `consultorio` sin alterar la tabla `citas` ni los 20 registros iniciales.
- [x] Backend implementado en Java 21 con Spring Boot 3 y Maven.
- [x] Arquitectura en capas limpia: Modelo, Repositorio JPA, Servicio, Controlador REST, DTOs y Manejo Global de Excepciones.
- [x] Implementación completa de las 5 rutas requeridas: GET (todas), GET (por id), POST, PUT, DELETE.
- [x] Validación estricta de campos obligatorios, estado (`pendiente`/`atendido`) y monto no negativo.
- [x] Códigos de estado HTTP adecuados: 200 OK, 201 Created, 400 Bad Request, 404 Not Found.
- [x] Colección de Postman importable con pruebas automatizadas (`postman/Consultorio.postman_collection.json`).
- [x] Archivo `.gitignore` que protege credenciales y temporales.
- [x] Proyecto compilado, probado y listo para entrega.
