package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion;
import cl.javadevs.springsecurityjwt.dtos.CatalogoDetalleDTO;
import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;
import cl.javadevs.springsecurityjwt.mappers.catalogos.CatalogosDetalleMapper;
import cl.javadevs.springsecurityjwt.mappers.catalogos.CatalogosMapper;
import cl.javadevs.springsecurityjwt.models.Catalogos;
import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import cl.javadevs.springsecurityjwt.repositories.CatalogosDetalleRepository;
import cl.javadevs.springsecurityjwt.repositories.CatalogosRepository;
import cl.javadevs.springsecurityjwt.services.CatalogosService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CatalogosServiceImpl implements CatalogosService {
    private final CatalogosDetalleRepository detalleRepository;
    private final CatalogosRepository catalogosRepository;
    private final CatalogosMapper catalogosMapper;
    private final CatalogosDetalleMapper catalogosDetalleMapper;

    @Override
    public void crearCatalogo(CatalogosDTO dto) {
        Catalogos catalogos = new Catalogos();
        catalogos.setDescripcion(dto.descripcion());
        catalogos.setEstado(dto.estado());
        catalogos.setFechaCreacion(dto.fechaCreacion());
        catalogos.setFechaModificacion(dto.fechaModificacion());
        catalogos.setUsuarioCreacion(dto.usuarioCreacion());
        catalogos.setUsuarioModificacion(dto.usuarioModificacion());
        catalogosRepository.save(catalogos);
    }

    @Override
    public void crearCatalogoDetalle(CatalogosDTO dto) {
        CatalogosDetalle catalogosDetalle = new CatalogosDetalle();
        catalogosDetalle.setDescripcion(dto.descripcion());
        catalogosDetalle.setEstado(dto.estado());
        catalogosDetalle.setFechaCreacion(dto.fechaCreacion());
        catalogosDetalle.setFechaModificacion(dto.fechaModificacion());
        catalogosDetalle.setUsuarioCreacion(dto.usuarioCreacion());
        catalogosDetalle.setUsuarioModificacion(dto.usuarioModificacion());
        Optional<Catalogos> catalogos = catalogosRepository.findById(dto.idCatalogo());
        if (catalogos.isPresent()) {
            catalogosDetalle.setCatalogos(catalogos.get());

        } else {
            throw new RuntimeException("Catalogo no encontrado");
        }
        detalleRepository.save(catalogosDetalle);

    }


    @Override
    public List<CatalogosDTO> obtenerCatalogos() {
        return catalogosRepository.findAll().stream()
                .map(catalogosMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @BitacoraOperacion
    public CatalogosDTO updateCatalogo(CatalogosDTO dto) {
        Catalogos existente = catalogosRepository.findById(dto.idCatalogo())
                .orElseThrow(() -> new RuntimeException("Catálogo no encontrado"));

        // Solo actualiza si no vienen nulos
        if (dto.descripcion() != null) existente.setDescripcion(dto.descripcion());
        if (dto.estado() != null) existente.setEstado(dto.estado());
        if (dto.usuarioModificacion() != null) existente.setUsuarioModificacion(dto.usuarioModificacion());
        if (dto.fechaModificacion() != null) existente.setFechaModificacion(dto.fechaModificacion());
        if (dto.fechaCreacion() != null) existente.setFechaCreacion(dto.fechaCreacion());
        if (dto.usuarioCreacion() != null) existente.setUsuarioCreacion(dto.usuarioCreacion());

        Catalogos actualizado = catalogosRepository.save(existente);
        return catalogosMapper.toDTO(actualizado);
    }

    @Override
    @BitacoraOperacion
    public CatalogoDetalleDTO updateCatalogoDetalle(CatalogoDetalleDTO dto) {
        CatalogosDetalle existente = detalleRepository.findById(dto.getIdCatalogoDetalle())
                .orElseThrow(() -> new RuntimeException("Catálogo no encontrado"));

        // Solo actualiza si no vienen nulos
        if (dto.getDescripcion() != null) existente.setDescripcion(dto.getDescripcion());
        if (dto.getEstado() != null) existente.setEstado(dto.getEstado());
        if (dto.getUsuarioModificacion() != null) existente.setUsuarioModificacion(dto.getUsuarioModificacion());
        if (dto.getFechaCreacion() != null) existente.setFechaModificacion(LocalDateTime.parse(dto.getFechaCreacion()));
        if (dto.getFechaCreacion() != null) existente.setFechaCreacion(LocalDateTime.parse(dto.getFechaCreacion()));
        if (dto.getUsuarioCreacion() != null) existente.setUsuarioCreacion(dto.getUsuarioCreacion());

        CatalogosDetalle actualizado = detalleRepository.save(existente);
        return catalogosDetalleMapper.toDTO(actualizado);
    }

}
