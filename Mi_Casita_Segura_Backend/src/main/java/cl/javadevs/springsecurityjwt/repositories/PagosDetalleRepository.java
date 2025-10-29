package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.PagosDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagosDetalleRepository extends JpaRepository<PagosDetalle, Long> {
}
