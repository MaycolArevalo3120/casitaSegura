package cl.javadevs.springsecurityjwt.aspect;

import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Bitacora;
import cl.javadevs.springsecurityjwt.models.BitacoraDetalle;
import cl.javadevs.springsecurityjwt.services.ServicioBitacora;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Aspect
@Component
@RequiredArgsConstructor
public class AspectoBitacora {

    private final ServicioBitacora servicioBitacora;
    private final List<BitacoraMapper<?, ?>> mappers;

    /**
     * Clona un objeto utilizando Jackson para serializar y deserializar.
     * Esto se implementó porque la serialización de objetos con referencias cíclicas
     * puede causar problemas, uno de ellos es la de sobreescritura de los objetos.
     *
     * @param object El objeto a clonar.
     * @param clazz  La clase del objeto a clonar.
     * @return El objeto clonado.
     */
    private Object deepClone(Object object, Class<?> clazz) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            // Agregar soporte para Java 8 date/time
            mapper.registerModule(new JavaTimeModule());
            String json = mapper.writeValueAsString(object);
            return mapper.readValue(json, mapper.constructType(clazz));
        } catch (Exception e) {
            throw new RuntimeException("Error clonando entidad para auditoría", e);
        }
    }


    @Around("@annotation(cl.javadevs.springsecurityjwt.annotations.BitacoraOperacion)")
    public Object interceptarYRegistrar(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        Object dto = args[0];

        BitacoraMapper<Object, Object> mapper = obtenerMapper(dto.getClass());
        Long id = mapper.getId(dto);

        // 1. Antes de actualizar
        Object original = mapper.getRepository().findById(id)
                .map(entidad -> deepClone(entidad, entidad.getClass()))
                .orElse(null);

        // 2. Actualizar
        Object resultado = joinPoint.proceed();

        // 3. Después de actualizar
        Object actualizado = mapper.getRepository().findById(id).orElse(null);

        // 4. Comparar y registrar diferencias reales
        Bitacora bitacora = new Bitacora();
        bitacora.setEntidadAfectada(mapper.getNombreEntidad());
        bitacora.setFechaHora(LocalDateTime.now());
        bitacora.setIdUsuario(mapper.getIdUsuario(dto));
        bitacora.setTipoOperacion("UPDATE");

        compararYRegistrarCambios(original, actualizado, bitacora);
        System.out.println("Detalles de bitácora: " + bitacora.getBitacoraDetalles().size());
        servicioBitacora.guardar(bitacora);



        return resultado;
    }

    /**
     * Obtiene el mapper correspondiente al DTO.
     *
     * @param dtoClass La clase del DTO.
     * @return El mapper correspondiente.
     */
    private BitacoraMapper<Object, Object> obtenerMapper(Class<?> dtoClass) {
        for (BitacoraMapper<?, ?> mapper : mappers) {
            if (mapper.getClass().getSimpleName().toLowerCase().contains(dtoClass.getSimpleName().toLowerCase().replace("dto", ""))) {
                return (BitacoraMapper<Object, Object>) mapper;
            }
        }
        throw new RuntimeException("No se encontró mapper para: " + dtoClass.getSimpleName());
    }

    /**
     * Compara los valores de dos objetos y registra los cambios en la bitácora.
     *
     * @param anterior El objeto original.
     * @param nuevo    El objeto actualizado.
     * @param bitacora La bitácora donde se registrarán los cambios.
     */
    private void compararYRegistrarCambios(Object anterior, Object nuevo, Bitacora bitacora) {
        Set<BitacoraDetalle> detalles = new HashSet<>();

        for (Field campo : anterior.getClass().getDeclaredFields()) {
            campo.setAccessible(true);
            try {
                Object oldValue = campo.get(anterior);
                Object newValue = campo.get(nuevo);

                if (!Objects.equals(oldValue, newValue) && !campo.getName().equals("usuario")) {
                    BitacoraDetalle detalle = new BitacoraDetalle();
                    detalle.setCampoAfectado(campo.getName());
                    detalle.setValorAnterior(Objects.toString(oldValue, "null"));
                    detalle.setValorNuevo(Objects.toString(newValue, "null"));
                    detalle.setBitacora(bitacora); // 🔴 ¡IMPORTANTE!

                    detalles.add(detalle);
                }

            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        // 🔴 Asegura agregar los detalles a la bitácora
        if (!detalles.isEmpty()) {
            bitacora.setBitacoraDetalles(detalles);
        }
    }
}