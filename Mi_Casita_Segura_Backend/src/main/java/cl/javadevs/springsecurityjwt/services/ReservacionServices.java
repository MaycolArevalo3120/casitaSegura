package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.AreasComunesDTO;
import cl.javadevs.springsecurityjwt.dtos.ReservacionDTO;
import cl.javadevs.springsecurityjwt.models.Reservacion;

import java.util.List;

public interface ReservacionServices {
    public Reservacion crearReservacion(ReservacionDTO reservacionDTO);
    List<ReservacionDTO> obtenerReservaciones();
    public ReservacionDTO updateReservacion(ReservacionDTO dto);

    List<AreasComunesDTO> obtenerAreasComunes();
}
