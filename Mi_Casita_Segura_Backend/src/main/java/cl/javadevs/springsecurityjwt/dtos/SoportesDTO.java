package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SoportesDTO {
    private Long idSoporte;
    private String asunto;
    private String descripcion;
    private Long estado;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private String fechaCreacion;
    private String fechaModificacion;
    private Long idUsuarioAsignado;
    private Long idUsuario;

}
