package cl.javadevs.springsecurityjwt.mappers.reservaciones;

import cl.javadevs.springsecurityjwt.dtos.ReservacionDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Reservacion;
import cl.javadevs.springsecurityjwt.repositories.ReservacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReservacionBitacoraMapper implements BitacoraMapper<ReservacionDTO, Reservacion> {

    private final ReservacionRepository reservacionRepository;

    @Override
    public Long getId(ReservacionDTO dto) {
        return dto.getIdReservacion();
    }

    @Override
    public Reservacion toEntity(ReservacionDTO dto) {
        Reservacion entidad = new Reservacion();
        entidad.setIdReservacion(dto.getIdReservacion());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setEstado(dto.getEstado());
        return entidad;
    }

    @Override
    public JpaRepository<Reservacion, Long> getRepository() {
        return reservacionRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Reservaciones";
    }

    @Override
    public Long getIdUsuario(ReservacionDTO dto) {
        return dto.getIdUsuario() != null ? dto.getIdUsuario() : 1L;
    }
}
