package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.MensajeDTO;
import cl.javadevs.springsecurityjwt.repositories.MensajeRepository;
import cl.javadevs.springsecurityjwt.services.MensajeService;
import cl.javadevs.springsecurityjwt.services.servicesWebSocket.ChatWebSocketHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatWebSocketHandler chatHandler;
    private final MensajeService mensajeService;
    private final MensajeRepository mensajeRepository;

    public ChatController(ChatWebSocketHandler chatHandler, MensajeService mensajeService, MensajeRepository mensajeRepository) {
        this.chatHandler = chatHandler;
        this.mensajeService = mensajeService;
        this.mensajeRepository = mensajeRepository;
    }

    @GetMapping("/guardias-conectados")
    public ResponseEntity<List<String>> obtenerGuardiasConectados() {
        List<String> guardias = chatHandler.obtenerGuardiasConectados();
        return ResponseEntity.ok(guardias);
    }
    @GetMapping("/historial")
    public ResponseEntity<List<MensajeDTO>> historial(
            @RequestParam String usuario1,
            @RequestParam String usuario2
    ) {
        return ResponseEntity.ok(mensajeService.obtenerHistorial(usuario1, usuario2));
    }

    @GetMapping("/usuarios-que-me-han-escrito")
    public List<String> obtenerUsuariosConConversaciones(@RequestParam String guardia) {
        return mensajeRepository.findUsuariosConConversacionCon(guardia);
    }


}
