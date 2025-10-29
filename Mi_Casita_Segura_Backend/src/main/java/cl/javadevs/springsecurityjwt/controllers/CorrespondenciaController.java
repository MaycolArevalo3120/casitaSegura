package cl.javadevs.springsecurityjwt.controllers;


import cl.javadevs.springsecurityjwt.dtos.CorrespondenciaDTO;
import cl.javadevs.springsecurityjwt.services.CorrespondenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/correspondencia/")
@RequiredArgsConstructor
public class CorrespondenciaController {
        private final CorrespondenciaService correspondenciaService;

        @PostMapping("/registrar")
        public ResponseEntity<String> registrarCorrespondencia(@RequestBody CorrespondenciaDTO dto){
                correspondenciaService.registrarCorrespondencia(dto);
                return ResponseEntity.ok("Se ha registrado la correspondencia correctamente.");
        }

        @PostMapping("/confirmarRecepcion/{id}")
        public ResponseEntity<String> confirmarrecepcion(@PathVariable Long id){
                correspondenciaService.confirmarCorrespondencia(id);
                return ResponseEntity.ok("Se ha confirmado la recepcion de la correspondencia.");
        }
        @PostMapping("/marcarEstado/{id}")
        public ResponseEntity<String> marcarEstado(@PathVariable Long id){
                correspondenciaService.marcarEstado(id);
                return ResponseEntity.ok("El estado de la correspondencia ha sido modificado correctamente.");
        }

}
