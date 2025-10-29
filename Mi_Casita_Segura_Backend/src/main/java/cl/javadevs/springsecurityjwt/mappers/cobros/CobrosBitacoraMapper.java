package cl.javadevs.springsecurityjwt.mappers.cobros;

import cl.javadevs.springsecurityjwt.dtos.CobrosDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Cobros;
import cl.javadevs.springsecurityjwt.repositories.CobrosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CobrosBitacoraMapper implements BitacoraMapper<CobrosDTO, Cobros> {
    private final CobrosRepository cobrosRepository;

    @Override
    public Long getId(CobrosDTO dto) {
        return dto.getIdCobro();
    }

    @Override
    public Cobros toEntity(CobrosDTO dto) {
        Cobros cobros = new Cobros();
        cobros.setIdCobro(dto.getIdCobro());
        cobros.setIdServicio(dto.getIdServicio());
        cobros.setMontoCobro(dto.getMontoCobro());
        cobros.setFechaLimitePago(dto.getFechaLimitePago());
        cobros.setEstado(dto.getEstado());
        cobros.setFechaCreacion(dto.getFechaCreacion());
        cobros.setFechaModificacion(dto.getFechaModificacion());
        cobros.setIdUsuarioCreo(dto.getIdUsuarioCreo());
        cobros.setIdUsuarioModifico(dto.getIdUsuarioModifico());

        return cobros;
    }

    @Override
    public JpaRepository<Cobros, Long> getRepository() {
        return cobrosRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Cobros";
    }

    @Override
    public Long getIdUsuario(CobrosDTO dto) {
        return dto.getIdUsuarioModifico() != null ? dto.getIdUsuarioModifico() : 1L;
    }
}
