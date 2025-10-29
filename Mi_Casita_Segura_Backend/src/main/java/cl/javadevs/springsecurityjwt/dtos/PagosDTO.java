package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.Date;
@Data
public class PagosDTO {
    private Long idPago;
    private Long idUsuario;
    private Date fechaPago;
    private Float totalPago;
    private Long idMetodoPago;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;
}
