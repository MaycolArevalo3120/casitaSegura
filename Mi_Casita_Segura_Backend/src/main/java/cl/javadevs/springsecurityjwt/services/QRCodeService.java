package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.mappers.qrs.QrMapper;
import cl.javadevs.springsecurityjwt.models.QR;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IQrRepository;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.services.servicesCorreo.CorreoService;
import cl.javadevs.springsecurityjwt.services.servicesImplementations.QrServiceImpl;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
@Service
public class QRCodeService {

    private final Storage storage;
    private final IQrRepository qrRepository;
    private final PasswordEncoder passwordEncoder;
    private final IUsuariosRepository usuariosRepository;
    private final QrService qrService;
    private final QrServiceImpl qrServiceImpl;
    private final CorreoService emailService;
    private final MovimientosService movimientosService;
    private final QrMapper qrMapper;
    private final Long ACCESO_TALANQUERA = 11L;
    private final Long INGRESO_RESIDENCIAL = 13L;
    private final Long ENGRESO_RESIDENCIAL = 14L;

    @Value("${google.cloud.bucket.name}")

    private String bucketName;

    private final String FOLDER_NAME = "QRs/";

    @Autowired
    public QRCodeService(Storage storage, IQrRepository qrRepository, PasswordEncoder passwordEncoder, IUsuariosRepository usuariosRepository, QrService qrService, QrServiceImpl qrServiceImpl, CorreoService emailService, MovimientosService movimientosService, QrMapper qrMapper) {
        this.storage = storage;
        this.qrRepository = qrRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuariosRepository = usuariosRepository;
        this.qrService = qrService;
        this.qrServiceImpl = qrServiceImpl;
        this.emailService = emailService;
        this.movimientosService = movimientosService;
        this.qrMapper = qrMapper;
    }

    public void crear(Usuarios usuario,String tipoQr,Long idUsuarioCreo) throws Exception {
        String qrString = usuario.getEmail() + usuario.getTelefono();
        String encodedQr = passwordEncoder.encode(qrString);

        // Generar y subir QR a Google Cloud Storage
        String fileName = FOLDER_NAME + qrString + ".png";
        String publicUrl = uploadQRCode(encodedQr, fileName);

        // Guardar en la base de datos
        QR nuevoQr = new QR();
        nuevoQr.setCodigo_qr(encodedQr);
        nuevoQr.setFechaGeneracion(new Date());
        nuevoQr.setEstadoIntentos(tipoQr);
        nuevoQr.setUsuario(usuario);
        nuevoQr.setId_usuario_genero(idUsuarioCreo);
        usuario.setFechaCreacion(new Date());
        usuario.setUsuarioCreacion(idUsuarioCreo); // Cambia esto según tu lógica
        usuario.setQr(nuevoQr);

        usuariosRepository.save(usuario);
        //Enviar el QR por WhatsApp
        //sendWhatsAppMessage(publicUrl, usuario.getTelefono());
    }

    private BitMatrix generateQRCode(String text, int width, int height) throws Exception {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        return qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);
    }

    private String uploadQRCode(String text, String fileName) throws Exception {
        BitMatrix bitMatrix = generateQRCode(text, 300, 300);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Convertir el BitMatrix directamente a un stream PNG
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        byte[] qrBytes = outputStream.toByteArray();

        BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, fileName)
                .setContentType("image/png")
                .build();
        storage.create(blobInfo, qrBytes);

        return String.format("https://storage.cloud.google.com/%s/%s", bucketName, fileName);

    }

    private String uploadQRCodeFirma(String text, String fileName) throws Exception {
        BitMatrix bitMatrix = generateQRCode(text, 300, 300);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Convertir el QR a flujo de bytes
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        byte[] qrBytes = outputStream.toByteArray();

        // Subir el archivo sin establecer ACL manual
        BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, fileName)
                .setContentType("image/png")
                .build();
        storage.create(blobInfo, qrBytes);

        // Generar la URL firmada válida por 24 horas
        URL signedUrl = storage.signUrl(
                blobInfo,
                24, // Tiempo en horas
                TimeUnit.HOURS,
                Storage.SignUrlOption.withV4Signature());

        return signedUrl.toString();
    }


    private void sendWhatsAppMessage(String publicUrl, String numero) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        try{
            System.out.println("Enviando mensaje a WhatsApp con URL: " + publicUrl);
            Message message = Message.creator(
                            new PhoneNumber("whatsapp:+502".concat(numero)),
                            new PhoneNumber("whatsapp:+14155238886"),
                            "Aquí tienes tu código QR: " + publicUrl)
                    //.setMediaUrl(Promoter.listOfOne(URI.create(publicUrl)))
                    .create();
            System.out.println("Mensaje enviado con SID: " + message.getSid());
        }catch (Exception e){
            e.printStackTrace();
        }


    }

    public boolean validarQR(String email, String valorQr, Long idUsuario, boolean esEntrada) {
        boolean qrValido = false;
        //QrDTO valQr = qrService.getQrByIdUsuario(idUsuario).orElse(null);
        Optional<QR> valQrCode = qrService.findQrPorCodigoQr(valorQr);
        QrDTO valQr = valQrCode.map(qrMapper::toDTO).orElse(null);

        assert valQr != null;
        Optional<Usuarios> usuarioOpt = usuariosRepository.findById(valQrCode.get().getUsuario().getIdUsuario());
        Usuarios usuario = usuarioOpt.get();
        String textoPlano = usuario.getEmail() + usuario.getTelefono();
        if (esEntrada){
            // Determinamos el tipo de QR basado en estadoIntentos
            String estadoIntentos = valQr.getEstadoIntentos();

            if (Objects.nonNull(estadoIntentos) && "Permanente".equalsIgnoreCase(estadoIntentos)) {
                // Acceso a QR permanente
                qrValido = passwordEncoder.matches(textoPlano, valorQr);
            }
            else {
                try {
                    // QR de intentos con contador
                    int intentos = Integer.parseInt(estadoIntentos);

                    if (intentos > 0 && passwordEncoder.matches(textoPlano, valorQr)) {
                        // Decrementar intentos y actualizar
                        intentos--;
                        valQr.setEstadoIntentos(String.valueOf(intentos));

                        //Actualizar el QR en la base de datos
                        qrServiceImpl.updateQr(valQr);

                        //registrar el movimiento
                        movimientosService.saveMovimiento(valQr, INGRESO_RESIDENCIAL, ACCESO_TALANQUERA); // Asumiendo tipoMovimiento 1 y idModoAcceso 1


                        qrValido = true;
                        emailService.enviarCorreo(email, "Ingreso Residencial", "Estimado Visitante\n" +
                                "Gracias por visitar nuestro Residencial Mi Casita Segura\n" +
                                " \n" +
                                "Te notificamos, te quedan " + intentos + "intentos restantes. Disfruta tu estadia! " );
                    } else {
                        qrValido = false;
                        emailService.enviarCorreo(email, "Ingreso Residencial", "QR inválido o sin intentos disponibles");
                        System.out.println("QR inválido o sin intentos disponibles");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Formato inválido en estadoIntentos: " + estadoIntentos);
                    qrValido = false;
                }
            }

            usuariosRepository.buscarAlUsuario(email).ifPresent(System.out::println);
        }
        else {
            assert valQr != null;
            if(passwordEncoder.matches(textoPlano, valorQr)){
                movimientosService.saveMovimiento(valQr, ENGRESO_RESIDENCIAL, ACCESO_TALANQUERA); // Asumiendo tipoMovimiento 1 y idModoAcceso 1

                qrValido = true;
            }
        }
        return qrValido;
    }


}

