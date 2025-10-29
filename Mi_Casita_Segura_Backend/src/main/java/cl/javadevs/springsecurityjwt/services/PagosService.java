package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.dtos.PagoMultipleRequestDTO;
import cl.javadevs.springsecurityjwt.dtos.PagosDTO;
import cl.javadevs.springsecurityjwt.models.Pagos;

public interface PagosService {
    public Pagos crearPagos(PagosDTO pagosDTO);

    void pagarCobrosIndividualmente(PagoMultipleRequestDTO requestDTO);
}
