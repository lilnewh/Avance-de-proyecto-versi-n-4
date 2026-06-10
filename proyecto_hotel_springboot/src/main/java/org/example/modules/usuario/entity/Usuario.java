package org.example.modules.usuario.entity;

import jakarta.persistence.*;
import org.example.common.AuditableEntity;

@Entity
@Table(name = "usuarios")
public class Usuario extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    @Column(name = "documento_identidad")
    private String documentoIdentidad;
    @Column(unique = true, nullable = false)
    private String email;
    private String telefono;
    private String direccion;
    @Column(nullable = false)
    private String contrasena;
    private String rol = "ROLE_USER";
    private String estado = "ACTIVO";
    private Boolean activo = true;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String nombre){this.nombre=nombre;}
    public String getApellido(){return apellido;} public void setApellido(String apellido){this.apellido=apellido;}
    public String getDocumentoIdentidad(){return documentoIdentidad;} public void setDocumentoIdentidad(String documentoIdentidad){this.documentoIdentidad=documentoIdentidad;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getTelefono(){return telefono;} public void setTelefono(String telefono){this.telefono=telefono;}
    public String getDireccion(){return direccion;} public void setDireccion(String direccion){this.direccion=direccion;}
    public String getContrasena(){return contrasena;} public void setContrasena(String contrasena){this.contrasena=contrasena;}
    public String getRol(){return rol;} public void setRol(String rol){this.rol=rol;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado; this.activo = "ACTIVO".equalsIgnoreCase(estado);}
    public Boolean getActivo(){return activo;} public void setActivo(Boolean activo){this.activo=activo; if(Boolean.FALSE.equals(activo) && (estado==null || estado.equalsIgnoreCase("ACTIVO"))) this.estado="INACTIVO"; if(Boolean.TRUE.equals(activo) && (estado==null || estado.isBlank())) this.estado="ACTIVO";}
}
