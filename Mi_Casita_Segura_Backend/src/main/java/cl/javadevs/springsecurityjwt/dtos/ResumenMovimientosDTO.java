package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

@Data
public class ResumenMovimientosDTO {
    private String fecha;
    private int ingresos;
    private int egresos;
}
