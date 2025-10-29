package cl.javadevs.springsecurityjwt.services.servicesCorreo;

public interface CorreoService {
    public void enviarCorreo(String para, String asunto, String cuerpo);
}
