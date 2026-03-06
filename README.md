# Prueba Tecnica Practica - Senior Desarrollador Java -  client-account-movement-ms

Proyecto Java en Arquitectura de Microservicios.
Dos microservicios independientes con comunicacion asincrona desarrollados en Java 21 con Spring Boot 3.5.11, cada uno persistiendo la data en su propia base de datos PostgreSQL, empleando RabbitMQ para la comunicacion asincrona entre los 2 microservicios.
Para el despliegue se emplearon contenedores Docker para: los 2 microservicios (PersonClientms y AccountMovementms), las bases de datos independientes (postgres-clients y postgres-accounts) y la cola de mensajeria RabbitMQ.

## Stack Tecnologico

- Java 21
- Spring Boot 3.5.11
- PostgreSQL 15
- RabbitMQ
- Docker
- Lombok
- Spring Data JPA

## Estructura del Proyecto

| Artefacto | Descripcion |
|-----------------|-------------|
| PersonClientms | Microservicio de Clientes (Puerto 8081): Gestion de personas y clientes. Publica eventos en RabbitMQ al crear/actualizar clientes. |
| AccountMovementms | Microservicio de Cuentas y Movimientos (Puerto 8080): Gestion de cuentas, movimientos y reportes. Consume eventos de clientes via RabbitMQ. |
| docker-compose.yml | Orquestacion de contenedores |
| BaseDatos.sql | Script de base de datos |
| Devsu Test.postman_collection.json | Coleccion postman de pruebas |
| README.md | Archivo README con documentacion e indicaciones para el despliegue |

## Despliegue con Docker

### Pre Requisitos

- Tener "Docker Desktop" instalado y ejecutandose.

### Instrucciones

1. Clonar el repositorio:
```bash
git clone https://github.com/Devgmfa/client-account-movement-ms

cd client-account-movement-ms
```

2. Levantar todos los servicios:
```bash
docker-compose up --build
```

- Esto levanta 5 contenedores:

| Contenedor | Descripcion | Puerto |
|------------|-------------|--------|
| postgres-clients | Base de datos de clientes | 5432 |
| postgres-accounts | Base de datos de cuentas | 5433 |
| rabbitmq | Cola de mensajeria | 5672, Admin web: 15672 |
| ms-person-client | Microservicio de clientes | 8081 |
| ms-account-movement | Microservicio de cuentas | 8080 |


3. Validar que los servicios esten corriendo:
- Validacion para ms-person-client:
```bash
curl http://localhost:8081/api/clientes
```
- Validacion para ms-account-movement:
```bash
curl http://localhost:8080/api/cuentas
```

4. Para detener los servicios y eliminar los 5 contenedores levantados en el paso 2:
```bash
docker-compose down
```

## Endpoints

### PersonClientms (Puerto 8081)

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/clientes | Listar clientes |
| POST | /api/clientes | Crear cliente |
| GET | /api/clientes/{id} | Obtener cliente por ID |
| PUT | /api/clientes/{id} | Actualizar cliente |
| DELETE | /api/clientes/{id} | Eliminar cliente |

### AccountMovementms (Puerto 8080)

#### Endpoints cuentas:

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | /api/cuentas | Crear cuenta |
| GET | /api/cuentas | Listar cuentas |
| GET | /api/cuentas/{id} | Obtener cuenta por ID |
| PUT | /api/cuentas/{id} | Actualizar cuenta |

#### Endpoints movimientos:

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/movimientos | Listar movimientos |
| GET | /api/movimientos/{id} | Obtener movimiento por ID |
| PUT | /api/movimientos/{id} | Actualizar movimiento |
| POST | /api/movimientos | Crear movimiento |

#### Endpoint Reporte:

| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | /api/reportes | Reporte de estado de cuenta |

##### Parámetros del Reporte

```bash
GET /api/reportes?cliente={clientId}&fechaDesde={yyyy-MM-dd}&fechaHasta={yyyy-MM-dd}
```

Ejemplo:
```bash
curl -X GET "http://localhost:8080/api/reportes?cliente=CL2&fechaDesde=2026-03-01&fechaHasta=2026-03-31"
```


## Pruebas

### Prueba Unitaria
-  En PersonClientms: ClientServiceImplTest

Para ejecutar la prueba:
```bash
cd PersonClientms
mvn test
```

### Prueba de Integración
- En AccountMovementms: MovementIntegrationTest  (Emplea application.yml independiente con H2 en memoria y MockMvc)

Para ejecutar las pruebas:
```bash
cd AccountMovementms
mvn test
```

## Datos de Prueba

La aplicación carga datos iniciales automáticamente al arrancar. Consultar `BaseDatos.sql` para ver el detalle.
