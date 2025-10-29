package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class RegistroDTO {
    private String username;
    private String password;
    private String lastname;
    private String email;
    private Long residencia;
    private String dpi;
    private String telefono;
    private String telefonoEmergencia;
    private Boolean estado;
    private Date fechaNacimiento;
    private String nacionalidad;
    private String codigoTelAare;
    private Long role;
    private String tipoCodigoQR;
    private Long idUsuairoCreacion;
}
