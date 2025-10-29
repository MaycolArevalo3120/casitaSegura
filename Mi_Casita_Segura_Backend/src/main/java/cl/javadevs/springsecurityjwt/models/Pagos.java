package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "pagos", schema = "mi_casita_segura")
public class Pagos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_pago", nullable = false)
    private Long idPago;
    private Date fechaPago;
    private Float totalPago;
    private Long idMetodoPago;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;

    @OneToMany(mappedBy = "pagos", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<PagosDetalle> pagosDetalles;


    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Usuarios usuario;

}
