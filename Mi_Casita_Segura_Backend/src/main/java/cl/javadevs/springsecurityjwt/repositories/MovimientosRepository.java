package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.MovimientosResidenciale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovimientosRepository extends JpaRepository<MovimientosResidenciale, Long> {
}
