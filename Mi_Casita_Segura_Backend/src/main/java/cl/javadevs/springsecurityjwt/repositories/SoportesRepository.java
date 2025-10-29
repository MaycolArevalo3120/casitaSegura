package cl.javadevs.springsecurityjwt.repositories;


import cl.javadevs.springsecurityjwt.models.Soportes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoportesRepository extends JpaRepository<Soportes, Long> {
}
