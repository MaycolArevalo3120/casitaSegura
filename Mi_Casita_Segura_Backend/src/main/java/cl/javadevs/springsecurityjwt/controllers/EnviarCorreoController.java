package cl.javadevs.springsecurityjwt.controllers;


import cl.javadevs.springsecurityjwt.services.servicesCorreo.CorreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/")
@RequiredArgsConstructor
public class EnviarCorreoController {
    @Autowired
    private CorreoService emailService;

    @PostMapping("enviar")
    public String enviarCorreo(@RequestParam String para, @RequestParam String asunto, @RequestParam String mensaje) {
        emailService.enviarCorreo(para, asunto, mensaje);
        return "Correo enviado correctamente a " + para;
    }
}
