package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.CorrespondenciaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CorrespondenciaDetalleRepository extends JpaRepository<CorrespondenciaDetalle, Long> {
}
