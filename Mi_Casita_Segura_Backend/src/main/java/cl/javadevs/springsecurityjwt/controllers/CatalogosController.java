package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.CatalogoDetalleDTO;
import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;
import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import cl.javadevs.springsecurityjwt.repositories.CatalogosDetalleRepository;
import cl.javadevs.springsecurityjwt.services.CatalogosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos/")
@RequiredArgsConstructor
public class CatalogosController {

    private final CatalogosService catalogosService;
    private final CatalogosDetalleRepository detalleRepository;

    @PostMapping("crear")
    public void crearDetalle(@RequestBody CatalogosDTO dto) {
        catalogosService.crearCatalogo(dto);
    }

    @GetMapping("listar")
    public ResponseEntity<List<CatalogosDTO>> listar() {
        return ResponseEntity.ok(catalogosService.obtenerCatalogos());
    }
    @PostMapping("crear_detalle")
    public void crearCatalogoDetalle(@RequestBody CatalogosDTO dto) {
        catalogosService.crearCatalogoDetalle(dto);
    }
    @PutMapping("actualizar")
    public ResponseEntity<CatalogosDTO> actualizarCatalogo(
            @RequestBody CatalogosDTO dto) {

        CatalogosDTO actualizado = catalogosService.updateCatalogo(dto);
        return ResponseEntity.ok(actualizado);
    }
    @PutMapping("actualizar_detalle")
    public ResponseEntity<CatalogoDetalleDTO> actualizarCatalogoDetalle(
            @RequestBody CatalogoDetalleDTO dto) {

        CatalogoDetalleDTO actualizado = catalogosService.updateCatalogoDetalle(dto);
        return ResponseEntity.ok(actualizado);
    }
    @GetMapping("detalle/{idCatalogo}")
    public ResponseEntity<List<CatalogoDetalleDTO>> obtenerDetallesPorCatalogo(@PathVariable Long idCatalogo) {
        List<CatalogosDetalle> lista = detalleRepository.findByCatalogos_IdCatalogo(idCatalogo);
        List<CatalogoDetalleDTO> dtoList = lista.stream()
                .map(item -> new CatalogoDetalleDTO(
                        item.getIdCatalogoDetalle(),
                        item.getDescripcion(),
                        item.isEstado(),
                        item.getUsuarioCreacion(),
                        item.getUsuarioModificacion(),
                        item.getFechaCreacion() != null ? item.getFechaCreacion().toString() : null,
                        item.getFechaModificacion() != null ? item.getFechaModificacion().toString() : null,
                        item.getCatalogos().getIdCatalogo()
                )).toList();

        return ResponseEntity.ok(dtoList);
    }
}

