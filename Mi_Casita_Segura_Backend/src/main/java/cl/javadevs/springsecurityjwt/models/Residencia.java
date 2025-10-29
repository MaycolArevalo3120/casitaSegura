package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
@Entity
@Table(name = "residencias")
public class Residencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_residencia")
    private Long idResidencia;
    private String numeroCasa;
    private String lote;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Long estado;


    @OneToMany(mappedBy = "residencia", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Cobros> cobros;
}

