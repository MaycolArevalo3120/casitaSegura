package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "bitacora_detalle")
public class BitacoraDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bitacora_detalle")
    private Long idBitacoraDetalle;

    @Column(nullable = false)
    private String campoAfectado;

    @Column(nullable = false)
    private String valorAnterior;

    @Column(nullable = false)
    private String valorNuevo;

    @ManyToOne
    @JoinColumn(name = "id_bitacora", referencedColumnName = "id_bitacora")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Bitacora bitacora;
}
