package cl.javadevs.springsecurityjwt.mappers.usuairos;

import cl.javadevs.springsecurityjwt.dtos.UsuarioDTO;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuariosMapper {
    UsuarioDTO toDTO(Usuarios entry);
    Usuarios toEntity(UsuarioDTO dto);
}
