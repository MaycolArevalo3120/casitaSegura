package cl.javadevs.springsecurityjwt.constants;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum CustomResponse implements CodigoConsulta{

        CR203((short) 203, "El usuario ya tiene cuenta con ese correo."),
        CR204((short) 204, "Contraseña o correo no valida."),
        CR205((short) 205, "Error no conocido, favor comunicarse con soporte tecnico."),
        CR206((short) 206, "Usuario creado con éxito"),
        CR207((short) 207, "Reservación creada con éxito"),
        CR208((short) 208, "Error al registrar la reservación"),
        CR209((short) 209, "No se encontró ningún área común disponible"),
        CR210((short) 210, "Se guardó el pago con éxito"),;

        @Getter
        private final Short codigo;

        @Getter
        private final String mensaje;

    }
