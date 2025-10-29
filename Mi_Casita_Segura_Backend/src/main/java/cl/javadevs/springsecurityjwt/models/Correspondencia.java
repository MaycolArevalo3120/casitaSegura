package cl.javadevs.springsecurityjwt.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "correspondencia")
public class Correspondencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_correspondencia")
    private Long idCorrespondencia;

    private String descripcion;
    private Long remitente;
    private Long idEmpleadoResibe;
    private LocalDate fechaRecepcion;
    private LocalDate fechaEntrega;
    private Long idResidente;
    private String estado;
    @Column(name = "modo_entrega")
    private Long modoEntrega; // Valores posibles: "Administración" o "Entrega directa"

   @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    private Usuarios usuario;
}
