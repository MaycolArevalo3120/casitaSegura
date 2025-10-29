package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class CobrosDTO {
    private Long idCobro;

    private Long idResidencia;
    private Long IdServicio;
    private Float montoCobro;
    private Date fechaLimitePago;
    private Long estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;
}
