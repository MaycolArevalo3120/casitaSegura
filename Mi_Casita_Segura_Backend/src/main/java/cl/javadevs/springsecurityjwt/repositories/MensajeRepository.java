package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.models.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    List<Mensaje> findByRemitenteAndDestinatarioOrDestinatarioAndRemitenteOrderByFechaEnvio(
            String remitente1, String destinatario1,
            String remitente2, String destinatario2
    );
    @Query("SELECT DISTINCT m.remitente FROM Mensaje m WHERE m.destinatario = :guardia")
    List<String> findUsuariosConConversacionCon(@Param("guardia") String guardia);

}
