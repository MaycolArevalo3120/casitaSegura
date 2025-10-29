package cl.javadevs.springsecurityjwt.mapper;

// src/test/java/cl/javadevs/springsecurityjwt/mappers/UsuariosMapperTest.java

import cl.javadevs.springsecurityjwt.dtos.UsuarioDTO;
import cl.javadevs.springsecurityjwt.mappers.usuairos.UsuariosMapper;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UsuariosMapperTest {

    private final UsuariosMapper mapper = new UsuariosMapper() {
        @Override
        public UsuarioDTO toDTO(Usuarios entry) {
            if (entry == null) {
                return null;
            }
            UsuarioDTO dto = new UsuarioDTO();
            dto.setIdUsuario(entry.getIdUsuario());
            dto.setUsername(entry.getUsername());
            dto.setLastname(entry.getLastname());
            dto.setEmail(entry.getEmail());
            dto.setDpi(entry.getDpi());
            dto.setTelefono(entry.getTelefono());
            dto.setTelefonoEmergencia(entry.getTelefonoEmergencia());
            dto.setResidencia(entry.getResidencia());
            dto.setEstado(entry.isEstado());
            return dto;
        }

        @Override
        public Usuarios toEntity(UsuarioDTO dto) {
            if (dto == null) {
                return null;
            }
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
    };

    @Test
    void testToDTO() {
        Usuarios usuario = new Usuarios();
        usuario.setIdUsuario(1L);
        usuario.setUsername("testuser");
        usuario.setLastname("Test");
        usuario.setEmail("test@example.com");
        usuario.setDpi("123456789");
        usuario.setTelefono("12345678");
        usuario.setTelefonoEmergencia("87654321");
        usuario.setResidencia(2L);
        usuario.setEstado(true);

        UsuarioDTO dto = mapper.toDTO(usuario);

        assertThat(dto).isNotNull();
        assertThat(dto.getIdUsuario()).isEqualTo(1L);
        assertThat(dto.getUsername()).isEqualTo("testuser");
        assertThat(dto.getLastname()).isEqualTo("Test");
        assertThat(dto.getEmail()).isEqualTo("test@example.com");
        assertThat(dto.getDpi()).isEqualTo("123456789");
        assertThat(dto.getTelefono()).isEqualTo("12345678");
        assertThat(dto.getTelefonoEmergencia()).isEqualTo("87654321");
        assertThat(dto.getResidencia()).isEqualTo(2L);
        assertThat(dto.isEstado()).isTrue();
    }

    @Test
    void testFromDTO() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(1L);
        dto.setUsername("testuser");
        dto.setLastname("Test");
        dto.setEmail("test@example.com");
        dto.setDpi("123456789");
        dto.setTelefono("12345678");
        dto.setTelefonoEmergencia("87654321");
        dto.setResidencia(2L);
        dto.setEstado(true);

        Usuarios usuario = mapper.toEntity(dto);

        assertThat(usuario).isNotNull();
        assertThat(usuario.getIdUsuario()).isEqualTo(1L);
        assertThat(usuario.getUsername()).isEqualTo("testuser");
        assertThat(usuario.getLastname()).isEqualTo("Test");
        assertThat(usuario.getEmail()).isEqualTo("test@example.com");
        assertThat(usuario.getDpi()).isEqualTo("123456789");
        assertThat(usuario.getTelefono()).isEqualTo("12345678");
        assertThat(usuario.getTelefonoEmergencia()).isEqualTo("87654321");
        assertThat(usuario.getResidencia()).isEqualTo(2L);
        assertThat(usuario.isEstado()).isTrue();
    }


}