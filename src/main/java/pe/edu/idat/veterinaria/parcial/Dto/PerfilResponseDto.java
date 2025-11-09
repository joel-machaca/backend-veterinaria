package pe.edu.idat.veterinaria.parcial.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PerfilResponseDto {
    private Integer id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String rol;
}
