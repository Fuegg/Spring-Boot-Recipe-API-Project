package CHANET_CHAUVET.Archi_logiciel_qualite.repository;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Recette;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface RecetteRepository extends JpaRepository<Recette, Long> {}
