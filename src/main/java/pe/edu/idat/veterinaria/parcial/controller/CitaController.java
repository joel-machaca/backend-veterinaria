package pe.edu.idat.veterinaria.parcial.controller;

import org.springframework.web.bind.annotation.*;
import pe.edu.idat.veterinaria.parcial.Dto.*;
import pe.edu.idat.veterinaria.parcial.entity.Cita;
import pe.edu.idat.veterinaria.parcial.services.CitaService;

import java.util.List;


@CrossOrigin("*")
@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;
    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }


// ============aqui creamos solo la cita y returna la Cita=============
    @PostMapping
    public Cita crearCita(@RequestBody CitaDto dto) {
        return citaService.crearCita(dto);
    }

    // ============aqui actualizamos los datos todos sin excepcion (no recomendado)=============
    @PutMapping("/{id}")
    public Cita actualizarCita(@PathVariable Integer id, @RequestBody CitaDto dto) {
        return citaService.actualizarCita(id, dto);
    }

    // ============actualizar el estado de la cita=============
    @PutMapping("/estado")
    public Cita actualizarEstado(@RequestBody CitaEstadoUpdateDto dto) {
        return citaService.actualizarEstado(dto);
    }
    // ============actualizar el campo de diagnostico=============
    @PutMapping("/diagnostico")
    public Cita actualizarDiagnostico(@RequestBody CitaDiagnosticoUpdateDto dto) {
        return citaService.actualizarDiagnostico(dto);
    }


    // ============listar todas las citas dependiendo del estado=============
    @GetMapping
    public List<Cita> listarCitas(@RequestParam(required = false) String[] estado) {
        if (estado == null) estado = new String[] {};
        return citaService.listarCitasPorEstado(estado);
    }


    // ============listar todas las citas dependiendo del estado pero por perfil/dueño=============
    @GetMapping("/dueno/{duenoId}")
    public List<Cita> listarCitasPorDueno(@PathVariable Integer duenoId,
                                          @RequestParam(required = false) String[] estado) {
        if (estado == null) estado = new String[] {};
        return citaService.listarCitasPorDuenoYEstado(duenoId, estado);
    }


    // ============detalle de cita=============
    @GetMapping("/{id}")
    public CitaResponseDto detalleCita(@PathVariable Integer id) {
        return citaService.obtenerDetalle(id);
    }

    // ============lista de detales de lista=============
    @GetMapping("/resumen")
    public List<CitaResumenDto> listarCitasResumen() {
        return citaService.listarCitasResumen();
    }

    // ============lista de detales por dueno=============
    @GetMapping("/dueno/{duenoId}/resumen")
    public List<CitaResumenDto> listarCitasResumenPorDueno(
            @PathVariable Integer duenoId,
            @RequestParam(required = false) String[] estado) {
        return citaService.listarCitasResumenPorDueno(duenoId, estado);
    }


    // ✅ Endpoint: listar todas las citas de una mascota
    @GetMapping("/mascota/{mascotaId}/resumen")
    public List<CitaResumenDto> listarCitasPorMascota(@PathVariable Integer mascotaId) {
        return citaService.listarCitasPorMascota(mascotaId);
    }

}
