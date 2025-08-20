# ChallengeLiteralura

Proyecto de catálogo de libros usando la API de Gutendex y Spring Boot.

## Endpoints principales:
- **GET** `/libros/buscar?titulo=nombre` → Busca un libro por título y lo guarda en la BD.
- **GET** `/libros` → Lista todos los libros guardados en la BD.

## Requisitos
- Java 17+
- Maven
- PostgreSQL

## Configuración DB
Editar en `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=1234
```
