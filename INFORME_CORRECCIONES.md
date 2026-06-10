# Proyecto hotel corregido

## Cambios principales

- Se corrigieron rutas REST para que frontend y backend usen `/api/...` de forma consistente.
- Se agregaron permisos por rol:
  - `ROLE_ADMIN`: puede crear, editar, eliminar y controlar todos los campos.
  - `ROLE_RECEPCIONISTA`: puede modificar estado de ocupación y número de personas en habitación.
  - `ROLE_USER`: puede visualizar disponibilidad y agendar habitación.
- Se agregaron campos en habitaciones:
  - `ocupada`
  - `personasOcupando`
  - `usuarioId`
  - `tipoHabitacionId`
- Se agregó endpoint para recepción: `PATCH /api/habitaciones/{id}/recepcion`.
- Se agregó endpoint para usuario: `PATCH /api/habitaciones/{id}/agendar`.
- Se mejoró el frontend con tarjetas de habitaciones, badges de rol, mensajes de error/éxito y formularios adaptados al rol.
- Se mantuvo la estructura actual del proyecto Spring Boot + Angular.
- Se configuró `spring.jpa.hibernate.ddl-auto=update`, por lo que puede trabajar con una base de datos PostgreSQL previamente creada y agregar columnas faltantes sin borrar datos.

## Usuarios de prueba creados automáticamente

Siempre que no existan en la base de datos:

- Administrador: `admin@hotel.com` / `admin123`
- Recepcionista: `recepcion@hotel.com` / `recepcion123`
- Usuario: `usuario@hotel.com` / `usuario123`

## Base de datos

Archivo principal:

`proyecto_hotel_springboot/src/main/resources/application-local.properties`

Configuración actual:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hotel
spring.datasource.username=postgres
spring.datasource.password=123456
spring.jpa.hibernate.ddl-auto=update
```

Cambia `hotel`, `postgres` o `123456` según tu base previamente creada.

## Comandos para ejecutar

Backend:

```bash
cd proyecto_hotel_springboot
mvn spring-boot:run
```

Frontend:

```bash
cd hotel-frontend
npm install
npm start
```

Luego abre:

`http://localhost:4200`

## Nota de validación

En este entorno no estaba disponible Maven y el frontend tenía `node_modules` instalado para Windows, por eso no se pudo compilar completamente aquí. En tu equipo Windows, ejecuta `npm install` dentro de `hotel-frontend` antes de `npm start` para regenerar dependencias correctamente.
