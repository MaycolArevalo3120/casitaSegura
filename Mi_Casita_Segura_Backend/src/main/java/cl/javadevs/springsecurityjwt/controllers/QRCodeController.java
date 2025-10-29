package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.dtos.QrValitacionDTO;
import cl.javadevs.springsecurityjwt.services.QRCodeService;
import cl.javadevs.springsecurityjwt.services.QrService;
import cl.javadevs.springsecurityjwt.services.servicesWebSocket.EventoWebSocketHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = {"http://localhost:4200", "https://90mq3llg-4200.use.devtunnels.ms","https://aerolinealosprimos.azurewebsites.net"}, maxAge = 3600)

@RestController
@RequestMapping("/api/auth/")
public class QRCodeController {
    private final EventoWebSocketHandler webSocketHandler;
    private final QRCodeService qrCodeService;
    private final QrService qrService;

    public QRCodeController(EventoWebSocketHandler webSocketHandler, QRCodeService qrCodeService, QrService qrService) {
        this.webSocketHandler = webSocketHandler;
        this.qrCodeService = qrCodeService;
        this.qrService = qrService;
    }

    @PostMapping("validar")
    public ResponseEntity<?> validarQR(@RequestBody QrValitacionDTO qrRequest) {

        // lógica para validar QR...
        boolean esValido = qrCodeService.validarQR(qrRequest.getEmail(), qrRequest.getValorQr(),qrRequest.getIdUsuario(),qrRequest.getEsEntrada()); // resultado de la lógica

        if (esValido) {
            if (qrRequest.getEsEntrada()) {
                webSocketHandler.enviarComando("abrir entrada");
            } else {
                webSocketHandler.enviarComando("abrir salida");
            }
            return ResponseEntity.ok(Map.of("mensaje", "QR válido"));
        } else {
            return ResponseEntity.status(403).body("QR inválido");
        }
    }
    @GetMapping(value = "listarId/{id}", headers = "Accept=application/json")
    public Optional<QrDTO> obtenerQrId(@PathVariable Long id) {
        return qrService.getQrByIdUsuario(id);
    }
}
