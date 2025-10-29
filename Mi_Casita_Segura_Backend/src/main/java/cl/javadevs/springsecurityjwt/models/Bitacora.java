package cl.javadevs.springsecurityjwt.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "bitacora")
public class Bitacora {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bitacora")
    private Long idBitacora;

    @Column(nullable = false)
    private String entidadAfectada;

    @Column(nullable = false)
    private String tipoOperacion;

    @Column(nullable = false)
    private Long idUsuario;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @OneToMany(mappedBy = "bitacora", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<BitacoraDetalle> bitacoraDetalles;
}
