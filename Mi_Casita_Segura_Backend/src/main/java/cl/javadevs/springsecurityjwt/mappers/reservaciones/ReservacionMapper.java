package cl.javadevs.springsecurityjwt.mappers.reservaciones;

import cl.javadevs.springsecurityjwt.dtos.ReservacionDTO;
import cl.javadevs.springsecurityjwt.models.Reservacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservacionMapper {
    Reservacion toEntity(ReservacionDTO reservacionDTO);
    ReservacionDTO toDTO(Reservacion entry);

}
