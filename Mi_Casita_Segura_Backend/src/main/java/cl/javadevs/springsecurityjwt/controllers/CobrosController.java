package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.CobrosDTO;
import cl.javadevs.springsecurityjwt.services.CobrosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cobros/")
@RequiredArgsConstructor
public class CobrosController {

    private final CobrosService cobrosService;

    @PostMapping("crear")
    public ResponseEntity<CobrosDTO> crearCobro(@RequestBody CobrosDTO cobrosDTO) {
        CobrosDTO creado = cobrosService.crearCobro(cobrosDTO);
        return ResponseEntity.ok(creado);
    }

    // controllers/CobrosController.java
    @GetMapping("pendientes/residencia/{idResidencia}")
    public ResponseEntity<List<CobrosDTO>> obtenerCobrosPendientes(@PathVariable Long idResidencia) {
        List<CobrosDTO> pendientes = cobrosService.listarCobrosPendientesPorResidencia(idResidencia);
        return ResponseEntity.ok(pendientes);
    }
    @PostMapping("generar")
    public ResponseEntity<String> generarCobros() {
        cobrosService.ejecutarCobrosServicio();
        return ResponseEntity.ok("Cobros generados correctamente.");
    }

}
