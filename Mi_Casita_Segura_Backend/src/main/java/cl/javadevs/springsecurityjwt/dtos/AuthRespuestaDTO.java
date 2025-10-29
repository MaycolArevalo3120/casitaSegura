package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

//Esta clase va a ser la que nos devolverá la información con el token y el tipo que tenga este
@Data
public class AuthRespuestaDTO {
    private String accessToken;
    private String tokenType = "Bearer ";
    private String role;  // Nuevo campo para el rol
    private String username;
    private String lastname;
    private String email;
    private Long idUsuario;

    public AuthRespuestaDTO(String accessToken, String role, String username, String lastname, String email, Long idUsuario) {
        this.accessToken = accessToken;
        this.role = role;
        this.username = username;
        this.lastname = lastname;
        this.email = email;
        this.idUsuario = idUsuario;
    }
}
