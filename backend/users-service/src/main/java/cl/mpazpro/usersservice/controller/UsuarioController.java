package cl.mpazpro.usersservice.controller;

import cl.mpazpro.usersservice.entity.Usuario;
import cl.mpazpro.usersservice.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioRepository repository;
    public UsuarioController(UsuarioRepository repository) { this.repository = repository; }
    @GetMapping public List<Usuario> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Usuario one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PostMapping public Usuario create(@Valid @RequestBody Usuario value) { return repository.save(value); }
    @PutMapping("/{id}") public Usuario update(@PathVariable Long id, @Valid @RequestBody Usuario value) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        try { var field = Usuario.class.getDeclaredField("id"); field.setAccessible(true); field.set(value, id); } catch (ReflectiveOperationException ex) { throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR); }
        return repository.save(value);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND); repository.deleteById(id); }
}
