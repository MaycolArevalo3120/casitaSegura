package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatalogosDetalleRepository extends JpaRepository<CatalogosDetalle, Long> {
    List<CatalogosDetalle> findByCatalogos_IdCatalogo(Long idCatalogo);

}
