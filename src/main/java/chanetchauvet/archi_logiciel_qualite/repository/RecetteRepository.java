/*
 * Bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.repository;

import chanetchauvet.archi_logiciel_qualite.model.Recette;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository pour l'accès aux données des recettes.
 * @since 0.0.1
 */
// @checkstyle WhitespaceAround (1 line)
public interface RecetteRepository extends JpaRepository<Recette, Long> {}
