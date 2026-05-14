package ni.edu.uam.apisprinboot.repository;

import ni.edu.uam.apisprinboot.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
