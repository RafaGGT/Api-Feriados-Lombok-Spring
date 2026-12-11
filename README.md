# API Feriados Lombok Spring

Aplicación web que obtiene datos de feriados mediante un cliente HTTP y los presenta en una vista Thymeleaf. La ruta de inicio construye la página a partir del servicio de feriados.

## Tecnologías

- Java 17 y Spring Boot 3.4.3.
- Spring Web, Thymeleaf y Lombok.
- Maven Wrapper incluido.

## Ejecución

```bash
./mvnw spring-boot:run
```

La aplicación requiere conexión de red para recuperar los datos externos. Pruebas:

```bash
./mvnw test
```

## Estructura

- `src/main/java/.../controllers/`: controlador de la página.
- `src/main/java/.../models/`: DTO y acceso/servicio de feriados.
- `src/main/resources/templates/index.html`: vista Thymeleaf.
- `src/test/`: pruebas de aplicación.
