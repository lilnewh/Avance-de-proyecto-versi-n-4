package org.example.modules.tipohabitacion.controller;

import org.example.modules.tipohabitacion.dto.TipoHabitacionDTO;
import org.example.modules.tipohabitacion.service.TipoHabitacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/tipos-habitacion", "/api/tipos-habitacion"})
public class TipoHabitacionController {
    private final TipoHabitacionService service;
    public TipoHabitacionController(TipoHabitacionService service) { this.service = service; }
    @PostMapping public TipoHabitacionDTO crear(@RequestBody TipoHabitacionDTO d) { return service.crear(d); }
    @GetMapping public List<TipoHabitacionDTO> listar() { return service.listar(); }
    @GetMapping("/{id}") public TipoHabitacionDTO obtener(@PathVariable Long id) { return service.obtenerDto(id); }
    @PutMapping("/{id}") public TipoHabitacionDTO actualizar(@PathVariable Long id, @RequestBody TipoHabitacionDTO d) { return service.actualizar(id, d); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
