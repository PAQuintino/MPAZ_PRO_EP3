package cl.mpazpro.contentsservice.repository;

import cl.mpazpro.contentsservice.entity.Contenido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContenidoRepository extends JpaRepository<Contenido, Long> {
}
