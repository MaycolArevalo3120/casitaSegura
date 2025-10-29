package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

@Data
public class QrValitacionDTO {
    private String email;
    private String valorQr;
    private Boolean esEntrada;
    private Long idUsuario;
}
