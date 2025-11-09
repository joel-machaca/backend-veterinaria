package pe.edu.idat.veterinaria.parcial.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.idat.veterinaria.parcial.Dto.CitaDto;
import pe.edu.idat.veterinaria.parcial.Dto.CitaResumenDto;
import pe.edu.idat.veterinaria.parcial.entity.Cita;
import pe.edu.idat.veterinaria.parcial.entity.Mascota;

import java.util.List;

public interface CitaRepository extends JpaRepository<Cita,Integer> {
    @Query("SELECT new pe.edu.idat.veterinaria.parcial.Dto.CitaResumenDto(" +
            "c.id, c.fecha, c.hora, c.estado, c.servicio, c.mascota.nombre, " +
            "CONCAT(c.dueno.nombre, ' ', c.dueno.apellido)) " +
            "FROM Cita c WHERE c.mascota.id = :mascotaId")
    List<CitaResumenDto> listarCitasPorMascota(@Param("mascotaId") Integer mascotaId);
    List<Cita> findByMascotaIdAndEstado(Integer mascotaId, String estado);
}
