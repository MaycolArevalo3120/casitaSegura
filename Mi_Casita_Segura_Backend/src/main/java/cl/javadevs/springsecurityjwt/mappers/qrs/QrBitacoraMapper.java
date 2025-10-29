package cl.javadevs.springsecurityjwt.mappers.qrs;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.QR;
import cl.javadevs.springsecurityjwt.repositories.IQrRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class QrBitacoraMapper implements BitacoraMapper<QrDTO,QR> {
    private final IQrRepository qrRepository;

    @Override
    public Long getId(QrDTO dto) {
        return dto.getIdQr();
    }

    @Override
    public QR toEntity(QrDTO dto) {
        QR entidad = new QR();
        entidad.setIdQr(dto.getIdQr());
        entidad.setFechaGeneracion(dto.getFechaGeneracion());
        entidad.setEstadoIntentos(dto.getEstadoIntentos());
        entidad.setId_usuario_genero(dto.getId_usuario_genero());

        return entidad;
    }

    @Override
    public JpaRepository<QR, Long> getRepository() {
        return qrRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "QR";
    }

    @Override
    public Long getIdUsuario(QrDTO dto) {
        return dto.getIdUsuario() != null ? dto.getIdUsuario() : 1L;
    }
}
