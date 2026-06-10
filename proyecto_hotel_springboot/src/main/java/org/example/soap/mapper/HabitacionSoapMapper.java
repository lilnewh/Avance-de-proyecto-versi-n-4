package org.example.soap.mapper;

import org.example.modules.habitacion.entity.Habitacion;

public class HabitacionSoapMapper {
    public static String toXml(Habitacion h) {
        String tipo = h.getTipoHabitacion() != null ? h.getTipoHabitacion().getNombre() : "";
        return "<habitacion>" +
                "<id>" + h.getId() + "</id>" +
                "<numero>" + h.getNumero() + "</numero>" +
                "<piso>" + h.getPiso() + "</piso>" +
                "<capacidad>" + h.getCapacidad() + "</capacidad>" +
                "<disponible>" + h.getDisponible() + "</disponible>" +
                "<ocupada>" + h.getOcupada() + "</ocupada>" +
                "<personasOcupando>" + h.getPersonasOcupando() + "</personasOcupando>" +
                "<tipo>" + tipo + "</tipo>" +
                "</habitacion>";
    }
}
