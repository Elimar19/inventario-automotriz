# 🚗 Sistema de Inventario Automotriz

Sistema completo de gestión de inventario de vehículos y agencias desarrollado con Java Spring Boot y React.

## 📋 Tabla de Contenidos

- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Ejecución](#instalación-y-ejecución)
- [Acceso al Sistema](#acceso-al-sistema)
- [Funcionalidades](#funcionalidades)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [API Documentation](#api-documentation)

## 🛠 Tecnologías

### Backend
- Java 17
- Spring Boot 3.x
- Spring Security (Autenticación Básica)
- Spring Data JPA
- PostgreSQL 15
- Swagger/OpenAPI 3.0
- Maven

### Frontend
- React 18
- Vite
- Axios
- React Router

### Infraestructura
- Docker
- Docker Compose
- PostgreSQL (Dockerizado)

## 📦 Requisitos Previos

- [Docker](https://www.docker.com/get-started) instalado
- [Docker Compose](https://docs.docker.com/compose/install/) instalado
- Puertos disponibles: 5432 (PostgreSQL), 8080 (Backend), 5173 (Frontend)

## 🚀 Instalación y Ejecución

### 1. Clonar el repositorio

```bash
git clone <URL_DEL_REPOSITORIO>
cd RetoFullstack
```

### 2. Levantar todo el ecosistema con Docker Compose

```bash
docker-compose up --build
```

Este comando:
- Construye las imágenes de Docker para backend y frontend
- Levanta PostgreSQL con persistencia de datos
- Inicia el backend en el puerto 8080
- Inicia el frontend en el puerto 5173
- Configura la red interna para comunicación entre servicios

### 3. Esperar a que los servicios estén listos

El backend puede tardar unos segundos en iniciar mientras se conecta a PostgreSQL. Verás en los logs:

```
inventario_backend | Started InventarioAutosApplication in X.XXX seconds
```

## 🌐 Acceso al Sistema

| Servicio | URL | Descripción |
|----------|-----|-------------|
| **Frontend** | http://localhost:5173 | Interfaz de usuario React |
| **Backend API** | http://localhost:8080 | API REST |
| **Swagger UI** | http://localhost:8080/swagger-ui.html | Documentación interactiva de la API |
| **PostgreSQL** | localhost:5432 | Base de datos (acceso interno) |

### 🔐 Credenciales

- **Usuario**: `admin`
- **Contraseña**: `admin123`

## ✨ Funcionalidades

### Gestión de Agencias
- ✅ Crear, leer, actualizar y eliminar agencias
- ✅ Registro de nombre, ubicación y medios de pago
- ✅ Vinculación con vehículos

### Gestión de Vehículos
- ✅ CRUD completo de vehículos
- ✅ Campos técnicos: modelo, año, motor, cilindrada, título, descripción
- ✅ Precios de venta y alquiler en USD y VES (Bolívares)
- ✅ Carga y visualización de imágenes
- ✅ Asociación con agencias

### Características Técnicas
- ✅ Autenticación con Spring Security
- ✅ Validación de datos de entrada
- ✅ Manejo global de excepciones
- ✅ Respuestas JSON estructuradas
- ✅ Documentación automática con Swagger
- ✅ Persistencia de datos con volúmenes Docker
- ✅ Tests de integración

## 📁 Estructura del Proyecto

```
RetoFullstack/
├── backend/                    # Aplicación Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/automotriz/inventario_autos/
│   │   │   │       ├── config/         # Configuración (Security, CORS, Swagger)
│   │   │   │       ├── controller/     # Controladores REST
│   │   │   │       ├── entity/         # Entidades JPA
│   │   │   │       ├── exception/      # Manejo de excepciones
│   │   │   │       ├── repository/     # Repositorios JPA
│   │   │   │       └── service/        # Lógica de negocio
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/                       # Tests de integración
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                   # Aplicación React
│   ├── src/
│   │   ├── api/               # Configuración de Axios
│   │   ├── components/        # Componentes reutilizables
│   │   ├── pages/             # Páginas principales
│   │   └── App.jsx
│   ├── Dockerfile
│   └── package.json
│
├── uploads/                    # Almacenamiento de imágenes (volumen)
├── docker-compose.yml          # Orquestación de servicios
└── README.md
```

## 📚 API Documentation

### Endpoints Principales

#### Agencias
- `GET /agencias` - Listar todas las agencias
- `GET /agencias/{id}` - Obtener agencia por ID
- `POST /agencias` - Crear nueva agencia
- `PUT /agencias/{id}` - Actualizar agencia
- `DELETE /agencias/{id}` - Eliminar agencia

#### Vehículos
- `GET /vehiculos` - Listar todos los vehículos
- `GET /vehiculos/{id}` - Obtener vehículo por ID
- `POST /vehiculos` - Crear nuevo vehículo
- `PUT /vehiculos/{id}` - Actualizar vehículo
- `DELETE /vehiculos/{id}` - Eliminar vehículo

#### Archivos
- `POST /api/files/upload` - Subir imagen
- `GET /uploads/{filename}` - Obtener imagen

Para más detalles, visita la documentación interactiva en **Swagger UI**: http://localhost:8080/swagger-ui.html

## 🧪 Ejecutar Tests

```bash
# Entrar al contenedor del backend
docker exec -it inventario_backend bash

# Ejecutar tests
./mvnw test
```

## 🛑 Detener el Sistema

```bash
# Detener contenedores
docker-compose down

# Detener y eliminar volúmenes (CUIDADO: elimina datos de la BD)
docker-compose down -v
```

## 🔧 Desarrollo Local (Sin Docker)

### Backend
```bash
cd backend
./mvnw spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## 📝 Notas

- Los datos de PostgreSQL persisten en un volumen Docker (`postgres_data`)
- Las imágenes se almacenan en el directorio `./uploads`
- El backend usa autenticación básica (Basic Auth)
- CORS está configurado para permitir el frontend en localhost:5173

## 👨‍💻 Autor

Desarrollado como parte del Reto Técnico Fullstack Developer (Java/React)

## 📄 Licencia

Este proyecto fue creado con fines educativos y de evaluación técnica.
