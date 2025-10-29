package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.MensajeDTO;
import cl.javadevs.springsecurityjwt.models.Mensaje;
import cl.javadevs.springsecurityjwt.repositories.MensajeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MensajeService {

    private final MensajeRepository mensajeRepository;

    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    public void guardarMensaje(String remitente, String destinatario, String contenido) {
        Mensaje mensaje = new Mensaje();
        mensaje.setRemitente(remitente);
        mensaje.setDestinatario(destinatario);
        mensaje.setContenido(contenido);
        mensaje.setFechaEnvio(LocalDateTime.now());
        mensajeRepository.save(mensaje);
    }

    public List<MensajeDTO> obtenerHistorial(String usuario1, String usuario2) {
        List<Mensaje> mensajes = mensajeRepository
                .findByRemitenteAndDestinatarioOrDestinatarioAndRemitenteOrderByFechaEnvio(
                        usuario1, usuario2,
                        usuario1, usuario2
                );

        return mensajes.stream()
                .map(m -> new MensajeDTO(m.getRemitente(), m.getContenido()))
                .collect(Collectors.toList());
    }
}
