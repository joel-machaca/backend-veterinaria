package pe.edu.idat.veterinaria.parcial.services;

import org.springframework.stereotype.Service;

import pe.edu.idat.veterinaria.parcial.Dto.*;
import pe.edu.idat.veterinaria.parcial.entity.Cita;
import pe.edu.idat.veterinaria.parcial.entity.Mascota;
import pe.edu.idat.veterinaria.parcial.entity.Perfil;
import pe.edu.idat.veterinaria.parcial.repository.CitaRepository;
import pe.edu.idat.veterinaria.parcial.repository.MascotaRepository;
import pe.edu.idat.veterinaria.parcial.repository.PerfilRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class MascotaService {
    private final MascotaRepository mascotaRepository;
    private final PerfilRepository perfilRepository;

    public MascotaService(MascotaRepository mascotaRepository, PerfilRepository perfilRepository, CitaRepository citaRepository) {
        this.mascotaRepository = mascotaRepository;
        this.perfilRepository = perfilRepository;
        this.citaRepository = citaRepository;
    }

    private final CitaRepository citaRepository;


    // ===============Crear mascota============================
    public Mascota crearMascota(MascotaDto dto) {
        Mascota mascota = new Mascota();
        mascota.setDuenoId(dto.getDuenoId());
        mascota.setNombre(dto.getNombre());
        mascota.setEspecie(dto.getEspecie());
        mascota.setSexo(dto.getSexo());
        mascota.setFechaNacimiento(LocalDate.parse(dto.getFechaNacimiento()));
        return mascotaRepository.save(mascota);
    }

    // ✅ Actualizar mascota
    public Mascota actualizarMascota(Integer id, MascotaDto dto) {
        Mascota mascota = mascotaRepository.findById(id).orElse(null);
        if (mascota == null) {
            return null; // puedes lanzar excepción si quieres
        }

        mascota.setNombre(dto.getNombre());
        mascota.setEspecie(dto.getEspecie());
        mascota.setSexo(dto.getSexo());
        if (dto.getFechaNacimiento() != null) {
            mascota.setFechaNacimiento(LocalDate.parse(dto.getFechaNacimiento()));
        }

        // Si se permite cambiar de dueño
        if (dto.getDuenoId() != null) {
            mascota.setDuenoId(dto.getDuenoId());
        }

        return mascotaRepository.save(mascota);
    }

    //=============== Listar todas las mascotas (admin)===============
    public List<MascotaResponseDto> listarMascotas() {
        return mascotaRepository.findAll().stream()
                .map(this::convertirAMascotaResponseDto)
                .collect(Collectors.toList());
    }

    // ===============Listar mascotas por dueño===============
    public List<MascotaResponseDto> listarPorDueno(Integer duenoId) {
        return mascotaRepository.findByDuenoId(duenoId).stream()
                .map(this::convertirAMascotaResponseDto)
                .collect(Collectors.toList());
    }

    // ===============Eliminar mascota===============
    public void eliminarMascota(Integer id) {
        mascotaRepository.deleteById(id);
    }

    // ===============Metodo privado para armar el DTO con datos del dueño===============
    private MascotaResponseDto convertirAMascotaResponseDto(Mascota mascota) {
        MascotaResponseDto dto = new MascotaResponseDto();
        dto.setId(mascota.getId());
        dto.setNombre(mascota.getNombre());
        dto.setEspecie(mascota.getEspecie());
        dto.setSexo(mascota.getSexo());
        dto.setFechaNacimiento(mascota.getFechaNacimiento() != null ? mascota.getFechaNacimiento().toString() : null);

        PerfilResponseDto duenoDto = new PerfilResponseDto();
        Perfil dueno = perfilRepository.findById(mascota.getDuenoId()).orElse(null);
        if (dueno != null) {
            duenoDto.setId(dueno.getId());
            duenoDto.setNombre(dueno.getNombre());
            duenoDto.setApellido(dueno.getApellido());
            duenoDto.setEmail(dueno.getEmail());
            duenoDto.setTelefono(dueno.getTelefono());
            duenoDto.setRol(dueno.getRol());
        }
        dto.setDueno(duenoDto);
        return dto;
    }
    public MascotaDetalleDto obtenerDetalleMascota(Integer id) {
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));

        Perfil dueno = perfilRepository.findById(mascota.getDuenoId())
                .orElseThrow(() -> new RuntimeException("Dueño no encontrado"));

        List<Cita> citas = citaRepository.findByMascotaIdAndEstado(mascota.getId(), "completada");

        MascotaDetalleDto dto = new MascotaDetalleDto();


        MascotaResponseDto mascotaDto = new MascotaResponseDto();
        mascotaDto.setId(mascota.getId());
        mascotaDto.setNombre(mascota.getNombre());
        mascotaDto.setEspecie(mascota.getEspecie());
        mascotaDto.setSexo(mascota.getSexo());
        mascotaDto.setFechaNacimiento(mascota.getFechaNacimiento() != null ? mascota.getFechaNacimiento().toString() : null);
        dto.setMascota(mascotaDto);


        PerfilDto duenoDto = new PerfilDto();
        duenoDto.setNombre(dueno.getNombre());
        duenoDto.setApellido(dueno.getApellido());
        duenoDto.setEmail(dueno.getEmail());
        duenoDto.setTelefono(dueno.getTelefono());
        dto.setDueno(duenoDto);


        dto.setCitas(citas.stream().map(c -> {
            CitaResponseDto cDto = new CitaResponseDto();
            cDto.setId(c.getId());
            cDto.setNombreMascota(mascota.getNombre());
            cDto.setEspecieMascota(mascota.getEspecie());
            cDto.setSexoMascota(mascota.getSexo());
            cDto.setFechaNacimiento(mascota.getFechaNacimiento() != null ? mascota.getFechaNacimiento().toString() : null);
            cDto.setNombreDueno(dueno.getNombre() + " " + dueno.getApellido());
            cDto.setEmailDueno(dueno.getEmail());
            cDto.setTelefonoDueno(dueno.getTelefono());
            cDto.setDetalle(c.getDetalle());
            cDto.setDiagnostico(c.getDiagnostico());
            cDto.setServicio(c.getServicio());
            cDto.setFecha(c.getFecha().toString());
            cDto.setHora(c.getHora().toString());
            cDto.setEstado(c.getEstado());
            return cDto;
        }).collect(Collectors.toList()));

        return dto;
    }
}
