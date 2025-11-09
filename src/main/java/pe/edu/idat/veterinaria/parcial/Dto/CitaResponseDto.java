package pe.edu.idat.veterinaria.parcial.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CitaResponseDto {
    private Integer id;
    private String nombreMascota;
    private String especieMascota;
    private String sexoMascota;
    private String fechaNacimiento;
    private String nombreDueno;
    private String apellidoDueno;
    private String emailDueno;
    private String telefonoDueno;
    private String servicio;
    private String fecha;
    private String hora;
    private String detalle;
    private String diagnostico;
    private String estado;
}

