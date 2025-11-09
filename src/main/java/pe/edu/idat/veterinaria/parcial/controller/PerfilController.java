package pe.edu.idat.veterinaria.parcial.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.veterinaria.parcial.Dto.PerfilDto;
import pe.edu.idat.veterinaria.parcial.entity.Perfil;
import pe.edu.idat.veterinaria.parcial.services.PerfilService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/perfiles")
public class PerfilController {

    private final PerfilService service;

    public PerfilController(PerfilService service) {
        this.service = service;
    }

    @PostMapping("/registrar")
    public Perfil registrar(@RequestBody PerfilDto dto) {
        Perfil perfil = new Perfil();
        perfil.setNombre(dto.getNombre());
        perfil.setApellido(dto.getApellido());
        perfil.setEmail(dto.getEmail());
        perfil.setPassword(dto.getPassword());
        perfil.setTelefono(dto.getTelefono());
        return service.registrar(perfil);
    }

    @GetMapping
    public List<Perfil> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Perfil obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> datos) {
        String email = datos.get("email");
        String password = datos.get("password");

        Optional<Perfil> perfilOpt = service.buscarPorEmail(email);
        if (perfilOpt.isPresent()) {
            Perfil perfil = perfilOpt.get();
            if (perfil.getPassword().equals(password)) {
                return ResponseEntity.ok(perfil);
            }
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
    }

    @PutMapping("/{id}")
    public Perfil actualizar(@PathVariable Integer id, @RequestBody Perfil perfil) {
        perfil.setId(id);
        return service.actualizar(perfil);
    }


}
