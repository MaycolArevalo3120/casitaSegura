package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.constants.CustomResponse;
import cl.javadevs.springsecurityjwt.dtos.AreasComunesDTO;
import cl.javadevs.springsecurityjwt.dtos.ReservacionDTO;
import cl.javadevs.springsecurityjwt.models.Reservacion;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.repositories.ReservacionRepository;
import cl.javadevs.springsecurityjwt.services.ReservacionServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@RestController
@RequestMapping("/api/reservaciones/")
public class ReservacionController {

    @Autowired
    private ReservacionServices reservacionService;

    @Autowired
    private ReservacionRepository reservacionRepository;


    @PostMapping("crear")
    public ResponseEntity<String> crearReservacion(@RequestBody ReservacionDTO reservacion) {
        try{
            reservacionService.crearReservacion(reservacion);
            return ResponseEntity.ok(CustomResponse.CR207.getMensaje());
        }catch (Exception e){
            return ResponseEntity.badRequest().body(CustomResponse.CR208.getMensaje() + " " + CustomResponse.CR208.getCodigo());
        }
    }

    @GetMapping("listar")
    public ResponseEntity<List<ReservacionDTO>> listarReservaciones() {
        return ResponseEntity.ok(reservacionService.obtenerReservaciones());
    }
    @PutMapping("actualizar")
    public ResponseEntity<ReservacionDTO> actualizarCatalogo(
            @RequestBody ReservacionDTO dto) {

        ReservacionDTO actualizado = reservacionService.updateReservacion(dto);
        return ResponseEntity.ok(actualizado);
    }
    @GetMapping("areasDisponibles")
    public ResponseEntity<List<AreasComunesDTO>> getAreaComunDisponible() {
        List<AreasComunesDTO> areas = reservacionService.obtenerAreasComunes();

        if (areas.isEmpty()) {
            return ResponseEntity.noContent().build(); // HTTP 204
        }

        return ResponseEntity.ok(areas);
    }


}