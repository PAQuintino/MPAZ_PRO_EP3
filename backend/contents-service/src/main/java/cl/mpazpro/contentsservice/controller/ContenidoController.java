package cl.mpazpro.contentsservice.controller;

import cl.mpazpro.contentsservice.entity.Contenido;
import cl.mpazpro.contentsservice.repository.ContenidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/contenidos")
@CrossOrigin(origins = "*")
public class ContenidoController {
    private final ContenidoRepository repository;
    public ContenidoController(ContenidoRepository repository) { this.repository = repository; }
    @GetMapping public List<Contenido> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Contenido one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PostMapping public Contenido create(@Valid @RequestBody Contenido value) { return repository.save(value); }
    @PutMapping("/{id}") public Contenido update(@PathVariable Long id, @Valid @RequestBody Contenido value) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        try { var field = Contenido.class.getDeclaredField("id"); field.setAccessible(true); field.set(value, id); } catch (ReflectiveOperationException ex) { throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR); }
        return repository.save(value);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND); repository.deleteById(id); }
}
