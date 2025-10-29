package cl.javadevs.springsecurityjwt.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "catalogos")
public class Catalogos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_catalogo")
    private Long idCatalogo;

    @Column(nullable = false)
    private String descripcion;
    private boolean estado;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;

    /*@ManyToOne
    @JoinColumn(name = "id_catalogo_detalle", referencedColumnName = "id_catalogo_detalle")
    private CatalogosDetalle catalogosDetalle;*/

    @OneToMany(mappedBy = "catalogos", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private Set<CatalogosDetalle> catalogosDetalles;

}
