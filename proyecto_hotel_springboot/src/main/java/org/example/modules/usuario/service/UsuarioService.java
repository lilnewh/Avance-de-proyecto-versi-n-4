package org.example.modules.usuario.service;

import org.example.exception.ResourceNotFoundException;
import org.example.modules.usuario.dto.UsuarioDTO;
import org.example.modules.usuario.entity.Usuario;
import org.example.modules.usuario.mapper.UsuarioMapper;
import org.example.modules.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repo; private final PasswordEncoder encoder;
    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
    public UsuarioDTO crear(UsuarioDTO d){ Usuario u=new Usuario(); copy(d,u); u.setContrasena(encoder.encode(d.contrasena()!=null?d.contrasena():"usuario123")); return UsuarioMapper.toDto(repo.save(u)); }
    public UsuarioDTO registrarCliente(UsuarioDTO d){ Usuario u=new Usuario(); copy(d,u); u.setRol("ROLE_USER"); u.setEstado("ACTIVO"); u.setActivo(true); u.setContrasena(encoder.encode(d.contrasena()!=null?d.contrasena():"usuario123")); return UsuarioMapper.toDto(repo.save(u)); }
    public List<UsuarioDTO> listar(){return repo.findAll().stream().map(UsuarioMapper::toDto).toList();}
    public Usuario obtener(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Usuario no encontrado"));}
    public UsuarioDTO obtenerDto(Long id){return UsuarioMapper.toDto(obtener(id));}
    public Usuario obtenerPorEmail(String email){return repo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("Usuario no encontrado"));}
    public UsuarioDTO actualizar(Long id, UsuarioDTO d){ Usuario u=obtener(id); copy(d,u); if(d.contrasena()!=null && !d.contrasena().isBlank()) u.setContrasena(encoder.encode(d.contrasena())); return UsuarioMapper.toDto(repo.save(u)); }
    public void eliminar(Long id){repo.delete(obtener(id));}
    private void copy(UsuarioDTO d, Usuario u){
        if(d.nombre()!=null) u.setNombre(d.nombre()); if(d.apellido()!=null) u.setApellido(d.apellido()); if(d.documentoIdentidad()!=null) u.setDocumentoIdentidad(d.documentoIdentidad());
        if(d.email()!=null) u.setEmail(d.email()); if(d.telefono()!=null) u.setTelefono(d.telefono()); if(d.direccion()!=null) u.setDireccion(d.direccion());
        u.setRol(normalizarRol(d.rol())); if(d.estado()!=null) u.setEstado(d.estado()); else if(d.activo()!=null) u.setActivo(d.activo()); else if(u.getEstado()==null) u.setEstado("ACTIVO");
    }
    public String normalizarRol(String rol){
        if(rol==null || rol.isBlank()) return "ROLE_USER"; String r=rol.trim().toUpperCase();
        if(r.equals("CLIENTE")||r.equals("USUARIO")||r.equals("USER")) return "ROLE_USER"; if(r.equals("ADMIN")||r.equals("ADMINISTRADOR")) return "ROLE_ADMIN";
        if(r.equals("RECEPCIONISTA")) return "ROLE_RECEPCIONISTA"; if(r.equals("LIMPIEZA")) return "ROLE_LIMPIEZA"; if(r.equals("SEGURIDAD")) return "ROLE_SEGURIDAD"; if(r.equals("RESTAURANTE")) return "ROLE_RESTAURANTE";
        return r.startsWith("ROLE_")?r:"ROLE_"+r;
    }
}
