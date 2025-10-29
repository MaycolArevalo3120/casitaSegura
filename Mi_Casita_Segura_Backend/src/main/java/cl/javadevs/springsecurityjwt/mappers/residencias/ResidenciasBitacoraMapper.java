package cl.javadevs.springsecurityjwt.mappers.residencias;


import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.repositories.ResidenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResidenciasBitacoraMapper implements BitacoraMapper<ResidenciasDTO, Residencia> {

    private final ResidenciaRepository residenciaRepository;

    @Override
    public Long getId(ResidenciasDTO dto) {
        return dto.getIdResidencia();
    }

    @Override
    public Residencia toEntity(ResidenciasDTO dto) {
        Residencia residencia = new Residencia();
        residencia.setIdResidencia(dto.getIdResidencia());
        residencia.setLote(dto.getLote());
        residencia.setEstado(dto.getEstado());
        residencia.setNumeroCasa(dto.getNumeroCasa());
        residencia.setFechaCreacion(dto.getFechaCreacion());
        residencia.setFechaModificacion(dto.getFechaModificacion());
        residencia.setUsuarioCreacion(dto.getUsuarioCreacion());
        return residencia;
    }

    @Override
    public JpaRepository<Residencia, Long> getRepository() {
        return residenciaRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Residencias";
    }

    @Override
    public Long getIdUsuario(ResidenciasDTO dto) {
        return dto.getUsuarioModificacion() != null ? dto.getUsuarioModificacion() : 1L;
    }
}
