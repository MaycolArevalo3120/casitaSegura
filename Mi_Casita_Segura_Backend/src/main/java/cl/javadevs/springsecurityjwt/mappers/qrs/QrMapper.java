package cl.javadevs.springsecurityjwt.mappers.qrs;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.models.QR;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QrMapper {
    // Aquí puedes definir los métodos de mapeo entre DTO y entidad QR
    // Por ejemplo:
    // QR toEntity(QrDTO qrDTO);
    // QrDTO toDTO(QR qr);
    QR toentity(QrDTO dto);
    QrDTO toDTO(QR entity);
}
