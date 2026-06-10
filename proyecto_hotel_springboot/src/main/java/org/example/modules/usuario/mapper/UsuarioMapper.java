package org.example.modules.usuario.mapper;
import org.example.modules.usuario.dto.UsuarioDTO;
import org.example.modules.usuario.entity.Usuario;
public class UsuarioMapper {
    public static UsuarioDTO toDto(Usuario e){
        return new UsuarioDTO(e.getId(), e.getNombre(), e.getApellido(), e.getDocumentoIdentidad(), e.getEmail(), e.getTelefono(), e.getDireccion(), null, e.getRol(), e.getEstado(), e.getActivo());
    }
}
