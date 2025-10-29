package cl.javadevs.springsecurityjwt.services.servicesWebSocket;

import cl.javadevs.springsecurityjwt.security.JwtGenerador;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

@Component
public class JwtHandshakeInterceptor implements HandshakeInterceptor {
    private JwtGenerador jwtService;

    public JwtHandshakeInterceptor(JwtGenerador jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {
        if (request instanceof ServletServerHttpRequest servletRequest) {
            HttpServletRequest req = servletRequest.getServletRequest();

            String token = req.getParameter("token");

            if (token != null && jwtService.validarToken(token)) {
                String usuario = jwtService.obtenerUsernameDeJwt(token);
                String rol = jwtService.obtenerRolDeJwt(token); // Agrega este mrtodo a JwtService

                attributes.put("usuario", usuario);
                attributes.put("rol", rol);
                return true; // ✅ Conexión WebSocket permitida
            }
        }

        return false; // ❌ Rechazar conexión si no es válida
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
                               WebSocketHandler wsHandler, Exception exception) {
        // No es necesario implementar nada aquí por ahora
    }
}
