package cl.javadevs.springsecurityjwt.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "qr")
@ToString(exclude = "usuario")
public class QR {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_qr")
    private Long idQr;
    private String codigo_qr;
    private Date fechaGeneracion;
    private String estadoIntentos;
    private Long id_usuario_genero;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)  // El lado propietario
    @JsonIgnore
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")  // Clave foránea en la tabla QR
    private Usuarios usuario;

    /*@Override
    public String toString() {
        return "QR{idQr=" + idQr + ", qr='" + qr + "', fechaGeneracion=" + fechaGeneracion + "}";
    }*/

}
