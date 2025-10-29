package cl.javadevs.springsecurityjwt.mappers.catalogos;

import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;
import cl.javadevs.springsecurityjwt.models.Catalogos;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CatalogosMapper {

    Catalogos toEntity(CatalogosDTO dto);

    CatalogosDTO toDTO(Catalogos entity);
}

