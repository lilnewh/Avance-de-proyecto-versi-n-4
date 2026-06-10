package org.example.modules.auth.dto; import jakarta.validation.constraints.*; public record LoginRequest(@Email String email,@NotBlank String contrasena){}
