package org.example.modules.tipohabitacion.mapper; import org.example.modules.tipohabitacion.dto.*; import org.example.modules.tipohabitacion.entity.*;
public class TipoHabitacionMapper{
 public static TipoHabitacionDTO toDto(TipoHabitacion e){return new TipoHabitacionDTO(e.getId(),e.getNombre(),e.getCapacidad(),e.getPrecioBase(),e.getDescripcion(),e.getServiciosIncluidos(),e.getFotografia(),e.getEstado(),e.getPrecioNoche());}
 public static void copy(TipoHabitacionDTO d, TipoHabitacion e){ if(d.nombre()!=null)e.setNombre(d.nombre()); if(d.capacidad()!=null)e.setCapacidad(d.capacidad()); if(d.precioBase()!=null)e.setPrecioBase(d.precioBase()); else if(d.precioNoche()!=null)e.setPrecioBase(d.precioNoche()); if(d.descripcion()!=null)e.setDescripcion(d.descripcion()); if(d.serviciosIncluidos()!=null)e.setServiciosIncluidos(d.serviciosIncluidos()); if(d.fotografia()!=null)e.setFotografia(d.fotografia()); if(d.estado()!=null)e.setEstado(d.estado());}
}
