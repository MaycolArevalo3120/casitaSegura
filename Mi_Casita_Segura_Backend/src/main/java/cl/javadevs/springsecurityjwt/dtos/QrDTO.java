package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;
@Data
@AllArgsConstructor
public class QrDTO {
    private Long idQr;
    private Date fechaGeneracion;
    private String estadoIntentos;
    private Long id_usuario_genero;
    private Long idUsuario;
    private String codigo_qr;

}
