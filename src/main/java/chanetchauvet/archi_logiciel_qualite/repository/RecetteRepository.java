package chanetchauvet.archi_logiciel_qualite.repository;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetteRepository extends JpaRepository<Recette, Long> {}
