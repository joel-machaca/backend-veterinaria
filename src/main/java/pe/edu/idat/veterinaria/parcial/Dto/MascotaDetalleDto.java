package pe.edu.idat.veterinaria.parcial.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MascotaDetalleDto {
    private MascotaResponseDto mascota;
    private PerfilDto dueno;
    private List<CitaResponseDto> citas;
}