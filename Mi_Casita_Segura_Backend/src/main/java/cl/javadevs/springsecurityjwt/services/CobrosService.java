package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.CobrosDTO;
import cl.javadevs.springsecurityjwt.models.Cobros;

import java.util.List;

public interface CobrosService {
    CobrosDTO crearCobro(CobrosDTO cobrosDTO);
    // services/CobrosService.java
    List<CobrosDTO> listarCobrosPendientesPorResidencia(Long idResidencia);
    public void ejecutarCobrosServicio();

}
