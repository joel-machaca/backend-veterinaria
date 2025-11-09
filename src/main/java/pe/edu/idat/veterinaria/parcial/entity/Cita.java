package pe.edu.idat.veterinaria.parcial.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@Table(name = "citas")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "mascota_id", nullable = false)
    private Mascota mascota;

    @ManyToOne
    @JoinColumn(name = "dueno_id", nullable = false)
    private Perfil dueno;

    private String servicio;
    private String sexo;
    private String fecha;
    private String hora;
    private String detalle;
    private String diagnostico;

    @Column(nullable = false)
    private String estado = "pendiente";

    @Column(name = "creado_en")
    private LocalDateTime creadoEn = LocalDateTime.now();

}