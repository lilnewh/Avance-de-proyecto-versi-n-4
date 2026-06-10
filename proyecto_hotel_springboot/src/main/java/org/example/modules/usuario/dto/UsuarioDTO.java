package org.example.modules.usuario.dto;
public record UsuarioDTO(Long id, String nombre, String apellido, String documentoIdentidad, String email, String telefono, String direccion, String contrasena, String rol, String estado, Boolean activo) {}
