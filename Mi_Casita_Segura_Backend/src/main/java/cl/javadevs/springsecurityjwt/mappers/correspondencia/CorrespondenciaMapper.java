package cl.javadevs.springsecurityjwt.mappers.correspondencia;

import cl.javadevs.springsecurityjwt.dtos.CorrespondenciaDTO;
import cl.javadevs.springsecurityjwt.models.Correspondencia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CorrespondenciaMapper {
    Correspondencia toEntity(CorrespondenciaDTO dto);

    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    CorrespondenciaDTO toDTO(Correspondencia entity);
}
