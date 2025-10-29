package cl.javadevs.springsecurityjwt.mappers.soportes;

import cl.javadevs.springsecurityjwt.dtos.SoportesDTO;
import cl.javadevs.springsecurityjwt.models.Soportes;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SoportesMapper {

    Soportes toEntity(SoportesDTO dto);

    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    SoportesDTO toDTO(Soportes entity);
}
