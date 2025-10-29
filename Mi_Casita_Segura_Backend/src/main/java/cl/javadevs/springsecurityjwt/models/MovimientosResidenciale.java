package cl.javadevs.springsecurityjwt.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "movimientos_residenciales", schema = "mi_casita_segura")
public class MovimientosResidenciale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento_residencial", nullable = false)
    private Long id;

    @Column(name = "fecha_movimiento")
    private String fechaMovimiento;

    @Column(name = "id_qr")
    private Long idQr;

    @Column(name = "tipo_movimiento")
    private Long tipoMovimiento;

    @Column(name = "id_modo_acceso")
    private Long idModoAcceso;

    @Column(name = "id_usuario_creo")
    private Long idUsuarioCreo;

    @Column(name = "id_usuario_modifico")
    private Long idUsuarioModifico;

}