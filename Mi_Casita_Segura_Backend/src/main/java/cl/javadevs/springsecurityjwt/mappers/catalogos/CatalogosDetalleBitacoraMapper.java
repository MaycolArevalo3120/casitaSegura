package cl.javadevs.springsecurityjwt.mappers.catalogos;

import cl.javadevs.springsecurityjwt.dtos.CatalogoDetalleDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import cl.javadevs.springsecurityjwt.repositories.CatalogosDetalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class CatalogosDetalleBitacoraMapper implements BitacoraMapper<CatalogoDetalleDTO, CatalogosDetalle> {

    private final CatalogosDetalleRepository catalogosDetalleRepository;

    @Override
    public Long getId(CatalogoDetalleDTO dto) {
        return dto.getIdCatalogoDetalle();
    }

    @Override
    public CatalogosDetalle toEntity(CatalogoDetalleDTO dto) {
        CatalogosDetalle entidad = new CatalogosDetalle();
        entidad.setIdCatalogoDetalle(dto.getIdCatalogoDetalle());
        entidad.setDescripcion(dto.getDescripcion());
        entidad.setEstado(dto.getEstado() == true);
        entidad.setUsuarioCreacion(dto.getUsuarioCreacion());
        entidad.setUsuarioModificacion(dto.getUsuarioModificacion());
        entidad.setFechaCreacion(LocalDateTime.parse(dto.getFechaCreacion()));
        entidad.setFechaModificacion(LocalDateTime.parse(dto.getFechaModificacion()));
        return entidad;
    }

    @Override
    public JpaRepository<CatalogosDetalle, Long> getRepository() {
        return catalogosDetalleRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "CatalogosDetalle";
    }

    @Override
    public Long getIdUsuario(CatalogoDetalleDTO dto) {
        // Aquí deberías implementar la lógica para obtener el ID del usuario

        return dto.getUsuarioModificacion() != null ? dto.getUsuarioModificacion() : 1L;
    }
}