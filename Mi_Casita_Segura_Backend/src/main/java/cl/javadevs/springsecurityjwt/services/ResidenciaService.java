package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.models.Residencia;

import java.util.List;

public interface ResidenciaService {
    public List<Residencia> findAll();
    public ResidenciasDTO update(ResidenciasDTO dto);
}
