package CHANET_CHAUVET.Archi_logiciel_qualite.repository;

import CHANET_CHAUVET.Archi_logiciel_qualite.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}