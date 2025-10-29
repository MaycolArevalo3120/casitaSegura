package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion;
import cl.javadevs.springsecurityjwt.dtos.SoportesDTO;
import cl.javadevs.springsecurityjwt.mappers.soportes.SoportesMapper;
import cl.javadevs.springsecurityjwt.models.Soportes;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.repositories.SoportesRepository;
import cl.javadevs.springsecurityjwt.services.SoportesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SoportesServiceImpl implements SoportesService {

    private final SoportesRepository soportesRepository;
    private final SoportesMapper soportesMapper;
    private final IUsuariosRepository usuariosRepository;


    @Override
    public void crearSoporte(SoportesDTO dto) {
        Soportes soporte = soportesMapper.toEntity(dto);

        if (dto.getIdUsuario() != null) {
            Usuarios usuario = usuariosRepository.findById(dto.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            soporte.setUsuario(usuario);
        }

        soportesRepository.save(soporte);
    }


    @Override
    public List<SoportesDTO> listarSoportes() {
        return soportesRepository.findAll()
                .stream()
                .map(soportesMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @BitacoraOperacion
    public SoportesDTO updateSoporte(SoportesDTO dto) {
        Soportes existente = soportesRepository.findById(dto.getIdSoporte())
                .orElseThrow(() -> new RuntimeException("Soporte no encontrado"));

        // Actualiza solo los campos enviados
        if (dto.getAsunto() != null) existente.setAsunto(dto.getAsunto());
        if (dto.getDescripcion() != null) existente.setDescripcion(dto.getDescripcion());
        if (dto.getEstado() != null) existente.setEstado(dto.getEstado());
        if (dto.getUsuarioModificacion() != null) existente.setUsuarioModificacion(dto.getUsuarioModificacion());
        if (dto.getFechaModificacion() != null) existente.setFechaModificacion(dto.getFechaModificacion());
        if (dto.getIdUsuarioAsignado() != null) existente.setIdUsuarioAsignado(dto.getIdUsuarioAsignado());

        Soportes actualizado = soportesRepository.save(existente);
        return soportesMapper.toDTO(actualizado);
    }

    @Override
    public List<SoportesDTO> listarTodos() {
        return soportesRepository.findAll()
                .stream()
                .map(soportesMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<SoportesDTO> listarPorUsuario(Long idUsuario) {
        return soportesRepository.findAll()
                .stream()
                .filter(s -> s.getUsuario() != null && s.getUsuario().getIdUsuario().equals(idUsuario))
                .map(soportesMapper::toDTO)
                .collect(Collectors.toList());
    }
    @Override
    public List<SoportesDTO> listarPorEstado(Long estado) {
        return soportesRepository.findAll()
                .stream()
                .filter(s -> s.getEstado().equals(estado))
                .map(soportesMapper::toDTO)
                .collect(Collectors.toList());
    }


}
