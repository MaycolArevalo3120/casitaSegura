package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.constants.CustomResponse;
import cl.javadevs.springsecurityjwt.dtos.PagoMultipleRequestDTO;
import cl.javadevs.springsecurityjwt.services.PagosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pagos/")
public class PagosController {
    @Autowired
    private PagosService pagosService;

    // Paga varios cobros, generando un Pago por cada uno
    @PostMapping("pagarPorCobro")
    public ResponseEntity<String> pagarCobrosPorServicio(@RequestBody PagoMultipleRequestDTO requestDTO) {
        pagosService.pagarCobrosIndividualmente(requestDTO);
        return ResponseEntity.status(CustomResponse.CR210.getCodigo()).body(CustomResponse.CR210.getMensaje());
        //return ResponseEntity.ok("Pagos generados correctamente para cada servicio.");
    }
}
