package cl.mpazpro.activitiesservice.repository;

import cl.mpazpro.activitiesservice.entity.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
}
