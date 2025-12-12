package chanetchauvet.archi_logiciel_qualite.repository;

import chanetchauvet.archi_logiciel_qualite.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {}
