package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CatalogoDetalleDTO {
    private Long idCatalogoDetalle;
    private String descripcion;
    private Boolean estado;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private String fechaCreacion;
    private String fechaModificacion;
    private Long idCatalogo;
}
