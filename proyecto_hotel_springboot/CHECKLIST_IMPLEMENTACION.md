# Checklist implementado

- [x] Estructura de carpetas aplicada: `config`, `security`, `exception`, `common`, `modules`, `soap`.
- [x] JWT funcionando: `POST /auth/login` devuelve `token`, `tipo`, `id`, `nombre`, `email`, `rol`.
- [x] CRUDs completos:
  - `/usuarios`
  - `/habitaciones`
  - `/tipos-habitacion`
- [x] Base de datos con tablas creadas automáticamente con JPA/Hibernate (`spring.jpa.hibernate.ddl-auto=update`).
- [x] 2 operaciones SOAP identificadas e implementadas:
  1. `ConsultarHabitacionesDisponibles`: permite a un ERP o sistema externo consultar habitaciones disponibles.
  2. `ActualizarEstadoHabitacion`: permite a un sistema logístico/recepción actualizar disponibilidad.

## Login de prueba

```json
POST http://localhost:8080/auth/login
{
  "email": "admin@hotel.com",
  "contrasena": "admin123"
}
```

Usa el token devuelto en Insomnia/Postman:

```text
Authorization: Bearer TU_TOKEN
```

## WSDL SOAP

```text
http://localhost:8080/ws/hotel.wsdl
```
