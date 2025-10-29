package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.util.List;

@Data
public class PagoMultipleRequestDTO {
    private Long idUsuario;
    private Long idMetodoPago;
    private List<Long> idsCobros; // IDs de cobros a pagar
}
