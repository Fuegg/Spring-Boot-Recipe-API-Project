# Architecture Logicielle

mvn clean install pour les bonnes dépendances
h2database pour avoir une base de données en mémoire directement, c'est + pratique

pour voir les recettes avec swagger : http://localhost:8081/swagger-ui/index.html
Exemple du json pour ajouter une recette :
{
"nom": "Lasagnes à la Bolognaise",
"description": "Recette traditionnelle italienne"
}

sinon : http://localhost:8081/api/recettes

utiliser prettier :
npx prettier --check .
npx prettier --write .

RAJOUTER QULICE DANS LES HOOKS DE PRECOMMIT

pour check qulice : mvn clean qulice:check

./task verify pour check une pipeline entière
