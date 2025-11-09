package pe.edu.idat.veterinaria.parcial.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.veterinaria.parcial.entity.Cita;
import pe.edu.idat.veterinaria.parcial.entity.Mascota;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota,Integer> {
    List<Mascota> findByDuenoId(Integer duenoId);

}
