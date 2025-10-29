// src/test/java/cl/javadevs/springsecurityjwt/mappers/residencias/ResidenciaMapperTest.java
package cl.javadevs.springsecurityjwt.mapper.residencias;

import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.mappers.residencias.ResidenciaMapper;
import cl.javadevs.springsecurityjwt.models.Residencia;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;

class ResidenciaMapperTest {

    private final ResidenciaMapper mapper = Mappers.getMapper(ResidenciaMapper.class);

    @Test
    void testToEntity() {
        ResidenciasDTO dto = new ResidenciasDTO(1L, "12A", "Lote1", new Date(), new Date(), 2L, 3L, 24L);
        Residencia entity = mapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getIdResidencia()).isEqualTo(1L);
        assertThat(entity.getNumeroCasa()).isEqualTo("12A");
        assertThat(entity.getLote()).isEqualTo("Lote1");
        assertThat(entity.getEstado()).isEqualTo(24L);
    }

    @Test
    void testToDTO() {
        Residencia entity = new Residencia();
        entity.setIdResidencia(1L);
        entity.setNumeroCasa("12A");
        entity.setLote("Lote1");
        entity.setEstado(24L);

        ResidenciasDTO dto = mapper.toDTO(entity);

        assertThat(dto).isNotNull();
        assertThat(dto.getIdResidencia()).isEqualTo(1L);
        assertThat(dto.getNumeroCasa()).isEqualTo("12A");
        assertThat(dto.getLote()).isEqualTo("Lote1");
        assertThat(dto.getEstado()).isEqualTo(24L);
    }
}
