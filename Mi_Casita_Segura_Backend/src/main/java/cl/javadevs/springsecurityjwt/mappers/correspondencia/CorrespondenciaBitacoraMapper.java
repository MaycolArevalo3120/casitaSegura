package cl.javadevs.springsecurityjwt.mappers.correspondencia;

import cl.javadevs.springsecurityjwt.dtos.CorrespondenciaDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Correspondencia;
import cl.javadevs.springsecurityjwt.repositories.CorrespondenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CorrespondenciaBitacoraMapper implements BitacoraMapper<CorrespondenciaDTO, Correspondencia> {

    private final CorrespondenciaRepository correspondenciaRepository;

    @Override
    public Long getId(CorrespondenciaDTO dto) {
        return dto.getIdCorrespondencia;
    }

    @Override
    public Correspondencia toEntity(CorrespondenciaDTO dto) {
        Correspondencia correspondencia = new Correspondencia();
        correspondencia.setIdCorrespondencia(dto.getIdCorrespondencia);
        correspondencia.setDescripcion(dto.getDescripcion());
        correspondencia.setEstado(dto.getEstado());
        correspondencia.setFechaEntrega(dto.getFechaEntrega());
        correspondencia.setFechaRecepcion(dto.getFechaRecepcion());
        correspondencia.setRemitente(dto.getRemitente());
        correspondencia.setIdEmpleadoResibe(dto.getIdEmpleadoResibe());
        correspondencia.setIdResidente(dto.getIdResidente());
        return correspondencia;
    }

    @Override
    public JpaRepository<Correspondencia, Long> getRepository() {
        return correspondenciaRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Correspondencia";
    }

    @Override
    public Long getIdUsuario(CorrespondenciaDTO dto) {
        return dto.getIdUsuario() != null ? dto.getIdUsuario() : 1L;
    }
}
