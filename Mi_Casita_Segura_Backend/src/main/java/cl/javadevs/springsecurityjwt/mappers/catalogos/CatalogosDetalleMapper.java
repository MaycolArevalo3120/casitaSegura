package cl.javadevs.springsecurityjwt.mappers.catalogos;

import cl.javadevs.springsecurityjwt.dtos.CatalogoDetalleDTO;
import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;
import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CatalogosDetalleMapper {
    CatalogosDetalle toEntity(CatalogosDTO dto);

    CatalogoDetalleDTO toDTO(CatalogosDetalle entity);
}
