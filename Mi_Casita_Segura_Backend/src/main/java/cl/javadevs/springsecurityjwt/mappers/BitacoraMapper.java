package cl.javadevs.springsecurityjwt.mappers;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BitacoraMapper<D, E> {
    Long getId(D dto);
    E toEntity(D dto);
    JpaRepository<E, Long> getRepository();
    String getNombreEntidad(); // "Catalogos", "Usuario", etc.
    Long getIdUsuario(D dto);
}
