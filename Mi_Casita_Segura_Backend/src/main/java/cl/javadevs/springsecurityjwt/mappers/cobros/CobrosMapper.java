package cl.javadevs.springsecurityjwt.mappers.cobros;

import cl.javadevs.springsecurityjwt.dtos.CobrosDTO;
import cl.javadevs.springsecurityjwt.models.Cobros;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CobrosMapper {
    Cobros toEntity(CobrosDTO dto);
    CobrosDTO toDTO(Cobros entity);

}
