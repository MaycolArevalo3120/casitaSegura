package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.constants.CustomResponse;
import cl.javadevs.springsecurityjwt.dtos.*;
import cl.javadevs.springsecurityjwt.mappers.usuairos.UsuariosMapper;
import cl.javadevs.springsecurityjwt.mappers.usuairos.UsuariosMapper;
import cl.javadevs.springsecurityjwt.models.QR;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.models.Roles;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IRolesRepository;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.security.JwtGenerador;
import cl.javadevs.springsecurityjwt.services.QRCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

//@CrossOrigin(origins = {"http://localhost:4200", "https://90mq3llg-4200.use.devtunnels.ms","https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net"}, maxAge = 3600)

@RestController
@RequestMapping("/api/auth/")
public class RestControllerAuth {
    private AuthenticationManager authenticationManager;
    private PasswordEncoder passwordEncoder;
    private IRolesRepository rolesRepository;
    private IUsuariosRepository usuariosRepository;
    private JwtGenerador jwtGenerador;
    private QRCodeService qrCodeService;
    private UsuariosMapper usuariosMapper;
    @Autowired

    public RestControllerAuth(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, QRCodeService qrCodeService, IRolesRepository rolesRepository, IUsuariosRepository usuariosRepository, JwtGenerador jwtGenerador, UsuariosMapper usuariosMapper) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.rolesRepository = rolesRepository;
        this.usuariosRepository = usuariosRepository;
        this.jwtGenerador = jwtGenerador;
        this.qrCodeService = qrCodeService;
        this.usuariosMapper = usuariosMapper;
    }

    @PostMapping("register")
    public ResponseEntity<String> registrar(@RequestBody RegistroDTO registroDTO) throws Exception {
        if (Boolean.TRUE.equals(usuariosRepository.existsByEmail(registroDTO.getEmail()))) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(CustomResponse.CR203.getMensaje()+CustomResponse.CR203.getCodigo());
        }

        Usuarios usuarios = new Usuarios();
        usuarios.setUsername(registroDTO.getUsername());
        usuarios.setPassword(passwordEncoder.encode(registroDTO.getPassword()));
        usuarios.setResidencia(registroDTO.getResidencia());
        usuarios.setEmail(registroDTO.getEmail());
        usuarios.setDpi(registroDTO.getDpi());
        usuarios.setTelefono(registroDTO.getTelefono());
        usuarios.setTelefonoEmergencia(registroDTO.getTelefonoEmergencia());
        usuarios.setLastname(registroDTO.getLastname());
        usuarios.setEstado(registroDTO.getEstado());
        usuarios.setFechaNacimiento(registroDTO.getFechaNacimiento());
        usuarios.setNacionalidad(registroDTO.getNacionalidad());
        usuarios.setCodigoTelAare(registroDTO.getCodigoTelAare());
        usuarios.setUsuarioCreacion(registroDTO.getIdUsuairoCreacion());


        Roles roles = rolesRepository.findById(registroDTO.getRole()).get();
        usuarios.setRoles(Collections.singletonList(roles));
        qrCodeService.crear(usuarios,registroDTO.getTipoCodigoQR(),registroDTO.getIdUsuairoCreacion());
        if (Boolean.TRUE.equals(usuariosRepository.existsByEmail(registroDTO.getEmail()))) {
            return ResponseEntity.ok(CustomResponse.CR206.getMensaje() +" Código de"+ CustomResponse.CR206.getCodigo());
        }

        return ResponseEntity.badRequest().build();
    }

    //Metodo para poder loguear un usuario y obtener un token
    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dtoLogin) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dtoLogin.getEmail(), dtoLogin.getPassword())
            );

            Usuarios usuario = usuariosRepository.findByEmail(dtoLogin.getEmail())
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            System.out.println("Este es el id del resicencial: " + usuario.getResidencia());
            String token = jwtGenerador.generarToken(authentication, usuario.getIdUsuario(),usuario.getResidencia());

            // Obtener detalles del usuario autenticado
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            List<String> roles = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            // Tomamos solo el primer rol (suponiendo que cada usuario tiene solo uno)
            String userRole = roles.isEmpty() ? "USER" : roles.get(0);

            // Obtener el usuario de la base de datos usando su email


            return ResponseEntity.ok(new AuthRespuestaDTO(token, userRole, usuario.getUsername(), usuario.getLastname(),dtoLogin.getEmail(), usuario.getIdUsuario()));

        } catch (BadCredentialsException e) {
            if (e.getMessage().contains("Bad credentials") || e.getMessage().contains("Credenciales erróneas")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña o correo no válido.");
            }
            return ResponseEntity.status(CustomResponse.CR205.getCodigo()).body(CustomResponse.CR205.getMensaje());
        }
    }
    @GetMapping("visitantes/{idUsuario}")
    public ResponseEntity<List<UsuariosDTO>> obtenerVisitantesCreados(@PathVariable Long idUsuario) {
        List<UsuariosDTO> visitantes = usuariosRepository.obtenerVisitantesPorCreador(idUsuario);
        return ResponseEntity.ok(visitantes);
    }

        @GetMapping("/buscar")
        public ResponseEntity<UsuarioDTO> buscarUsuario(
                @RequestParam(required = false) String correo,
                @RequestParam(required = false) String dpi,
                @RequestParam(required = false) String telefono) {

            Optional<Usuarios> resultado = Optional.empty();

            if (correo != null && !correo.isEmpty()) {
                resultado = usuariosRepository.findByEmail(correo);
            } else if (dpi != null && !dpi.isEmpty()) {
                resultado = usuariosRepository.findByDpi(dpi);
            } else if (telefono != null && !telefono.isEmpty()) {
                resultado = usuariosRepository.findByTelefono(telefono);
            }

            return resultado
                    .map(usuariosMapper::toDTO)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }
    @GetMapping("directorio")
    public ResponseEntity<List<DirectorioDTO>> obtenerDirectorio() {
        List<Usuarios> usuarios = usuariosRepository.findAll();

        List<DirectorioDTO> resultado = usuarios.stream().map(usuario -> {
            String lote = "Sin residencia";
            if (usuario.getResidencias() != null && !usuario.getResidencias().isEmpty()) {
                Residencia primera = usuario.getResidencias().get(0);
                lote = primera.getLote() != null ? primera.getLote() : "Lote no especificado";
            }

            return new DirectorioDTO(
                    usuario.getUsername(),
                    usuario.getEmail(),
                    usuario.getTelefono(),
                    lote
            );
        }).toList();

        return ResponseEntity.ok(resultado);
    }



}
