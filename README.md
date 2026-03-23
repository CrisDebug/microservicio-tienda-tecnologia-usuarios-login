# Microservicio Usuarios

API REST desarrollada con Spring Boot y Oracle XE.

## Funcionalidades
- GET /usuarios → listar usuarios
- POST /usuarios → crear usuario
- PUT /usuarios/{id} → actualizar usuario
- DELETE /usuarios/{id} → eliminar usuario

## Tecnologías
- Java 17+
- Spring Boot
- Oracle XE 21c
- JPA / Hibernate

## Configuración
Editar application.properties:

spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=usuario
spring.datasource.password=password