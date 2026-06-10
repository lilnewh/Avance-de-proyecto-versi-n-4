package org.example.modules.habitacion.controller;

import org.example.modules.habitacion.dto.HabitacionDTO;
import org.example.modules.habitacion.service.HabitacionService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/habitaciones", "/api/habitaciones"})
public class HabitacionController {
    private final HabitacionService service;

    public HabitacionController(HabitacionService service) {
        this.service = service;
    }

    @PostMapping
    public HabitacionDTO crear(@RequestBody HabitacionDTO d) { return service.crear(d); }

    @GetMapping
    public List<HabitacionDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public HabitacionDTO obtener(@PathVariable Long id) { return service.obtenerDto(id); }

    @PutMapping("/{id}")
    public HabitacionDTO actualizar(@PathVariable Long id, @RequestBody HabitacionDTO d) { return service.actualizar(id, d); }

    @PatchMapping("/{id}/disponibilidad")
    public HabitacionDTO disponibilidad(@PathVariable Long id, @RequestParam Boolean disponible) {
        return service.actualizarDisponible(id, disponible);
    }

    @PatchMapping("/{id}/recepcion")
    public HabitacionDTO recepcion(@PathVariable Long id, @RequestBody HabitacionDTO d) {
        return service.actualizarRecepcion(id, d.ocupada(), d.personasOcupando());
    }

    @PatchMapping("/{id}/estado")
    public HabitacionDTO estado(@PathVariable Long id, @RequestParam String estado) {
        return service.cambiarEstado(id, estado);
    }

    @PatchMapping("/{id}/agendar")
    public HabitacionDTO agendar(@PathVariable Long id, @RequestBody HabitacionDTO d, Authentication auth) {
        return service.agendar(id, d.personasOcupando(), auth.getName());
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
