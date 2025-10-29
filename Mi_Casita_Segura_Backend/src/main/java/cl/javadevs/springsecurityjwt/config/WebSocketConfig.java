package cl.javadevs.springsecurityjwt.config;

import cl.javadevs.springsecurityjwt.services.servicesWebSocket.ChatWebSocketHandler;
import cl.javadevs.springsecurityjwt.services.servicesWebSocket.EventoWebSocketHandler;
import cl.javadevs.springsecurityjwt.services.servicesWebSocket.JwtHandshakeInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
//@CrossOrigin(origins = {"http://localhost:4200", "https://90mq3llg-4200.use.devtunnels.ms","https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net"}, maxAge = 3600)

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final EventoWebSocketHandler handler;
    private final ChatWebSocketHandler chatWebSocketHandler;
    private final JwtHandshakeInterceptor jwtHandshakeInterceptor;

    public WebSocketConfig(EventoWebSocketHandler handler, ChatWebSocketHandler chatWebSocketHandler, JwtHandshakeInterceptor jwtHandshakeInterceptor) {
        this.handler = handler;
        this.chatWebSocketHandler = chatWebSocketHandler;
        this.jwtHandshakeInterceptor = jwtHandshakeInterceptor;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/ws/talanquera").setAllowedOrigins("*");
        registry.addHandler(chatWebSocketHandler, "/ws/chat")
                .setAllowedOrigins("*")
                .addInterceptors(jwtHandshakeInterceptor);

    }
}
