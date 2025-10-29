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
@Table(name = "moras", schema = "mi_casita_segura")
public class Moras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_mora", nullable = false)
    private Long idMora;
    private Float montoMora;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long idUsuarioCreo;
    private Long idUsuarioModifico;

    @ManyToOne
    @JoinColumn(name = "id_cobro", referencedColumnName = "id_cobro")
    @JsonManagedReference
    //@EqualsAndHashCode.Exclude
    private Cobros cobros;

}
