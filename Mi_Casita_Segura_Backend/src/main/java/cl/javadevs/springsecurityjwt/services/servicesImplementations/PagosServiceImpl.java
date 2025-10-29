package cl.javadevs.springsecurityjwt.services.servicesImplementations;

import cl.javadevs.springsecurityjwt.dtos.PagoMultipleRequestDTO;
import cl.javadevs.springsecurityjwt.dtos.PagosDTO;
import cl.javadevs.springsecurityjwt.mappers.pagos.PagosMapper;
import cl.javadevs.springsecurityjwt.models.Cobros;
import cl.javadevs.springsecurityjwt.models.Pagos;
import cl.javadevs.springsecurityjwt.models.PagosDetalle;
import cl.javadevs.springsecurityjwt.models.Usuarios;
import cl.javadevs.springsecurityjwt.repositories.CobrosRepository;
import cl.javadevs.springsecurityjwt.repositories.IUsuariosRepository;
import cl.javadevs.springsecurityjwt.repositories.PagosDetalleRepository;
import cl.javadevs.springsecurityjwt.repositories.PagosRepository;
import cl.javadevs.springsecurityjwt.services.PagosService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagosServiceImpl implements PagosService {

    private final PagosMapper pagosMapper;
    private final IUsuariosRepository usuariosRepository;
    private final CobrosRepository cobrosRepository;
    private final PagosRepository pagosRepository;
    private final PagosDetalleRepository pagosDetalleRepository;

    @Override
    public Pagos crearPagos(PagosDTO pagosDTO) {
        Pagos pagos = pagosMapper.toEntity(pagosDTO);

        if (pagosDTO.getIdUsuario() != null) {
            Usuarios usuario = usuariosRepository.findById(pagosDTO.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            pagos.setUsuario(usuario);
        }

        return pagosRepository.save(pagos);
    }

    @Transactional
    @Override
    public void pagarCobrosIndividualmente(PagoMultipleRequestDTO requestDTO) {
        List<Cobros> cobrosList = cobrosRepository.findAllById(requestDTO.getIdsCobros());

        for (Cobros cobro : cobrosList) {
            // Crear el pago principal
            Pagos pago = new Pagos();
            pago.setFechaPago(new Date());
            pago.setTotalPago(cobro.getMontoCobro());
            pago.setIdMetodoPago(requestDTO.getIdMetodoPago());
            pago.setIdUsuarioCreo(requestDTO.getIdUsuario());
            pago.setFechaCreacion(new Date());

            // Relación con usuario
            if (requestDTO.getIdUsuario() != null) {
                Usuarios usuario = usuariosRepository.findById(requestDTO.getIdUsuario())
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
                pago.setUsuario(usuario);
            }

            pagosRepository.save(pago);

            // Detalle del pago
            PagosDetalle detalle = new PagosDetalle();
            detalle.setPagos(pago);
            detalle.setCobros(cobro);
            detalle.setMontoDepositado(cobro.getMontoCobro());
            detalle.setFechaCreacion(new Date());
            detalle.setIdUsuarioCreo(requestDTO.getIdUsuario());
            pagosDetalleRepository.save(detalle);

            // Actualizar estado del cobro
            cobro.setEstado(1L); // pagado
            cobro.setFechaModificacion(new Date());
            cobrosRepository.save(cobro);
        }
    }
}
