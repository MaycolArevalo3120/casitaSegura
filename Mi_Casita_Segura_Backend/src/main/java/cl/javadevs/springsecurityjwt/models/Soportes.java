package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "soportes")
public class Soportes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_soporte")
    private Long idSoporte;

    private String asunto;
    private String descripcion;
    private Long estado;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private String fechaCreacion;
    private String fechaModificacion;
    private Long idUsuarioAsignado;

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    @JsonIgnore
    private Usuarios usuario;
}

