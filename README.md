# BarberBooking

API REST para la gestión de clientes, barberos y citas de una barbería, desarrollada con Java y Spring Boot.

## Características

- Gestión de clientes: registrar, consultar, actualizar y eliminar.
- Gestión de barberos: registrar, consultar, actualizar y eliminar.
- Gestión de citas: registrar, consultar, reprogramar, cancelar, completar y eliminar.
- Validación de datos mediante Bean Validation.
- Identificadores UUID.
- Persistencia relacional con PostgreSQL.
- Manejo centralizado de excepciones.
- Validación de disponibilidad de los barberos.
- Contenerización mediante Docker.

## Tecnologías

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot 3.5.7 | Framework backend |
| Spring Web | API REST |
| Spring Data JPA | Persistencia |
| Hibernate | ORM |
| PostgreSQL 18 | Base de datos |
| Maven | Gestión de dependencias y construcción |
| Docker | Contenerización |
| Docker Compose | Orquestación del servicio |
| Jakarta Bean Validation | Validación de datos |

## Arquitectura

El proyecto está organizado siguiendo los principios de arquitectura hexagonal (Ports and Adapters) y Domain-Driven Design (DDD).

```text
src/
└── main/
    ├── java/
    │   └── com/rabb/barberbooking/
    │       ├── application/
    │       │   ├── exception/
    │       │   ├── port/
    │       │   │   ├── in/
    │       │   │   └── out/
    │       │   └── service/
    │       │
    │       ├── domain/
    │       │   ├── enums/
    │       │   └── model/
    │       │
    │       ├── infrastructure/
    │       │   ├── config/
    │       │   ├── persistence/
    │       │   └── web/
    │       │       ├── controller/
    │       │       ├── dto/
    │       │       ├── exception/
    │       │       └── mapper/
    │       │
    │       └── BarberBookingApplication.java
    │
    └── resources/
        └── application.yml

Dockerfile
docker-compose.yml
esquema.sql
pom.xml
```

### Responsabilidades de las capas

- **Domain:** contiene los modelos y reglas fundamentales del negocio.
- **Application:** define los casos de uso, puertos y servicios que coordinan las operaciones.
- **Infrastructure:** implementa los adaptadores de persistencia, controladores REST, configuración y manejo de excepciones.

La capa de dominio y aplicación no debe depender directamente de los detalles tecnológicos de infraestructura.

## Requisitos previos

Antes de ejecutar el proyecto, necesitas:

- JDK 21.
- Maven 3.9 o superior.
- PostgreSQL 18.
- Docker y Docker Compose (para ejecución contenerizada).

## Configuración de la base de datos

1. Crea una base de datos PostgreSQL.
2. Ejecuta el script `esquema.sql` sobre la base de datos para crear las tablas, restricciones e índices.
3. Configura las variables de entorno.

Ejemplo de archivo `.env`:

```env
DB_URL=jdbc:postgresql://HOST:PORT/DATABASE?sslmode=require
DB_USERNAME=YOUR_USERNAME
DB_PASSWORD=YOUR_PASSWORD
```

Reemplaza los valores de ejemplo por las credenciales de tu instancia PostgreSQL.

**Importante:** no compartas ni subas el archivo `.env` al repositorio. Las credenciales deben mantenerse privadas.

La aplicación utiliza `ddl-auto: validate`, por lo que Hibernate valida el esquema existente en lugar de crearlo automáticamente.

## Ejecución local

Clona el repositorio:

```bash
git clone https://github.com/rberriob-1432/baberbooking.git
cd baberbooking
```

Compila el proyecto:

```bash
mvn clean package
```

Carga las variables de entorno en Linux:

```bash
set -a
source .env
set +a
```

Ejecuta la aplicación:

```bash
mvn spring-boot:run
```

La API estará disponible en:

```text
http://localhost:8080
```

## Ejecución con Docker

