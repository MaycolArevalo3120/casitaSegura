package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.CorrespondenciaDTO;

public interface CorrespondenciaService {
    void registrarCorrespondencia(CorrespondenciaDTO dto);
    void confirmarCorrespondencia(Long idCorrespondencia);
    void marcarEstado(Long idCorrespondencia);

}
