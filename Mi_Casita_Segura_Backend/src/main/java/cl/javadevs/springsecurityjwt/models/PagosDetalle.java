package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pagos_detalle", schema = "mi_casita_segura")
public class PagosDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago_detalle", nullable = false)
    private Long idPagoDetalle;
    private Float montoDepositado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;

    @ManyToOne
    @JoinColumn(name = "id_pago", referencedColumnName = "id_pago")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Pagos pagos;

    @ManyToOne
    @JoinColumn(name = "id_cobro", referencedColumnName = "id_cobro")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Cobros cobros;
}
