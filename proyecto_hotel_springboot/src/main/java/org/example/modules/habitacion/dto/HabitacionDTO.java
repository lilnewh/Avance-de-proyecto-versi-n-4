package org.example.modules.habitacion.dto;
import java.time.LocalDateTime;
public record HabitacionDTO(Long id, String numero, Integer piso, Integer capacidad, Integer capacidadMaxima, Double precioNoche, String descripcion, Boolean disponible, Boolean ocupada, Integer personasOcupando, String estado, LocalDateTime fechaEntradaActual, LocalDateTime fechaSalidaActual, LocalDateTime disponibleDesde, Integer tiempoLimpiezaMinutos, Integer tiempoRevisionMinutos, String observaciones, Long tipoHabitacionId, Long usuarioId) {}
