package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class MorasDTO {
    private Long idMora;
    private Long idCobro;
    private Float montoMora;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;
}
