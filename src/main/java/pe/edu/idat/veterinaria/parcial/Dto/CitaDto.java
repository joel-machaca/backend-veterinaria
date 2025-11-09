package pe.edu.idat.veterinaria.parcial.Dto;


import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
public class CitaDto {
//    private Integer id;
    private Integer mascotaId;
    private Integer duenoId;
    private String servicio;
    private String fecha; // "yyyy-MM-dd"
    private String hora;  // "HH:mm:ss"
    private String detalle;
    private String diagnostico;
    private String estado ;
}
