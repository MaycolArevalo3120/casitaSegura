package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.dtos.UsuariosDTO;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsuariosRepository extends JpaRepository<Usuarios, Long> {
    //Método para poder buscar un usuario mediante su nombre
    Optional<Usuarios> findByUsername(String username);

    Optional<Usuarios> findByEmail(String email);

    //Método para poder buscar un usuario mediante su ID
    Optional<Usuarios> findByIdUsuario(Long idUsuario);

    //@Modifying
    /*@Query(  value = "SELECT u.dpi,u.email, u.lastname, u.username, u.id_usuario as idUsuario, q.id_qr as idQr, q.qr FROM mi_casita_segura.usuario u " +
            "INNER JOIN mi_casita_segura.usuarios_roles ur ON u.id_usuario = ur.usuario_id " +
            "INNER JOIN mi_casita_segura.role r ON ur.role_id = r.id_role " +
            "INNER JOIN mi_casita_segura.qr q ON u.id_usuario = q.id_usuario " +
            "WHERE u.email = :Pemal", nativeQuery = true)*/
    @Query("""
    SELECT new cl.javadevs.springsecurityjwt.dtos.UsuariosDTO(
        u.dpi, u.email, u.lastname, u.username, u.idUsuario, q.idQr, q.codigo_qr, r.name, u.telefono
    )
    FROM Usuarios u
    inner JOIN u.roles r
    inner JOIN u.qr q
    WHERE u.email = :email
""")
    //Optional<UsuariosProjection> buscarAlUsuario(@Param("Pemal") String username);
    Optional<UsuariosDTO> buscarAlUsuario(@Param("email") String email);

    Boolean existsByEmail(String email);

    @Query("""
    SELECT new cl.javadevs.springsecurityjwt.dtos.UsuariosDTO(
        u.dpi, u.email, u.lastname, u.username, u.idUsuario, q.idQr, q.codigo_qr, r.name,u.telefono
    )
    FROM Usuarios u
    JOIN u.roles r
    JOIN u.qr q
    WHERE u.usuarioCreacion = :idUsuario AND r.idRole = 5
""")
    List<UsuariosDTO> obtenerVisitantesPorCreador(@Param("idUsuario") Long idUsuario);
    Optional<Usuarios> findByDpi(String dpi);
    Optional<Usuarios> findByTelefono(String telefono);

}
