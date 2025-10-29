package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ReservacionDTO {
    private Long idTipoReservacion;
    private Long idUsuario;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivoReservacion;
    private Long idReservacion;
    private Long estado;
}

