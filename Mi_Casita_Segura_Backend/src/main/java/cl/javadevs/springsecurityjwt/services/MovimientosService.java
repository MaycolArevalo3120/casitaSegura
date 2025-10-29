package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.dtos.ResumenDiarioDTO;
import cl.javadevs.springsecurityjwt.dtos.ResumenMovimientosDTO;

import java.time.LocalDate;
import java.util.List;

public interface MovimientosService {
    public void saveMovimiento(QrDTO qrDTO, Long tipoMovimiento, Long idModoAcceso);
    List<ResumenMovimientosDTO> obtenerMovimientosPorFecha(LocalDate fecha);
    List<ResumenDiarioDTO> obtenerResumenIngresosEgresos(LocalDate fechaInicio, LocalDate fechaFin);


}
