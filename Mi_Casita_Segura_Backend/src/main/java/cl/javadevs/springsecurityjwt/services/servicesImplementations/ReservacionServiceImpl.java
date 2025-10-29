package cl.javadevs.springsecurityjwt.services.servicesImplementations;


import cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion;
import cl.javadevs.springsecurityjwt.constants.CustomResponse;
import cl.javadevs.springsecurityjwt.dtos.AreasComunesDTO;
import cl.javadevs.springsecurityjwt.dtos.ReservacionDTO;
import cl.javadevs.springsecurityjwt.mappers.reservaciones.ReservacionMapper;
import cl.javadevs.springsecurityjwt.models.Reservacion;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.repositories.ReservacionRepository;
import cl.javadevs.springsecurityjwt.services.ReservacionService;
import cl.javadevs.springsecurityjwt.services.ReservacionServices;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservacionServiceImpl implements ReservacionServices {
    private final ReservacionService reservacionService;
    private final ReservacionRepository reservacionRepository;
    private final ReservacionMapper reservacionMapper;
    private final IUsuariosRepository usuarioRepository;

    private IUsuariosRepository usuariosRepository;

    @Override
    public Reservacion crearReservacion(ReservacionDTO reservacionDTO) {
        Reservacion reservacion = new Reservacion();
        reservacion.setTipoReservacion(reservacionDTO.getIdTipoReservacion());
        reservacion.setMotivoReservacion(reservacionDTO.getMotivoReservacion());
        reservacion.setFechaFin(reservacionDTO.getFechaFin());
        reservacion.setFechaInicio(reservacionDTO.getFechaInicio());
        Optional<Usuarios> usuario = usuarioRepository.findByIdUsuario(reservacionDTO.getIdUsuario());
        if (usuario.isPresent()) {
            reservacion.setUsuario(usuario.get());
        } else {
            throw new RuntimeException("Usuario no encontrado");
        }
        reservacion.setEstado(reservacionDTO.getEstado());
        reservacionService.crearReservacion(reservacion);
        return null;
    }

    @Override
    public List<ReservacionDTO> obtenerReservaciones() {
        return reservacionRepository.findAll().stream()
                .map(reservacionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @BitacoraOperacion
    public ReservacionDTO updateReservacion(ReservacionDTO dto) {
        Reservacion exitente = reservacionRepository.findById(dto.getIdReservacion())
                .orElseThrow(() -> new RuntimeException("Catálogo no encontrado"));

        if (dto.getMotivoReservacion()!= null) exitente.setMotivoReservacion(dto.getMotivoReservacion());
        if (dto.getIdTipoReservacion() != null) exitente.setTipoReservacion(dto.getIdTipoReservacion());
        if (dto.getFechaInicio() != null) exitente.setFechaInicio(dto.getFechaInicio());
        if (dto.getFechaFin() != null) exitente.setFechaFin(dto.getFechaFin());
        if (dto.getEstado() != null) exitente.setEstado(dto.getEstado());
        if (dto.getIdUsuario() != null) {
            Optional<Usuarios> usuarios = usuariosRepository.findById(dto.getIdUsuario());
            if (usuarios.isPresent()) {
                exitente.setUsuario(usuarios.get());
            } else {
                throw new UsernameNotFoundException("Usuario no encontrado");
            }
        }
        Reservacion actualizado = reservacionRepository.save(exitente);
        return reservacionMapper.toDTO(actualizado);
    }

    @Override
    public List<AreasComunesDTO> obtenerAreasComunes() {
        List<AreasComunesDTO> resultado = reservacionRepository.findAreasComunesDTO();
        return resultado;
    }


}
