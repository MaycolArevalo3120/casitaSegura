package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.models.QR;

import java.util.Optional;

public interface QrService {
    public Optional<QrDTO> getQrByIdUsuario(Long idUsuario);
    public QrDTO updateQr(QrDTO dto);
    Optional<QR> findQrPorCodigoQr(String codigo);

}
