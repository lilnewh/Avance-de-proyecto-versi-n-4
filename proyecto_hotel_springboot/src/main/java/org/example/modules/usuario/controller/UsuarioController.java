package org.example.modules.usuario.controller;

import org.example.modules.usuario.dto.UsuarioDTO;
import org.example.modules.usuario.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/usuarios", "/api/usuarios"})
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) { this.service = service; }
    @PostMapping public UsuarioDTO crear(@RequestBody UsuarioDTO d) { return service.crear(d); }
    @GetMapping public List<UsuarioDTO> listar() { return service.listar(); }
    @GetMapping("/{id}") public UsuarioDTO obtener(@PathVariable Long id) { return service.obtenerDto(id); }
    @PutMapping("/{id}") public UsuarioDTO actualizar(@PathVariable Long id, @RequestBody UsuarioDTO d) { return service.actualizar(id, d); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
