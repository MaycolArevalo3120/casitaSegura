package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.CatalogoDetalleDTO;
import cl.javadevs.springsecurityjwt.dtos.CatalogosDTO;

import java.util.List;

public interface CatalogosService {
    public void crearCatalogo(CatalogosDTO dto);
    public void crearCatalogoDetalle(CatalogosDTO dto);
    List<CatalogosDTO> obtenerCatalogos();
    public CatalogosDTO updateCatalogo(CatalogosDTO dto);
    public CatalogoDetalleDTO updateCatalogoDetalle(CatalogoDetalleDTO dto);
}
