package cl.javadevs.springsecurityjwt.dtos;


import java.time.LocalDateTime;

/**
 * DTO para la entidad Catalogos donde es más util si no necesitas lógica adicional ni mutabilidad
 * @param descripcion
 * @param estado
 * @param usuarioCreacion
 * @param usuarioModificacion
 * @param fechaCreacion
 * @param fechaModificacion
 * @param idCatalogo
 */
public record CatalogosDTO(
    String descripcion,
    Boolean estado,
    Long usuarioCreacion,
    Long usuarioModificacion,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaModificacion,
    Long idCatalogo
) {}
