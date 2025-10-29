package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion;
import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.mappers.residencias.ResidenciaMapper;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.repositories.ResidenciaRepository;
import cl.javadevs.springsecurityjwt.services.ResidenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResidenciaServiceImpl implements ResidenciaService {

    private final ResidenciaRepository residenciaRepository;
    private final ResidenciaMapper residenciaMapper;

    //@Autowired
    /*public ResidenciaServiceImpl(ResidenciaRepository residenciaRepository, ResidenciaMapper residenciaMapper) {
        this.residenciaRepository = residenciaRepository;
        this.residenciaMapper = residenciaMapper;
    }*/

    @Override
    public List<Residencia> findAll() {
        System.out.println(residenciaRepository.findAll());
        return residenciaRepository.findByEstado(24L);
    }

    @Override
    @BitacoraOperacion
    public ResidenciasDTO update(ResidenciasDTO dto) {

        Residencia residencia = residenciaRepository.findById(dto.getIdResidencia())
                .orElseThrow(() -> new RuntimeException("Catálogo no encontrado"));

        if (dto.getEstado() != null) {
            residencia.setEstado(dto.getEstado());
        }

        Residencia residenciaUpdate = residenciaRepository.save(residencia);


        System.out.println("Residencia " + residenciaUpdate);

        return residenciaMapper.toDTO(residenciaUpdate);
    }
}
