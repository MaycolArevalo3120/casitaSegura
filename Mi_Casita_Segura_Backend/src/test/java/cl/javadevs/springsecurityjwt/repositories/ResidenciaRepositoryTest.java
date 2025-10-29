// src/test/java/cl/javadevs/springsecurityjwt/repositories/ResidenciaRepositoryTest.java
package cl.javadevs.springsecurityjwt.repositories;

import cl.javadevs.springsecurityjwt.dtos.ResidenciasDTO;
import cl.javadevs.springsecurityjwt.mappers.residencias.ResidenciaMapper;
import cl.javadevs.springsecurityjwt.models.Residencia;
import cl.javadevs.springsecurityjwt.services.servicesImplementations.ResidenciaServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.any;
import static org.mockito.Mockito.*;


class ResidenciaRepositoryTest {
    private final ResidenciaRepository residenciaRepository = mock(ResidenciaRepository.class);

    @Test
    void testFindByEstado() {
        Residencia residencia = new Residencia();
        residencia.setNumeroCasa("10B");
        residencia.setLote("Lote2");
        residencia.setEstado(1L);
        residenciaRepository.save(residencia);

        List<Residencia> result = residenciaRepository.findByEstado(1L);
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getNumeroCasa()).isEqualTo("10B");
    }


}