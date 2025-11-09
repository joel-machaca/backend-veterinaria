package pe.edu.idat.veterinaria.parcial.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.veterinaria.parcial.Dto.MascotaDetalleDto;
import pe.edu.idat.veterinaria.parcial.Dto.MascotaDto;
import pe.edu.idat.veterinaria.parcial.Dto.MascotaResponseDto;
import pe.edu.idat.veterinaria.parcial.entity.Mascota;
import pe.edu.idat.veterinaria.parcial.services.MascotaService;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {
    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @PostMapping
    public Mascota crearMascota(@RequestBody MascotaDto dto) {
        return mascotaService.crearMascota(dto);
    }

    // ✅ Actualizar mascota
    @PutMapping("/{id}")
    public Mascota actualizarMascota(@PathVariable Integer id, @RequestBody MascotaDto dto) {
        return mascotaService.actualizarMascota(id, dto);
    }

    // Listar todas las mascotas (admin)
    @GetMapping
    public List<MascotaResponseDto> listarMascotas() {
        return mascotaService.listarMascotas();
    }

    // Listar mascotas por dueño
    @GetMapping("/dueno/{duenoId}")
    public List<MascotaResponseDto> listarPorDueno(@PathVariable Integer duenoId) {
        return mascotaService.listarPorDueno(duenoId);
    }

    // Eliminar mascota
    @DeleteMapping("/{id}")
    public void eliminarMascota(@PathVariable Integer id) {
        mascotaService.eliminarMascota(id);
    }

    @GetMapping("/{id}/detalle")
    public ResponseEntity<MascotaDetalleDto> obtenerDetalleMascota(@PathVariable Integer id) {
        return ResponseEntity.ok(mascotaService.obtenerDetalleMascota(id));
    }

}
