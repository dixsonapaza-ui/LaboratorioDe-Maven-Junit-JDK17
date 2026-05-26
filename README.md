# Petclinic

Proyecto de ejemplo `petclinic` desarrollado con Spring Boot 3.5 y Java 17.

## Descripción

Aplicación simple que gestiona dueños y mascotas utilizando Spring Web, Spring Data JPA y una base de datos en memoria H2.

## Tecnologías

- Java 17
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- H2 Database (runtime)
- Maven
- JUnit (Spring Boot Starter Test)
- Lombok

## Estructura

- `src/main/java`: código fuente principal
- `src/main/resources`: configuración, scripts SQL y recursos
- `src/test/java`: pruebas unitarias y de integración

## Ejecutar la aplicación

1. Construir con Maven:

```bash
./mvnw clean package
```

2. Ejecutar la aplicación:

```bash
./mvnw spring-boot:run
```

La aplicación se levantará en `http://localhost:8080` por defecto.

## Base de datos

La aplicación usa H2 en memoria. Los scripts SQL se cargan desde:

- `src/main/resources/schema.sql`
- `src/main/resources/data.sql`

### Consola H2

Si está habilitada en la configuración, la consola H2 suele estar disponible en:

```
http://localhost:8080/h2-console
```

Usa el JDBC URL y credenciales definidos en `application.properties`.

## Pruebas

Ejecuta las pruebas con:

```bash
./mvnw test
```

## Notas

- El proyecto no incluye un frontend completo, pero permite extenderse con controladores REST y vistas Thymeleaf.
- Los datos se inicializan automáticamente usando `schema.sql` y `data.sql`.

## GitHub

Repositorio remoto vinculado a:

`https://github.com/dixsonapaza-ui/LaboratorioDe-Maven-Junit-JDK17.git`