Primero, asegúrate de tener configurado el archivo `.env` y de que PostgreSQL sea accesible desde el contenedor.

Construye el proyecto:

```bash
mvn clean package -DskipTests
```

Construye y ejecuta el contenedor:

```bash
docker compose up --build -d
```

Consulta los registros:

```bash
docker compose logs -f
```

Detén el servicio:

```bash
docker compose down
```

La API estará disponible en:

```text
http://localhost:8080
```

## Endpoints REST

Todos los endpoints utilizan el prefijo:

```text
/api/v1
```

### Clientes

Base: `/api/v1/clientes`

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/` | Registrar cliente |
| GET | `/` | Consultar todos los clientes |
| GET | `/{id}` | Consultar cliente por ID |
| PUT | `/{id}` | Actualizar cliente |
| DELETE | `/{id}` | Eliminar cliente |

Ejemplo de registro:

```json
{
  "nombre": "Carlos Pérez",
  "telefono": "3001234567",
  "email": "carlos@example.com"
}
```

### Barberos

Base: `/api/v1/barberos`

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/` | Registrar barbero |
| GET | `/` | Consultar todos los barberos |
| GET | `/{id}` | Consultar barbero por ID |
| PUT | `/{id}` | Actualizar barbero |
| DELETE | `/{id}` | Eliminar barbero |

Ejemplo de registro:

```json
{
  "nombre": "Andrés Gómez",
  "telefono": "3019876543"
}
```

### Citas

Base: `/api/v1/citas`

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/` | Registrar cita |
| GET | `/` | Consultar todas las citas |
| GET | `/{id}` | Consultar cita por ID |
| PATCH | `/{id}/reprogramar` | Reprogramar cita |
| PATCH | `/{id}/cancelar` | Cancelar cita |
| PATCH | `/{id}/completar` | Completar cita |
| DELETE | `/{id}` | Eliminar cita |

Ejemplo de registro:

```json
{
  "clienteId": "UUID_DEL_CLIENTE",
  "barberoId": "UUID_DEL_BARBERO",
  "fechaHora": "2027-01-15T10:30:00"
}
```

Ejemplo de reprogramación:

```json
{
  "nuevaFechaHora": "2027-01-15T11:30:00"
}
```

### Estados de una cita

Una cita puede tener los siguientes estados:

| Estado | Descripción |
|---|---|
| PROGRAMADA | Cita registrada y pendiente |
| CANCELADA | Cita cancelada |
| COMPLETADA | Servicio realizado |

### Reglas de negocio

- Una cita debe tener un cliente y un barbero existentes.
- La fecha y hora de una cita deben ser futuras.
- Un barbero no puede tener dos citas programadas en la misma fecha y hora.
- Las citas solamente pueden reprogramarse, cancelarse o completarse cuando su estado permite la operación.
- La base de datos restringe la eliminación de clientes y barberos relacionados con citas.

## Base de datos

El esquema relacional está definido en `esquema.sql` e incluye las siguientes tablas:

- `clientes`
- `barberos`
- `citas`

Las citas mantienen relaciones mediante claves foráneas con clientes y barberos. También existen índices para optimizar consultas y una restricción de unicidad parcial para evitar reservas duplicadas del mismo barbero en un horario programado.

## Manejo de errores

La API cuenta con un mecanismo centralizado de manejo de excepciones y una estructura común de respuesta para errores.

Se contemplan situaciones como:

- Recursos inexistentes.
- Conflictos de disponibilidad.
- Datos de entrada inválidos.
- Errores de validación.

## Estado del proyecto

El backend cuenta con la estructura principal de dominio, aplicación e infraestructura, además de los endpoints REST y la configuración de persistencia y ejecución con Docker.

La documentación de pruebas automatizadas y la colección de Postman podrán incorporarse conforme avance el proyecto.

## Autor

**Raul Berrio**

Repositorio: https://github.com/rberriob-1432/baberbooking
