package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class PagosDetalleDTO {
    private Long idPagoDetalle;
    private Long idPago;
    private Long idCobro;
    private Float montoDepositado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;
}
