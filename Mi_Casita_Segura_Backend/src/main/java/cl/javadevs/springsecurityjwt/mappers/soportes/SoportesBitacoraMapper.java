package cl.javadevs.springsecurityjwt.mappers.soportes;

import cl.javadevs.springsecurityjwt.dtos.SoportesDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Soportes;
import cl.javadevs.springsecurityjwt.repositories.SoportesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SoportesBitacoraMapper implements BitacoraMapper<SoportesDTO, Soportes> {

    private final SoportesRepository soportesRepository;

    @Override
    public Long getId(SoportesDTO dto) {
        return dto.getIdSoporte();
    }

    @Override
    public Soportes toEntity(SoportesDTO dto) {
        Soportes soporte = new Soportes();
        soporte.setIdSoporte(dto.getIdSoporte());
        soporte.setAsunto(dto.getAsunto());
        soporte.setDescripcion(dto.getDescripcion());
        soporte.setEstado(dto.getEstado());
        soporte.setUsuarioCreacion(dto.getUsuarioCreacion());
        soporte.setUsuarioModificacion(dto.getUsuarioModificacion());
        soporte.setFechaCreacion(dto.getFechaCreacion());
        soporte.setFechaModificacion(dto.getFechaModificacion());
        soporte.setIdUsuarioAsignado(dto.getIdUsuarioAsignado());
        return soporte;
    }

    @Override
    public JpaRepository<Soportes, Long> getRepository() {
        return soportesRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Soportes";
    }

    @Override
    public Long getIdUsuario(SoportesDTO dto) {
        return dto.getIdUsuario() != null ? dto.getIdUsuario() : 1L;
    }
}
