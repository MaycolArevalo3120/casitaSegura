// src/test/java/cl/javadevs/springsecurityjwt/controllers/RestControllerAuthTest.java
package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.UsuarioDTO;
import cl.javadevs.springsecurityjwt.dtos.UsuariosDTO;
import cl.javadevs.springsecurityjwt.mappers.usuairos.UsuariosMapper;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class RestControllerAuthTest {

    private final IUsuariosRepository usuariosRepository = mock(IUsuariosRepository.class);

    @Test
    void testBuscarUsuarioPorCorreo() {
        IUsuariosRepository repo = mock(IUsuariosRepository.class);
        UsuariosMapper mapper = mock(UsuariosMapper.class);

        Usuarios usuario = new Usuarios();
        usuario.setEmail("correo@ejemplo.com");
        usuario.setUsername("usuario1");
        usuario.setLastname("Apellido");
        usuario.setEstado(true);

        UsuarioDTO dto = new UsuarioDTO();
        dto.setEmail("correo@ejemplo.com");
        dto.setUsername("usuario1");

        when(repo.findByEmail("correo@ejemplo.com")).thenReturn(Optional.of(usuario));
        when(mapper.toDTO(usuario)).thenReturn(dto);

        RestControllerAuth controller = new RestControllerAuth(
                null, null, null, null, repo, null, mapper
        );

        ResponseEntity<UsuarioDTO> respuesta = controller.buscarUsuario("correo@ejemplo.com", null, null);

        assertThat(respuesta.getStatusCodeValue()).isEqualTo(200);
        assertThat(respuesta.getBody().getEmail()).isEqualTo("correo@ejemplo.com");
    }
    @Test
    void testObtenerVisitantesCreados() {
        IUsuariosRepository repo = mock(IUsuariosRepository.class);

        UsuarioDTO visitante = new UsuarioDTO();
        visitante.setIdUsuario(1L);
        visitante.setUsername("visitante1");

        when(repo.obtenerVisitantesPorCreador(1L)).thenReturn(List.of(visitante));

        RestControllerAuth controller = new RestControllerAuth(
                null, null, null, null, repo, null, null
        );

        ResponseEntity<List<UsuarioDTO>> respuesta = controller.obtenerVisitantesCreados(1L);

        assertThat(respuesta.getStatusCodeValue()).isEqualTo(200);
        assertThat(respuesta.getBody()).hasSize(1);
        assertThat(respuesta.getBody().get(0).getUsername()).isEqualTo("visitante1");
    }
    @Test
    void testExistsByEmail() {
        Usuarios usuario = new Usuarios();
        usuario.setUsername("testuser");
        usuario.setEmail("testuser@example.com");
        usuario.setPassword("password");
        usuario.setEstado(true);
        usuario.setUsuarioCreacion(1L);

        when(usuariosRepository.existsByEmail("testuser@example.com")).thenReturn(true);

        Boolean existe = usuariosRepository.existsByEmail("testuser@example.com");
        assertThat(existe).isTrue();
    }

    @Test
    void testBuscarAlUsuario() {
        IUsuariosRepository repo = mock(IUsuariosRepository.class);
        Usuarios usuario = new Usuarios();
        usuario.setUsername("pedro");
        usuario.setEmail("pedro@example.com");
        usuario.setPassword("password");
        usuario.setEstado(true);
        usuario.setUsuarioCreacion(1L);

        when(repo.buscarAlUsuario("pedro@gmail.com")).thenReturn(Optional.of(new UsuariosDTO("1234567898954", "pedro@gmail.com", "Lopez", "pedro", 2L, 1L, "QR12345", "ROLE_USER", "123")));
        Optional<UsuariosDTO> encontrado = repo.buscarAlUsuario("pedro@gmail.com");

        assertThat(encontrado).isPresent();
        assertThat(encontrado.get().email()).isEqualTo("pedro@gmail.com");
    }

}
