# Sistema de Gestión de Tareas

Sistema completo de gestión de tareas desarrollado con Spring Boot, JPA y Vue.js.

## Características

- ✅ CRUD completo de tareas
- ✅ Filtrado por estado y prioridad
- ✅ Búsqueda por palabras clave
- ✅ Validación de datos
- ✅ Interfaz responsiva moderna
- ✅ API RESTful documentada
- ✅ Base de datos MySQL

## Tecnologías

### Backend
- Java 17
- Spring Boot 3.2.x
- Spring Data JPA
- MySQL 8.0
- Maven

### Frontend
- Vue.js 3
- TypeScript
- Bootstrap 5
- Axios

## Requisitos Previos

- Java 17 JDK
- Node.js 18+
- MySQL 8.0
- Maven 3.8+

## Instalación

### 1. Clonar repositorio
```bash
git clone https://github.com/keinerricardo98-arch/task-management-system.git
cd task-management-system
2. Configurar base de datos
sql
CREATE DATABASE taskdb;
3. Configurar aplicación
Editar src/main/resources/application.properties:

properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
4. Ejecutar backend
bash
cd backend
mvn spring-boot:run
5. Ejecutar frontend
bash
cd frontend
npm install
npm run serve
API Endpoints
Método	Endpoint	Descripción
GET	/api/tasks	Obtener todas las tareas
GET	/api/tasks/{id}	Obtener tarea por ID
POST	/api/tasks	Crear nueva tarea
PUT	/api/tasks/{id}	Actualizar tarea
DELETE	/api/tasks/{id}	Eliminar tarea
GET	/api/tasks/status/{status}	Filtrar por estado
GET	/api/tasks/search?keyword={}	Buscar tareas
Estructura del Proyecto
text
task-management-system/
├── backend/
│   ├── src/main/java/com/taskmanager/
│   │   ├── controller/     # Controladores REST
│   │   ├── entity/         # Entidades JPA
│   │   ├── repository/     # Repositorios Spring Data
│   │   ├── service/        # L
