package pe.edu.idat.veterinaria.parcial.services;
import org.springframework.stereotype.Service;
import pe.edu.idat.veterinaria.parcial.Dto.*;
import pe.edu.idat.veterinaria.parcial.entity.Cita;
import pe.edu.idat.veterinaria.parcial.entity.Mascota;
import pe.edu.idat.veterinaria.parcial.entity.Perfil;
import pe.edu.idat.veterinaria.parcial.repository.CitaRepository;
import pe.edu.idat.veterinaria.parcial.repository.MascotaRepository;
import pe.edu.idat.veterinaria.parcial.repository.PerfilRepository;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaService {
    private final CitaRepository citaRepository;
    private final MascotaRepository mascotaRepository;
    private final PerfilRepository perfilRepository;

    public CitaService(CitaRepository citaRepository, MascotaRepository mascotaRepository, PerfilRepository perfilRepository) {
        this.citaRepository = citaRepository;
        this.mascotaRepository = mascotaRepository;
        this.perfilRepository = perfilRepository;
    }

    //===============aca solo creamos la cita nada mas ===================================
    public Cita crearCita(CitaDto dto) {
        Cita cita = new Cita();

        // Buscar mascota y dueño por ID
        Mascota mascota = mascotaRepository.findById(dto.getMascotaId()).orElse(null);
        Perfil dueno = perfilRepository.findById(dto.getDuenoId()).orElse(null);

        cita.setMascota(mascota);
        cita.setDueno(dueno);
        cita.setServicio(dto.getServicio());
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setDetalle(dto.getDetalle());
        cita.setDiagnostico(dto.getDiagnostico());
        cita.setEstado(dto.getEstado());

        return citaRepository.save(cita);
    }



    //===============siver para modificar todos los campo o actualizar ===================================
    public Cita actualizarCita(Integer id, CitaDto dto) {
        // Buscar cita existente
        Cita cita = citaRepository.findById(id).orElse(null); // omitimos excepciones

        if (cita == null) return null; // en producción manejarías un error

        // Buscar mascota y dueño
        Mascota mascota = mascotaRepository.findById(dto.getMascotaId()).orElse(null);
        Perfil dueno = perfilRepository.findById(dto.getDuenoId()).orElse(null);

        // Actualizar campos
        cita.setMascota(mascota);
        cita.setDueno(dueno);
        cita.setServicio(dto.getServicio());
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setDetalle(dto.getDetalle());
        cita.setDiagnostico(dto.getDiagnostico());
        cita.setEstado(dto.getEstado());

        return citaRepository.save(cita);
    }


    // Modificar solo estado
    public Cita actualizarEstado(CitaEstadoUpdateDto dto) {
        Cita cita = citaRepository.findById(dto.getId()).orElse(null);
        if(cita == null) return null;
        cita.setEstado(dto.getEstado());
        return citaRepository.save(cita);
    }

    // Modificar solo diagnóstico
    public Cita actualizarDiagnostico(CitaDiagnosticoUpdateDto dto) {
        Cita cita = citaRepository.findById(dto.getId()).orElse(null);
        if(cita == null) return null;
        cita.setDiagnostico(dto.getDiagnostico());
        return citaRepository.save(cita);
    }

    // Listar todas las citas (admin o filtradas por estado)
    public List<Cita> listarCitasPorEstado(String[] estados) {
        List<Cita> citas = citaRepository.findAll();
        return citas.stream()
                .filter(c -> Arrays.asList(estados).contains(c.getEstado()))
                .collect(Collectors.toList());
    }

    // Listar citas por dueño y por estado (cliente o admin)
    public List<Cita> listarCitasPorDuenoYEstado(Integer duenoId, String[] estados) {
        List<Cita> citas = citaRepository.findAll();
        return citas.stream()
                .filter(c -> c.getDueno() != null && c.getDueno().getId().equals(duenoId))
                .filter(c -> Arrays.asList(estados).contains(c.getEstado()))
                .collect(Collectors.toList());
    }


    // Obtener detalle de una cita
    public CitaResponseDto obtenerDetalle(Integer id) {
        Cita cita = citaRepository.findById(id).orElse(null);
        if(cita == null) return null;
        CitaResponseDto dto = new CitaResponseDto();
        dto.setId(cita.getId());
        dto.setNombreMascota(cita.getMascota().getNombre());
        dto.setEspecieMascota(cita.getMascota().getEspecie());
        dto.setSexoMascota(cita.getMascota().getSexo());
        dto.setFechaNacimiento((cita.getMascota().getFechaNacimiento()).toString());
        dto.setNombreDueno(cita.getDueno().getNombre());
        dto.setApellidoDueno(cita.getDueno().getApellido());
        dto.setEmailDueno(cita.getDueno().getEmail());
        dto.setTelefonoDueno(cita.getDueno().getTelefono());
        dto.setServicio(cita.getServicio());
        dto.setFecha(cita.getFecha());
        dto.setHora(cita.getHora());
        dto.setDetalle(cita.getDetalle());
        dto.setDiagnostico(cita.getDiagnostico());
        dto.setEstado(cita.getEstado());
        return dto;
    }


    public List<CitaResumenDto> listarCitasResumen() {
        return citaRepository.findAll()
                .stream()
                .map(c -> {
                    CitaResumenDto dto = new CitaResumenDto();
                    dto.setId(c.getId());
                    dto.setFecha(c.getFecha());
                    dto.setHora(c.getHora());
                    dto.setEstado(c.getEstado());
                    dto.setServicio(c.getServicio());
                    dto.setNombreMascota(c.getMascota().getNombre());
                    dto.setNombreDueno(c.getDueno().getNombre());
                    return dto;
                }).collect(Collectors.toList());
    }

    public List<CitaResumenDto> listarCitasResumenPorDueno(Integer duenoId, String[] estados) {
        List<Cita> citas = citaRepository.findAll();

        return citas.stream()
                .filter(c -> c.getDueno() != null && c.getDueno().getId().equals(duenoId))
                .filter(c -> estados == null || estados.length == 0 || Arrays.asList(estados).contains(c.getEstado()))
                .map(c -> {
                    CitaResumenDto dto = new CitaResumenDto();
                    dto.setId(c.getId());
                    dto.setFecha(c.getFecha());
                    dto.setHora(c.getHora());
                    dto.setEstado(c.getEstado());
                    dto.setServicio(c.getServicio());
                    dto.setNombreMascota(c.getMascota().getNombre());
                    dto.setNombreDueno(c.getDueno().getNombre());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public List<CitaResumenDto> listarCitasPorMascota(Integer mascotaId) {
        return citaRepository.listarCitasPorMascota(mascotaId);
    }
}
