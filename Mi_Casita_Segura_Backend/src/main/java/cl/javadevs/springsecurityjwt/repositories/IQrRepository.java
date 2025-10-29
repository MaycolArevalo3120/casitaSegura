package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.models.QR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IQrRepository extends JpaRepository<QR, Long> {

    // Método para buscar un QR por el ID del usuario
    @Query("""
select new cl.javadevs.springsecurityjwt.dtos.QrDTO(
    q.idQr, q.fechaGeneracion, q.estadoIntentos, q.id_usuario_genero, u.idUsuario,q.codigo_qr
)
from QR q
inner join q.usuario u
where u.idUsuario = :idUsuario
""")
    Optional<QrDTO> getQrByIdUsuario(@Param("idUsuario") Long idUsuario);

    //Optional<QR> findByCodigo_qr(String codigoQr);
    @Query("SELECT q FROM QR q WHERE q.codigo_qr = :codigo")
    Optional<QR> findQrPorCodigoQr(@Param("codigo") String codigo);



}
