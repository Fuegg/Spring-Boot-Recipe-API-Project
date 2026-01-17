# Architecture Logicielle et qualité

## Prérequis

- Java 17+
- Maven
- Kafka et Zookeeper (local ou Docker)
- Swagger / Postman / curl pour tester les endpoints

# Lancer l’application Spring Boot

- se placer à la racine du projet :
  cd ~/shared/ZZ2/archi_logiciel_qualite/architecture-logicielle

- ./task build (pour compiler)
- ./task run (pour lacer l'application)

# Kafka

- lancer zookeeper : bin/zookeeper-server-start.sh config/zookeeper.properties
- lancer kafka : bin/kafka-server-start.sh config/server.properties
- voir les recettes créées dans un terminal : bin/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic recette-topic --from-beginning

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

pour check qulice : mvn clean qulice:check

./task verify pour check une pipeline entière
