package cl.javadevs.springsecurityjwt.mappers.residencias;

import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.models.Residencia;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface ResidenciaMapper {
    Residencia toEntity (ResidenciasDTO residenciaDTO);
    ResidenciasDTO toDTO (Residencia entry);
}
