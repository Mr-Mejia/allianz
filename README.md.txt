# Sistema de Gestión de Solicitudes de Servicio

Este proyecto implementa una solución full stack para gestionar solicitudes de servicio de clientes, incluyendo creación, consulta, actualización, listado con filtros y procesamiento en lote opcional mediante Spring Batch. [file:1]

## Arquitectura

- **Backend**: Spring Boot (REST API), Spring Data JPA, Bean Validation, manejo global de excepciones, Swagger/OpenAPI y Spring Batch opcional. [file:1][web:23]  
- **Frontend**: Angular SPA, con módulo para crear solicitudes, listado con filtros y detalle editable. [file:1]  
- **Base de datos**: H2 en memoria para la prueba (puede adaptarse fácilmente a PostgreSQL/MySQL). [web:24]  

Flujo general:  
`Angular (HTTP) → API REST Spring Boot → Servicio → Repositorio JPA → Base de datos`. [file:1][web:23]  

## Modelo de dominio

Entidad principal `Solicitud`: [file:1]  

- `id` (autogenerado)  
- `titulo`  
- `descripcion`  
- `categoria`  
- `estado` (`Nuevo`, `En_Proceso`, `Cerrado`)  
- `fechaCreacion`  
- `fechaActualizacion`  

El backend expone operaciones CRUD y filtros a través de DTOs y controladores REST. [file:1]  

## Endpoints principales

Base URL por defecto: `http://localhost:8080/api/solicitudes`. [file:1]  

- `POST /api/solicitudes`  
  - Crea una nueva solicitud. [file:1]  
- `PUT /api/solicitudes/{id}`  
  - Actualiza una solicitud existente por identificador. [file:1]  
- `GET /api/solicitudes/{id}`  
  - Devuelve el detalle de una solicitud. [file:1]  
- `GET /api/solicitudes`  
  - Lista solicitudes con filtros opcionales: `estado`, `categoria`, `fechaDesde`, `fechaHasta`, `page`, `size`. [file:1]  

Swagger UI/OpenAPI disponible en: `http://localhost:8080/swagger-ui/index.html` (según configuración de Springdoc). [file:1][web:23]  

## Requisitos previos

### Backend

- Java 17+ instalado y en el `PATH`. [web:23]  
- Maven 3.8+ instalado y en el `PATH`. [web:31]  

### Frontend

- Node.js 18+ instalado. [web:24]  
- NPM 9+ (incluido con Node). [web:24]  
- Angular CLI 16+ instalado globalmente:  
  - `npm install -g @angular/cli` [web:24]  

## Estructura del repositorio

- `/backend-solicitudes/` – API REST con Spring Boot. [file:1]  
- `/frontend-solicitudes/` – Aplicación Angular. [file:1]  
- `/postman/solicitudes-api.postman_collection.json` – Colección de pruebas de API. [file:1]  

---

## Ejecución del Backend (Spring Boot)

A continuación se listan comandos estándar por sistema operativo usando Maven (sin depender de un IDE). [web:23][web:31]  

### 1. Construir el backend

Desde la carpeta `backend-solicitudes/`:

- **Windows, macOS y Linux (terminal/powershell/bash)**  
mvn clean package

Este comando compila el proyecto, ejecuta tests y genera un `jar` ejecutable en `target/`. [web:31]  

Si se desea saltar tests (solo para desarrollo local):
mvn clean package -DskipTests


### 2. Ejecutar la aplicación (Spring Boot)

#### Opción A: Ejecutar con Maven

- **Windows, macOS y Linux**  
  Dentro de `backend-solicitudes/`:
mvn spring-boot:run


La API quedará disponible en `http://localhost:8080`. [web:23]  

#### Opción B: Ejecutar el JAR

Tras `mvn clean package`, en `backend-solicitudes/target/` tendrás un archivo similar a: `backend-solicitudes-0.0.1-SNAPSHOT.jar`. [web:31]  

- **Windows (CMD o PowerShell)**  
java -jar target\backend-solicitudes-0.0.1-SNAPSHOT.jar


- **macOS / Linux (bash/zsh)**  
java -jar target/backend-solicitudes-0.0.1-SNAPSHOT.jar

### 3. Variables y configuración básica

Por defecto la aplicación usa H2 en memoria; no requiere configuración adicional para la prueba. [web:24]  

Variables típicas que pueden ajustarse en `application.yml` o como variables de entorno: [web:23]  

- `server.port` – Puerto HTTP (por defecto 8080).  
- Propiedades de base de datos si se cambia a PostgreSQL/MySQL (`spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password`).  

---

## Ejecución del Frontend (Angular)

Todos los comandos se ejecutan desde la carpeta `frontend-solicitudes/`. [web:24]  

### 1. Instalación de dependencias

- **Windows, macOS y Linux**
npm install


Este comando descarga todas las dependencias definidas en `package.json`. [web:24]  

### 2. Servir en modo desarrollo

- **Windows, macOS y Linux**
npm start

o, con Angular CLI explícito:
ng serve --open


La aplicación quedará disponible en `http://localhost:4200`. [web:24]  

### 3. Build de producción

- **Windows, macOS y Linux**
npm run build
o
ng build --configuration production

Esto genera los archivos estáticos en `dist/frontend-solicitudes/`. [web:24]  

---

## Ejecución de pruebas automatizadas

### Backend (JUnit + Mockito)

Dentro de `backend-solicitudes/`:
mvn test


Este comando ejecuta todas las pruebas unitarias y de integración configuradas. [file:1][web:23]  

### Frontend (Karma + Jasmine)

Dentro de `frontend-solicitudes/`:
npm test


Este comando lanza las pruebas de Angular con Karma/Jasmine según la configuración del proyecto. [web:24]  

---

## Ejemplos básicos de llamadas a la API

### Crear una solicitud

- **Método**: `POST`  
- **URL**: `http://localhost:8080/api/solicitudes`  
- **Body (JSON)**:  
{
"titulo": "Incidencia en plataforma",
"descripcion": "Error al intentar autenticar el usuario.",
"categoria": "Soporte",
"estado": "Nuevo"
}
[file:1]  

### Listar solicitudes con filtros

- **Método**: `GET`  
- **URL**:  
`http://localhost:8080/api/solicitudes?estado=Nuevo&categoria=Soporte&page=0&size=10` [file:1]  

---

## Evidencia de uso de IA generativa

En este README se resumen los usos relevantes de IA generativa que apoyaron el desarrollo. [file:1]  

### Uso 1: Estandarización de comandos de ejecución

- **Prompt utilizado** (ejemplo para documentar en la versión final):  
> “Genera un README para un proyecto full stack con backend Spring Boot y frontend Angular, incluyendo comandos de ejecución estandarizados por sistema operativo (Windows, macOS y Linux).” [file:1]  
- **Razón de uso**: Asegurar una documentación homogénea y clara para diferentes sistemas operativos. [file:1]  
- **Resultado obtenido**: Lista de comandos Maven, Java y NPM/Angular CLI aplicables en entornos Windows, macOS y Linux que fue adaptada y revisada manualmente. [file:1][web:23][web:24]  

### Verificación de calidad del contenido generado

- Revisión manual de comandos para garantizar que compilen, ejecuten y testeen proyectos estándar de Spring Boot y Angular usando Maven y Angular CLI. [web:23][web:24]  
- Ajuste de textos para alinearlos con los requerimientos de la prueba: endpoints solicitados, modelo `Solicitud` y evidencia de uso de IA en el README. [file:1]  



