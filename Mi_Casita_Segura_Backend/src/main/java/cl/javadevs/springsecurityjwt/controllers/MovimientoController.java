package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.ResumenDiarioDTO;
import cl.javadevs.springsecurityjwt.dtos.ResumenMovimientosDTO;
import cl.javadevs.springsecurityjwt.services.MovimientosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos/")
public class MovimientoController {

    private final MovimientosService movimientosService;

    public MovimientoController(MovimientosService movimientosService) {
        this.movimientosService = movimientosService;
    }

    @GetMapping("resumen/{fecha}")
    public ResponseEntity<List<ResumenMovimientosDTO>> resumenPorFecha(@PathVariable String fecha) {
        LocalDate localDate = LocalDate.parse(fecha);
        return ResponseEntity.ok(movimientosService.obtenerMovimientosPorFecha(localDate));
    }
    @GetMapping("/resumen/ingresos-egresos")
    public ResponseEntity<List<ResumenDiarioDTO>> ingresosEgresosPorRango(
            @RequestParam String inicio,
            @RequestParam String fin
    ) {
        LocalDate fechaInicio = LocalDate.parse(inicio);
        LocalDate fechaFin = LocalDate.parse(fin);
        return ResponseEntity.ok(movimientosService.obtenerResumenIngresosEgresos(fechaInicio, fechaFin));
    }



}
