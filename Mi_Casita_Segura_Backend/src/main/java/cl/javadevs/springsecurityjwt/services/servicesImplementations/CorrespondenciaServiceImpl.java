package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.dtos.CorrespondenciaDTO;
import cl.javadevs.springsecurityjwt.mappers.correspondencia.CorrespondenciaMapper;
import cl.javadevs.springsecurityjwt.models.CatalogosDetalle;
import cl.javadevs.springsecurityjwt.models.Correspondencia;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.CatalogosDetalleRepository;
import cl.javadevs.springsecurityjwt.repositories.CorrespondenciaRepository;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.services.CorrespondenciaService;
import cl.javadevs.springsecurityjwt.services.MensajeService;
import cl.javadevs.springsecurityjwt.services.servicesCorreo.CorreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CorrespondenciaServiceImpl implements CorrespondenciaService {

    private final CorrespondenciaRepository correspondenciaRepository;
    private final CorreoService correoService;
    private final CorrespondenciaMapper correspondenciaMapper;
    private final IUsuariosRepository usuariosRepository;
    private final MensajeService mensajeService;
    private final CatalogosDetalleRepository catalogosDetalleRepository;

    //@BitacoraOperacion
    @Override
    public void registrarCorrespondencia(CorrespondenciaDTO dto) {
        Correspondencia correspondencia = correspondenciaMapper.toEntity(dto);
        correspondencia.setEstado("Enviada");
        correspondencia.setFechaRecepcion(LocalDate.now());
        correspondenciaRepository.save(correspondencia);

        // Notificar al usuario
        Optional<Usuarios> usuario = usuariosRepository.findById(dto.getIdResidente());
        Optional<CatalogosDetalle> modoEntrega = catalogosDetalleRepository.findById(Long.valueOf(dto.getModoEntrega()));
        Optional<CatalogosDetalle> remitente = catalogosDetalleRepository.findById(dto.getRemitente());
        if (usuario.isPresent()) {
            String destinatario = usuario.get().getEmail(); // o email
            String contenido = """
Hola, se le informa que tiene una nueva correspondencia registrada a su nombre.

📦 Descripción: %s
📨 Remitente: %s
📍 Método de entrega: %s
📅 Fecha de recepción: %s

Por favor, acérquese a administración o espere al cartero según lo indicado.

Gracias por utilizar Mi Casita Segura.
""".formatted(dto.getDescripcion(), remitente.get().getDescripcion(), modoEntrega.get().getDescripcion(), LocalDate.now());

            /*mensajeService.guardarMensaje("sistema", destinatario, contenido);*/
            // si también deseas enviar por correo electrónico, puedes usar:
            correoService.enviarCorreo(destinatario, "Nueva correspondencia", contenido);
            //correoService.enviarCorreo(destinatario, "Ingreso Residencial", contenido);
        }
    }


    @Override
    public void confirmarCorrespondencia(Long idCorrespondencia){
        Correspondencia correspondencia = correspondenciaRepository.findById(idCorrespondencia)
                .orElseThrow(() -> new RuntimeException("Correspondencia no encontrada"));

        correspondencia.setEstado("Confirmado");
        correspondencia.setFechaEntrega(LocalDate.from(LocalDateTime.now()));

        correspondenciaRepository.save(correspondencia);
    }

    @Override
    public void marcarEstado(Long idCorrespondencia){
        Correspondencia correspondencia = correspondenciaRepository.findById(idCorrespondencia)
                .orElseThrow(() -> new RuntimeException("Correspondencia no encontrada"));

        if(correspondencia.getEstado().equals("Confirmado")){
            correspondencia.setEstado("Entregado");
            correspondenciaRepository.save(correspondencia);
        }else{
            correspondencia.setEstado("PENDIENTE");
            correspondenciaRepository.save(correspondencia);
        }
    }


}
