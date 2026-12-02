package cl.mpazpro.activitiesservice.controller;

import cl.mpazpro.activitiesservice.entity.Actividad;
import cl.mpazpro.activitiesservice.repository.ActividadRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/actividades")
@CrossOrigin(origins = "*")
public class ActividadController {

    private final ActividadRepository repository;

    public ActividadController(ActividadRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Actividad> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Actividad obtener(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actividad crear(@Valid @RequestBody Actividad actividad) {
        return repository.save(actividad);
    }

    @PutMapping("/{id}")
    public Actividad actualizar(@PathVariable Long id, @Valid @RequestBody Actividad actividad) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        actividad.setTitle(actividad.getTitle());
        return repository.save(actividad);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}