package cl.mpazpro.progressservice.repository;

import cl.mpazpro.progressservice.entity.Progreso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgresoRepository extends JpaRepository<Progreso, Long> {
    List<Progreso> findByStudentId(Long studentId);
}
