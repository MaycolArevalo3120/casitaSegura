package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion;
import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.mappers.qrs.QrMapper;
import cl.javadevs.springsecurityjwt.models.QR;
import cl.javadevs.springsecurityjwt.repositories.IQrRepository;
import cl.javadevs.springsecurityjwt.services.QrService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QrServiceImpl implements QrService {
    private final QrMapper qrMapper;
    @Override
    @BitacoraOperacion
    public QrDTO updateQr(QrDTO dto) {
        QR qrEntity = qrRepository.findById(dto.getIdQr())
                .orElseThrow(() -> new IllegalArgumentException("QR no encontrado con id: " + dto.getIdQr()));
        if (dto.getEstadoIntentos() != null) {
            qrEntity.setEstadoIntentos(dto.getEstadoIntentos());
        }
        QR qr = qrRepository.save(qrEntity);
        return qrMapper.toDTO(qr);
    }

    @Override
    public Optional<QR> findQrPorCodigoQr(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            return qrRepository.findQrPorCodigoQr(codigo);
        }
        return Optional.empty();
    }

    private final IQrRepository qrRepository;

    @Override
    public Optional<QrDTO> getQrByIdUsuario(Long idUsuario) {
        return qrRepository.getQrByIdUsuario(idUsuario);
    }
}
