package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.SoportesDTO;

import java.util.List;

public interface SoportesService {
    void crearSoporte(SoportesDTO dto);
    List<SoportesDTO> listarSoportes();
    SoportesDTO updateSoporte(SoportesDTO dto);
    List<SoportesDTO> listarTodos();
    List<SoportesDTO> listarPorUsuario(Long idUsuario);
    List<SoportesDTO> listarPorEstado(Long estado);

}
