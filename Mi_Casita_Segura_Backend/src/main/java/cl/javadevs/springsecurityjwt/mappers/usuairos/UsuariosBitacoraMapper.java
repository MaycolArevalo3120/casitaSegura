package cl.javadevs.springsecurityjwt.mappers.usuairos;

import cl.javadevs.springsecurityjwt.dtos.UsuarioDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UsuariosBitacoraMapper implements BitacoraMapper<UsuarioDTO, Usuarios> {

    private final IUsuariosRepository usuariosRepository;

    @Override
    public Long getId(UsuarioDTO dto) {
        return dto.getIdUsuario();
    }

    @Override
    public Usuarios toEntity(UsuarioDTO dto) {
        Usuarios usuario = new Usuarios();
        usuario.setIdUsuario(dto.getIdUsuario());
        usuario.setUsername(dto.getUsername());
        usuario.setLastname(dto.getLastname());
        usuario.setEmail(dto.getEmail());
        usuario.setDpi(dto.getDpi());
        usuario.setTelefono(dto.getTelefono());
        usuario.setTelefonoEmergencia(dto.getTelefonoEmergencia());
        usuario.setResidencia(dto.getResidencia());
        usuario.setEstado(dto.isEstado());
        return usuario;
    }

    @Override
    public JpaRepository<Usuarios, Long> getRepository() {
        return usuariosRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Usuarios";
    }

    @Override
    public Long getIdUsuario(UsuarioDTO dto) {
        return dto.getIdUsuario() != null ? dto.getIdUsuario() : 1L;
    }
}
