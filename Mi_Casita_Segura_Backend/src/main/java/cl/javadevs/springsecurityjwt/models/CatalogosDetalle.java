package cl.javadevs.springsecurityjwt.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "catalogos_detalle")
public class CatalogosDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_catalogo_detalle")
    private Long idCatalogoDetalle;

    @Column(nullable = false)
    private String descripcion;
    private boolean estado;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;


    /*@OneToMany(mappedBy = "catalogosDetalle", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Catalogos> catalogos;*/

    @ManyToOne
    @JoinColumn(name = "id_catalogo", referencedColumnName = "id_catalogo")
    private Catalogos catalogos;

}
