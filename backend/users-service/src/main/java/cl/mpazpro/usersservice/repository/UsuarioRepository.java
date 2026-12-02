package cl.mpazpro.usersservice.repository;

import cl.mpazpro.usersservice.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
