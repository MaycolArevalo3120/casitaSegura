package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.dtos.SoportesDTO;
import cl.javadevs.springsecurityjwt.services.SoportesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/soportes/")
@RequiredArgsConstructor
public class SoportesController {

    private final SoportesService soportesService;

    @PostMapping("crear")
    public void crearSoporte(@RequestBody SoportesDTO dto) {
        soportesService.crearSoporte(dto);
    }

    @GetMapping("listar")
    public ResponseEntity<List<SoportesDTO>> listar() {
        return ResponseEntity.ok(soportesService.listarSoportes());
    }

    @PutMapping("actualizar")
    public ResponseEntity<SoportesDTO> actualizarSoporte(@RequestBody SoportesDTO dto) {
        SoportesDTO actualizado = soportesService.updateSoporte(dto);
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping("pendientes")
    public List<SoportesDTO> listarPendientes() {
        return soportesService.listarPorEstado(0L); // ejemplo: estado 0 = pendiente
    }

    @GetMapping("atendidos")
    public List<SoportesDTO> listarAtendidos() {
        return soportesService.listarPorEstado(1L); // ejemplo: estado 1 = atendido
    }
    @GetMapping("listar/{idUsuario}")
    public ResponseEntity<List<SoportesDTO>> listarPorUsuario(@PathVariable Long idUsuario, @RequestParam String rol) {
        List<SoportesDTO> soportes;
        if ("SOPORTE".equalsIgnoreCase(rol)) {
            soportes = soportesService.listarTodos(); // ve todos los soportes
        } else {
            soportes = soportesService.listarPorUsuario(idUsuario);
        }
        return ResponseEntity.ok(soportes);
    }


}
