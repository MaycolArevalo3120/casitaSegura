package cl.javadevs.springsecurityjwt.mappers.pagos;

import cl.javadevs.springsecurityjwt.dtos.PagosDTO;
import cl.javadevs.springsecurityjwt.models.Pagos;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PagosMapper {
    Pagos toEntity(PagosDTO pagosDTO);
    PagosDTO toDTO(Pagos entity);
}
