package cl.javadevs.springsecurityjwt.mappers.pagos;

import cl.javadevs.springsecurityjwt.dtos.PagosDTO;
import cl.javadevs.springsecurityjwt.mappers.BitacoraMapper;
import cl.javadevs.springsecurityjwt.models.Pagos;
import cl.javadevs.springsecurityjwt.repositories.PagosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PagosBitacoraMapper implements BitacoraMapper<PagosDTO, Pagos> {

    private final PagosRepository pagosRepository;

    @Override
    public Long getId(PagosDTO dto) {
        return dto.getIdPago();
    }

    @Override
    public Pagos toEntity(PagosDTO dto) {
        Pagos pagos = new Pagos();
        pagos.setIdPago(dto.getIdPago());
        pagos.setFechaPago(dto.getFechaPago());
        pagos.setTotalPago(dto.getTotalPago());
        pagos.setIdMetodoPago(dto.getIdMetodoPago());
        pagos.setFechaPago(dto.getFechaPago());
        pagos.setFechaModificacion(dto.getFechaModificacion());
        pagos.setIdUsuarioCreo(dto.getIdUsuarioCreo());
        pagos.setIdUsuarioModifico(dto.getIdUsuarioModifico());


        return pagos;
    }

    @Override
    public JpaRepository<Pagos, Long> getRepository() {
        return pagosRepository;
    }

    @Override
    public String getNombreEntidad() {
        return "Pagos";
    }

    @Override
    public Long getIdUsuario(PagosDTO dto) {
        return dto.getIdUsuarioModifico() != null ? dto.getIdUsuarioModifico() : 1L;
    }
}
