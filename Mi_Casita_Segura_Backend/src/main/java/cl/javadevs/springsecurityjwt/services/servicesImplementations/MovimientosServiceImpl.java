package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.dtos.QrDTO;
import cl.javadevs.springsecurityjwt.dtos.ResumenDiarioDTO;
import cl.javadevs.springsecurityjwt.dtos.ResumenMovimientosDTO;
import cl.javadevs.springsecurityjwt.models.MovimientosResidenciale;
import cl.javadevs.springsecurityjwt.repositories.MovimientosRepository;
import cl.javadevs.springsecurityjwt.services.MovimientosService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

@Service
@RequiredArgsConstructor
public class MovimientosServiceImpl implements MovimientosService {

    private final MovimientosRepository movimientosRepository;
    @Override
    public void saveMovimiento(QrDTO qrDTO, Long tipoMovimiento, Long idModoAcceso) {

        // Obtener la zona horaria de Guatemala
        TimeZone zonaGuatemala = TimeZone.getTimeZone("America/Guatemala");

        // Crear un calendario con esa zona horaria
        Calendar calendario = Calendar.getInstance(zonaGuatemala);

        // Formatear la salida
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss z");
        sdf.setTimeZone(zonaGuatemala);

        MovimientosResidenciale movimientosDTO = getMovimientosResidenciale(qrDTO, sdf.format(calendario.getTime()),tipoMovimiento,idModoAcceso);
        movimientosRepository.save(movimientosDTO);
    }

    private static MovimientosResidenciale getMovimientosResidenciale(QrDTO qrDTO, String horaActual, Long tipoMovimiento, Long idModoAcceso) {
        MovimientosResidenciale movimientosDTO = new MovimientosResidenciale();
        movimientosDTO.setFechaMovimiento(horaActual);
        movimientosDTO.setIdQr(qrDTO.getIdQr());
        movimientosDTO.setTipoMovimiento(tipoMovimiento); // Assuming 1 is the type for QR creation
        movimientosDTO.setIdModoAcceso(idModoAcceso);
        movimientosDTO.setIdUsuarioCreo(qrDTO.getIdUsuario());
        movimientosDTO.setIdUsuarioModifico(qrDTO.getIdUsuario()); // Assuming the user who created is also the one modifying
        return movimientosDTO;
    }
    @Override
    public List<ResumenMovimientosDTO> obtenerMovimientosPorFecha(LocalDate fecha) {
        String fechaStr = fecha.toString(); // Formato yyyy-MM-dd

        List<MovimientosResidenciale> movimientos = movimientosRepository
                .findAll()
                .stream()
                .filter(m -> m.getFechaMovimiento().startsWith(fechaStr))
                .toList();

        int ingresos = (int) movimientos.stream().filter(m -> m.getTipoMovimiento() == 1).count();
        int egresos = (int) movimientos.stream().filter(m -> m.getTipoMovimiento() == 2).count();

        ResumenMovimientosDTO resumen = new ResumenMovimientosDTO();
        resumen.setFecha(fechaStr);
        resumen.setIngresos(ingresos);
        resumen.setEgresos(egresos);

        return List.of(resumen);
    }
    @Override
    public List<ResumenDiarioDTO> obtenerResumenIngresosEgresos(LocalDate fechaInicio, LocalDate fechaFin) {
        List<ResumenDiarioDTO> resumenes = new ArrayList<>();

        while (!fechaInicio.isAfter(fechaFin)) {
            String fechaStr = fechaInicio.toString();

            List<MovimientosResidenciale> movimientos = movimientosRepository
                    .findAll()
                    .stream()
                    .filter(m -> m.getFechaMovimiento().startsWith(fechaStr))
                    .toList();

            int ingresos = (int) movimientos.stream().filter(m -> m.getTipoMovimiento() == 13).count();
            int egresos = (int) movimientos.stream().filter(m -> m.getTipoMovimiento() == 14).count();

            resumenes.add(new ResumenDiarioDTO(fechaStr, ingresos, egresos));
            fechaInicio = fechaInicio.plusDays(1);
        }

        return resumenes;
    }

}
