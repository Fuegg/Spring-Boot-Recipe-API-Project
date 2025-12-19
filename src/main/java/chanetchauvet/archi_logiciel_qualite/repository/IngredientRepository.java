/*
 * bloc licence
 */
package chanetchauvet.archi_logiciel_qualite.repository;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository pour l'accès aux données des ingrédients.
 * @since 0.0.1
 */
// @checkstyle WhitespaceAround (1 line)
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {}
