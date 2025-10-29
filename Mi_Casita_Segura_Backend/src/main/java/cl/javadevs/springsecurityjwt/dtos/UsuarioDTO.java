package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

@Data
public class UsuarioDTO {
    private Long idUsuario;
    private String username;
    private String lastname;
    private String email;
    private String dpi;
    private String telefono;
    private String telefonoEmergencia;
    private Long residencia;
    private boolean estado;
}
