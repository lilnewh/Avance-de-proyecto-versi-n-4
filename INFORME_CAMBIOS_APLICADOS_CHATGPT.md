# Cambios aplicados al sistema hotelero

## Backend Spring Boot

Se mantuvo la estructura actual del proyecto, JWT, conexión a base de datos y SOAP existente.

### Restaurante
- Se agregaron entidades, DTOs y repositorios para:
  - `ReservaMesa`
  - `PedidoHabitacion`
  - `MenuDia`
- Se ampliaron endpoints en `RestauranteController`:
  - `POST /api/restaurante/reservas-mesa`
  - `GET /api/restaurante/reservas-mesa`
  - `GET /api/restaurante/mis-reservas-mesa`
  - `POST /api/restaurante/pedidos-habitacion`
  - `GET /api/restaurante/pedidos-habitacion`
  - `GET /api/restaurante/mis-pedidos-habitacion`
  - `POST /api/restaurante/menus`
  - `GET /api/restaurante/menus`
  - `PUT /api/restaurante/menus/{id}`
- Validaciones implementadas:
  - Tipo de comida permitido: `DESAYUNO`, `ALMUERZO`, `MERIENDA`.
  - Número de personas mayor que 0.
  - Horario de restaurante entre 06:00 y 22:00.
  - Servicio a habitación solo si la habitación está ocupada.
  - Número de personas no mayor a huéspedes registrados en la habitación.

### Seguridad
- Se amplió `RevisionSeguridad` para manejar turnos:
  - Cargo.
  - Zona asignada.
  - Hora de entrada.
  - Hora de salida.
  - Estado.
- Se agregaron acciones:
  - `PATCH /api/seguridad/{id}/iniciar`
  - `PATCH /api/seguridad/{id}/finalizar`
  - `GET /api/seguridad/mis-turnos`
- Se validó que la hora de salida sea mayor que la hora de entrada.
- Se validaron zonas permitidas.

### Limpieza
- Se agregaron permisos con `@PreAuthorize`.
- Se agregó endpoint para tareas asignadas:
  - `GET /api/limpieza/mis-tareas`
- Se mantiene la regla existente: al hacer check-out, la habitación pasa a limpieza pendiente y se crea tarea de limpieza.

### Seguridad por roles
- Se habilitó `@EnableMethodSecurity`.
- Se ajustaron permisos para:
  - Cliente/User.
  - Administrador.
  - Recepcionista.
  - Restaurante.
  - Seguridad.
  - Limpieza.
- Se mantuvo compatibilidad con `ROLE_USER` y se añadió soporte para `ROLE_CLIENTE` en endpoints de cliente.

## Frontend Angular

- Se reorganizó el menú principal por módulos:
  - Servicios.
  - Hotel.
  - Usuarios.
- Se mantuvo el estilo visual existente.
- Se agregó navegación con submenús sin cambiar la estructura global.
- Se amplió la vista genérica de operaciones para restaurante:
  - Reservas de mesa.
  - Servicio a la habitación.
  - Menú del día.
- Se agregaron campos dinámicos para restaurante y seguridad.
- Se conservan tablas, modales y confirmaciones existentes.

## Nota importante

No se pudo ejecutar `mvn package` dentro del entorno porque Maven no está instalado en el contenedor. El proyecto queda preparado para compilar en tu equipo con:

```bash
cd proyecto_hotel_springboot
mvn clean package
```

Y el frontend con:

```bash
cd hotel-frontend
npm install
ng serve
```
