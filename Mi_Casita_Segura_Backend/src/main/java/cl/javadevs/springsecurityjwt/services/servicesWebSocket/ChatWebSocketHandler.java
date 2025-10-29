package cl.javadevs.springsecurityjwt.services.servicesWebSocket;

import cl.javadevs.springsecurityjwt.services.MensajeService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> userSessions = new ConcurrentHashMap<>();
    private final MensajeService mensajeService;

    public ChatWebSocketHandler(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }


    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String username = (String) session.getAttributes().get("usuario");
        String rol = (String) session.getAttributes().get("rol");
        userSessions.put(username, session);
        System.out.println("Usuario conectado al chat: " + username + " con rol: " + rol);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String username = (String) session.getAttributes().get("usuario");
        String rol = (String) session.getAttributes().get("rol");
        userSessions.remove(username);
        System.out.println("Usuario desconectado: " + username + " con rol: " + rol);
    }

    /*@Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        String fromUser = (String) session.getAttributes().get("usuario");

        // Puedes enviar JSON con: { "to": "guardia1", "mensaje": "ayuda!" }
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(message.getPayload());

        String toUser = node.get("to").asText();
        String mensaje = node.get("mensaje").asText();

        WebSocketSession receptor = userSessions.get(toUser);
        if (receptor != null && receptor.isOpen()) {
            receptor.sendMessage(new TextMessage(
                    String.format("{\"from\": \"%s\", \"mensaje\": \"%s\"}", fromUser, mensaje)
            ));
        }
    }*/
    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        String fromUser = (String) session.getAttributes().get("usuario");

        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(message.getPayload());

        String toUser = node.get("to").asText();
        String contenido = node.get("mensaje").asText();

        // Guardar en base de datos
        mensajeService.guardarMensaje(fromUser, toUser, contenido);
        System.out.println("💾 Mensaje guardado entre " + fromUser + " y " + toUser);

        // Reenviar mensaje si receptor está conectado
        WebSocketSession receptor = userSessions.get(toUser);
        if (receptor != null && receptor.isOpen()) {
            receptor.sendMessage(new TextMessage(
                    String.format("{\"from\": \"%s\", \"mensaje\": \"%s\"}", fromUser, contenido)
            ));
        }
    }

    public List<String> obtenerGuardiasConectados() {
        List<String> guardias = new ArrayList<>();
        for (Map.Entry<String, WebSocketSession> entry : userSessions.entrySet()) {
            WebSocketSession session = entry.getValue();
            String rol = (String) session.getAttributes().get("rol");

            if ("GUARDIA_EMERGENCIAS".equals(rol)) {
                guardias.add(entry.getKey()); // nombre de usuario
            }
        }
        return guardias;
    }
}

