package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.dtos.AreasComunesDTO;
import cl.javadevs.springsecurityjwt.models.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Long> {

    @Query("""
    SELECT NEW cl.javadevs.springsecurityjwt.dtos.AreasComunesDTO(
        cd.idCatalogoDetalle, cd.descripcion
        ) from CatalogosDetalle cd
             inner join cd.catalogos c
                 where  c.idCatalogo = 9 AND cd.idCatalogoDetalle not in  (
              select  r.tipoReservacion
              from Reservacion r
              where r.estado =19 )
    """)
    List<AreasComunesDTO> findAreasComunesDTO();
}
