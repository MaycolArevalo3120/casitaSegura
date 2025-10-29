package cl.javadevs.springsecurityjwt.services.servicesWebSocket;


import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.ArrayList;
import java.util.List;

@Component
public class EventoWebSocketHandler extends TextWebSocketHandler {

    private final List<WebSocketSession> sesiones = new ArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sesiones.add(session);
        System.out.println("✅ Cliente WebSocket conectado: " + session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sesiones.remove(session);
        System.out.println("❌ Cliente WebSocket desconectado: " + session.getId());
    }

    // Método público para enviar mensajes a los clientes conectados
    public void enviarComando(String mensaje) {
        for (WebSocketSession session : sesiones) {
            if (session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(mensaje));
                } catch (Exception e) {
                    System.err.println("⚠️ Error al enviar mensaje: " + e.getMessage());
                }
            }
        }
    }
}