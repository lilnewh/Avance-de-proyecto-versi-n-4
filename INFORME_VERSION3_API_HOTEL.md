# Informe de cambios - API Hotel versión 3

Se mantuvo la estructura actual del proyecto Spring Boot + Angular. No se cambió el nombre de paquetes base ni la distribución principal por módulos.

## Cambios principales aplicados

### Backend Spring Boot

Se ampliaron los módulos existentes y se agregaron nuevos módulos manteniendo la arquitectura actual:

- `modules/usuario`
- `modules/habitacion`
- `modules/tipohabitacion`
- `modules/reserva`
- `modules/limpieza`
- `modules/seguridad`
- `modules/restaurante`
- `modules/reporte`

### Roles implementados

Usuarios iniciales creados automáticamente:

- `admin@hotel.com / admin123` → `ROLE_ADMIN`
- `recepcion@hotel.com / recepcion123` → `ROLE_RECEPCIONISTA`
- `usuario@hotel.com / usuario123` → `ROLE_USER`
- `limpieza@hotel.com / limpieza123` → `ROLE_LIMPIEZA`
- `seguridad@hotel.com / seguridad123` → `ROLE_SEGURIDAD`
- `restaurante@hotel.com / restaurante123` → `ROLE_RESTAURANTE`

### Módulos agregados

#### Reservas
Endpoints principales:

- `POST /api/reservas`
- `GET /api/reservas`
- `GET /api/reservas/mis-reservas`
- `PUT /api/reservas/{id}`
- `PATCH /api/reservas/{id}/confirmar`
- `PATCH /api/reservas/{id}/check-in`
- `PATCH /api/reservas/{id}/check-out`
- `PATCH /api/reservas/{id}/cancelar`

#### Limpieza
Endpoints principales:

- `GET /api/limpieza`
- `POST /api/limpieza`
- `PUT /api/limpieza/{id}`
- `PATCH /api/limpieza/{id}/iniciar`
- `PATCH /api/limpieza/{id}/finalizar`

#### Seguridad
Endpoints principales:

- `GET /api/seguridad`
- `POST /api/seguridad`
- `PUT /api/seguridad/{id}`
- `PATCH /api/seguridad/{id}/aprobar`

#### Restaurante
Endpoints principales:

- `GET /api/restaurante/pedidos`
- `POST /api/restaurante/pedidos`
- `PUT /api/restaurante/pedidos/{id}`
- `PATCH /api/restaurante/pedidos/{id}/estado?estado=ENTREGADO`

#### Reportes
Endpoint principal:

- `GET /api/reportes/resumen`

### Flujo implementado

1. Cliente consulta habitaciones.
2. Cliente crea reserva.
3. Recepción confirma reserva.
4. Recepción realiza check-in.
5. Habitación pasa a `OCUPADA`.
6. Recepción realiza check-out.
7. Habitación pasa a `LIMPIEZA_PENDIENTE`.
8. Limpieza inicia y finaliza tarea.
9. Habitación pasa a `REVISION_SEGURIDAD`.
10. Seguridad aprueba.
11. Habitación vuelve a `DISPONIBLE`.

### Compatibilidad con base de datos previa

Se conserva:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Esto permite crear nuevas tablas y columnas sin borrar la base de datos existente.

## Frontend Angular

Se mantuvo el frontend actual y se agregaron rutas para:

- Habitaciones
- Reservas
- Limpieza
- Seguridad
- Restaurante
- Usuarios
- Tipos de habitación
- Reportes

También se añadió una pantalla genérica de operaciones con ventana modal para crear y editar registros.

## Validación pendiente en tu equipo

En este entorno no está disponible Maven y los `node_modules` venían instalados para Windows, por eso no se pudo compilar localmente aquí.

En tu PC ejecuta:

### Backend

```bash
cd proyecto_hotel_springboot
mvn clean package
mvn spring-boot:run
```

### Frontend

```bash
cd hotel-frontend
npm install
npm start
```

