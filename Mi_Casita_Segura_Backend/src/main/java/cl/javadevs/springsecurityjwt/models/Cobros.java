package cl.javadevs.springsecurityjwt.models;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cobros", schema = "mi_casita_segura")
public class Cobros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cobro", nullable = false)
    private Long idCobro;
    private Long IdServicio;
    private Float montoCobro;
    private Date fechaLimitePago;
    private Long estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;

    @OneToMany(mappedBy = "cobros", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<PagosDetalle> pagosDetalles;

    @OneToMany(mappedBy = "cobros", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Moras> moras;

    @ManyToOne
    @JoinColumn(name = "id_residencia", referencedColumnName = "id_residencia")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Residencia residencia;


}
