# Architecture Logicielle

mvn clean install pour les bonnes dépendances
h2database pour avoir une base de données en mémoire directement, c'est + pratique

pour voir les recettes avec swagger : http://localhost:8080/swagger-ui/index.html
Exemple du json pour ajouter une recette :
{
"id": 0,
"nom": "steak frite",
"description": "miam",
"ingredients": [
{
"id": 1,
"nom": "steak",
"quantite": "200g"
},
{
"id": 2,
"nom": "frites",
"quantite": "150g"
}
]
}

sinon : http://localhost:8080/api/recettes

utiliser prettier :
npx prettier --check .
npx prettier --write .

RAJOUTER QULICE DANS LES HOOKS DE PRECOMMIT

pour check qulice : mvn clean qulice:check

./task verify pour check une pipeline entière
