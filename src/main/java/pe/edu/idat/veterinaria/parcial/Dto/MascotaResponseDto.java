package pe.edu.idat.veterinaria.parcial.Dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MascotaResponseDto {
    private Integer id;
    private String nombre;
    private String especie;
    private String sexo;
    private String fechaNacimiento;

    private PerfilResponseDto dueno;
}