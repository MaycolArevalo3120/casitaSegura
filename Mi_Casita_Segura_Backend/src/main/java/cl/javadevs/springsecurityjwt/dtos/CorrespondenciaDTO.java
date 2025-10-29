package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CorrespondenciaDTO {
    public Long getIdCorrespondencia;
    private String descripcion;

    private Long remitente;
    private Long idEmpleadoResibe;
    private LocalDate fechaRecepcion;
    private LocalDate fechaEntrega;
    private Long idResidente;
    private String estado;
    private Long idUsuario;
    private String modoEntrega;
}
