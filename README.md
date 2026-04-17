# hexa-microservices-platform

Backend de **microservicios** con **Java 21**, **Spring Boot 3** y **Spring Cloud**, orientado a **escalabilidad** y **desacoplamiento**.

## Qué incluye

| Aspecto | Implementación |
|--------|----------------|
| Microservicios | `eureka-server`, `user-service`, `order-service` |
| Arquitectura hexagonal | Puertos (in/out), dominio, adaptadores (HTTP, JPA, Feign) en cada servicio de negocio |
| Comunicación entre servicios | Registro en **Eureka**; **OpenFeign** + **LoadBalancer** desde `order-service` hacia `user-service` |
| Datos | **PostgreSQL** (una base por servicio) |
| Contenedores | **Docker** + **Docker Compose** |

> **Estado:** el proyecto es una base lista para evolucionar. Metadatos: `GET http://localhost:8081/api/platform/meta` → `Próximamente (en desarrollo)`.

## Requisitos

- JDK 21
- Maven 3.9+
- Docker (opcional, para Compose)

## Compilar

```bash
cd C:\hexa-microservices-platform
mvn clean package
```

Los JAR quedan en `eureka-server/target`, `user-service/target` y `order-service/target`.

## Ejecutar con Docker Compose

Primero genera los artefactos (los `Dockerfile` copian los JAR desde `target/`):

```bash
mvn clean package -DskipTests
docker compose up --build
```

Servicios:

| Servicio | Puerto |
|----------|--------|
| Eureka | 8761 |
| user-service | 8081 |
| order-service | 8082 |
| PostgreSQL usuarios | 5432 |
| PostgreSQL pedidos | 5433 |

## Probar el flujo

1. Crear usuario: `POST http://localhost:8081/api/users` con cuerpo JSON `{"email":"a@b.com","displayName":"Ana"}`.
2. Crear pedido (usa al usuario vía Feign): `POST http://localhost:8082/api/orders` con `{"userId":"<uuid-del-paso-1>","productCode":"SKU-1","amount":19.99}`.
3. Listar pedidos: `GET http://localhost:8082/api/orders`.

## GitHub

Repositorio: **Hexa-Platform** (`4lejandroquintero/Hexa-Platform`).

Si **SSH aún no está autorizado** en tu cuenta, usa **HTTPS** y un **Personal Access Token** (GitHub → *Settings* → *Developer settings* → *Personal access tokens*; scope `repo` en tokens clásicos).

```bash
cd C:\hexa-microservices-platform
git remote set-url origin https://github.com/4lejandroquintero/Hexa-Platform.git
git push -u origin main
```

Usuario: tu usuario de GitHub. Contraseña: **el token** (no la contraseña web).

Cuando SSH ya funcione (`ssh -T git@github.com`):

```bash
git remote set-url origin git@github.com:4lejandroquintero/Hexa-Platform.git
git push -u origin main
```
