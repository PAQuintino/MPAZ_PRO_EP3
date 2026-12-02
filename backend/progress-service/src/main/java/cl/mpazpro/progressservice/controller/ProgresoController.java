package cl.mpazpro.progressservice.controller;

import cl.mpazpro.progressservice.entity.Progreso;
import cl.mpazpro.progressservice.repository.ProgresoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/progresos")
@CrossOrigin(origins = "*")
public class ProgresoController {
    private final ProgresoRepository repository;
    public ProgresoController(ProgresoRepository repository) { this.repository = repository; }
    @GetMapping public List<Progreso> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Progreso one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PostMapping public Progreso create(@Valid @RequestBody Progreso value) { return repository.save(value); }
    @PutMapping("/{id}") public Progreso update(@PathVariable Long id, @Valid @RequestBody Progreso value) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        try { var field = Progreso.class.getDeclaredField("id"); field.setAccessible(true); field.set(value, id); } catch (ReflectiveOperationException ex) { throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR); }
        return repository.save(value);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND); repository.deleteById(id); }
    @GetMapping("/estudiante/{studentId}")
    public List<Progreso> byStudent(@PathVariable Long studentId) { return repository.findByStudentId(studentId); }
}
