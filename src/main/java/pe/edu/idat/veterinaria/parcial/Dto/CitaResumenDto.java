package pe.edu.idat.veterinaria.parcial.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaResumenDto {
    private Integer id;
    private String fecha;
    private String hora;
    private String estado;
    private String servicio;
    private String nombreMascota;
    private String nombreDueno;
}
