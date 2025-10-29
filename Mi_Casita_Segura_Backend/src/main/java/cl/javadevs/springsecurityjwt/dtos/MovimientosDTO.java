package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

@Data
public class MovimientosDTO {
    private Long id;

    private String fechaMovimiento;

    private Long idQr;

    private Long tipoMovimiento;

    private Long idModoAcceso;

    private Long idUsuarioCreo;

    private Long idUsuarioModifico;
}
