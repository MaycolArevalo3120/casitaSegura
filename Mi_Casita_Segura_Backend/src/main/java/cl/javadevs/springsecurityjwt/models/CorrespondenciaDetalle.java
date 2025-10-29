package cl.javadevs.springsecurityjwt.models;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Id;


import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "correspondencia_detalle")
public class CorrespondenciaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_correspondencia_detalle")
    private Long idCorrespondenciaDetalle;
    private LocalDateTime fechaEntrea;
    private Long usuarioEntrega;
    private Long usuarioResibio;
    private String observaciones;

    @ManyToOne
    @JoinColumn(name = "id_correspondencia", referencedColumnName = "id_correspondencia")
    @JsonManagedReference
    private Correspondencia correspondencia;


}
