Feature: Gestion des recettes
  En tant qu'utilisateur
  Je veux créer et récupérer des recettes
  Afin de gérer ma cuisine

  Scenario: Création réussie d'une recette
    Given l'application est démarrée
    When je tente de créer une recette nommée "Crêpes"
    Then la réponse doit être un succès
    And la recette créée doit avoir le nom "Crêpes"