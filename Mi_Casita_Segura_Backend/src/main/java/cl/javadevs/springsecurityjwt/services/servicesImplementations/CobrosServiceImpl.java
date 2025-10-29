package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.dtos.CobrosDTO;
import cl.javadevs.springsecurityjwt.mappers.cobros.CobrosMapper;
import cl.javadevs.springsecurityjwt.models.Cobros;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.repositories.CobrosRepository;
import cl.javadevs.springsecurityjwt.repositories.ResidenciaRepository;
import cl.javadevs.springsecurityjwt.services.CobrosService;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CobrosServiceImpl implements CobrosService {

    private final CobrosMapper cobrosMapper;
    private final CobrosRepository cobrosRepository;
    private final ResidenciaRepository residenciaRepository;
    private final EntityManager entityManager;


    public CobrosDTO crearCobro(CobrosDTO cobrosDTO) {
        Cobros cobros = cobrosMapper.toEntity(cobrosDTO);

        // Setear residencia si se incluye el ID
        if (cobrosDTO.getIdResidencia() != null) {
            Residencia residencia = residenciaRepository.findById(cobrosDTO.getIdResidencia())
                    .orElseThrow(() -> new RuntimeException("Residencia no encontrada"));
            cobros.setResidencia(residencia);
        }

        // Setear fechas si aún no vienen desde el frontend
        if (cobros.getFechaCreacion() == null) {
            cobros.setFechaCreacion(new Date());
        }

        // Estado inicial del cobro
        if (cobros.getEstado() == null) {
            cobros.setEstado(0L); // 0 = pendiente
        }

        // Guardar
        Cobros cobroGuardado = cobrosRepository.save(cobros);

        // Retornar como DTO
        return cobrosMapper.toDTO(cobroGuardado);
    }

    // services/servicesImplementations/CobrosServiceImpl.java
    @Override
    public List<CobrosDTO> listarCobrosPendientesPorResidencia(Long idResidencia) {
        List<Cobros> pendientes = cobrosRepository.findByResidenciaIdResidenciaAndEstado(idResidencia, 0L);
        return pendientes.stream().map(cobrosMapper::toDTO).toList();
    }

    @Override
    @Transactional
    public void ejecutarCobrosServicio() {
        entityManager.createNativeQuery("CALL mi_casita_segura.generar_cobros_servicio()").executeUpdate();
    }

}