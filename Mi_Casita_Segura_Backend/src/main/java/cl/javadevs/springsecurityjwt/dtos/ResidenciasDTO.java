package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ResidenciasDTO {
    Long idResidencia;
    String numeroCasa;
    String lote;
    Date fechaCreacion;
    Date fechaModificacion;
    Long usuarioCreacion;
    Long usuarioModificacion;
    Long estado;
}
