package cl.javadevs.springsecurityjwt.mappers.catalogos;
import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Catalogos;
import cl.javadevs.springsecurityjwt.repositories.CatalogosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CatalogosBitacoraMapper implements BitacoraMapper<CatalogosDTO, Catalogos> {

    private final CatalogosRepository catalogosRepository;

    @Override
    public Long getId(CatalogosDTO dto) {
        return dto.idCatalogo();
    }

    @Override
    public Catalogos toEntity(CatalogosDTO dto) {
        Catalogos entidad = new Catalogos();
        entidad.setIdCatalogo(dto.idCatalogo());
        entidad.setDescripcion(dto.descripcion());
        entidad.setEstado(dto.estado());
        entidad.setUsuarioCreacion(dto.usuarioCreacion());
        entidad.setUsuarioModificacion(dto.usuarioModificacion());
        entidad.setFechaCreacion(dto.fechaCreacion());
        entidad.setFechaModificacion(dto.fechaModificacion());
        return entidad;
    }

    @Override
    public JpaRepository<Catalogos, Long> getRepository() {
        return catalogosRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Catalogos";
    }

    @Override
    public Long getIdUsuario(CatalogosDTO dto) {
        return dto.usuarioModificacion();
    }
}

