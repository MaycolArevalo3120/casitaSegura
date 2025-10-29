package cl.javadevs.springsecurityjwt.controllers;


import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.services.ResidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/residencia/")
public class ResidenciaController {

    private final ResidenciaService residenciaService;

    @Autowired
    public ResidenciaController(ResidenciaService residenciaService) {
        this.residenciaService = residenciaService;
    }

    @GetMapping(value = "listar", headers = "Accept=application/json")
    public List<Residencia> listar() {
        return residenciaService.findAll();
    }

    @PutMapping(value = "actualizar", headers = "Accept=application/json")
    public ResponseEntity<ResidenciasDTO> editar(@RequestBody ResidenciasDTO residenciaDto) {
        ResidenciasDTO residenciaActualizada = residenciaService.update(residenciaDto);
        return ResponseEntity.ok(residenciaActualizada);
    }

}
