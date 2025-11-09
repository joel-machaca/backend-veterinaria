package pe.edu.idat.veterinaria.parcial.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.edu.idat.veterinaria.parcial.entity.Perfil;

import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil,Integer> {
    Optional<Perfil> findByEmailAndPassword(String email, String password);
    Optional<Perfil> findByEmail(String email);
}
