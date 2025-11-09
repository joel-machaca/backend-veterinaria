package pe.edu.idat.veterinaria.parcial.services;

import org.springframework.stereotype.Service;
import pe.edu.idat.veterinaria.parcial.entity.Perfil;
import pe.edu.idat.veterinaria.parcial.repository.PerfilRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {
    private final PerfilRepository repo;

    public PerfilService(PerfilRepository repo) {
        this.repo = repo;
    }

    public Perfil registrar(Perfil perfil) {
        return repo.save(perfil);
    }

    public List<Perfil> listar() {
        return repo.findAll();
    }

    public Optional<Perfil> obtenerPorId(Integer id) {
        return repo.findById(id);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
    public Perfil login(String email, String password) {
        return repo.findByEmailAndPassword(email, password).orElse(null);
    }
    public Optional<Perfil> buscarPorEmail(String email) {
        return repo.findByEmail(email);
    }

    public Perfil actualizar(Perfil perfil) {
        if (perfil.getId() == null || !repo.existsById(perfil.getId())) {
            throw new RuntimeException("Perfil no encontrado");
        }
        // Aquí podrías hacer un merge si quieres solo actualizar algunos campos
        return repo.save(perfil);
    }


}