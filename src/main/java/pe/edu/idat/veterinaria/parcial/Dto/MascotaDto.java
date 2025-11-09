package pe.edu.idat.veterinaria.parcial.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MascotaDto {
    private Integer duenoId;
    private String nombre;
    private String especie;
    private String sexo; // "Macho" o "Hembra"
    private String fechaNacimiento; // "yyyy-MM-dd"
}