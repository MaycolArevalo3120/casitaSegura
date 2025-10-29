package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.Cobros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CobrosRepository extends JpaRepository<Cobros, Long> {
    List<Cobros> findByResidenciaIdResidenciaAndEstado(Long idResidencia, Long estado);

}
