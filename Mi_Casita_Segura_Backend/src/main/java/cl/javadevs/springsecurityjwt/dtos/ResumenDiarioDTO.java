package cl.javadevs.springsecurityjwt.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResumenDiarioDTO {
    private String fecha;
    private int ingresos;
    private int egresos;
}

