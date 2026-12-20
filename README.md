# TP 25 - Microservices + Docker + Consul

Structure :
  docker-compose.yml
  clientService/   (Dockerfile, pom.xml, src)   port 8088
  voitureService/  (Dockerfile, pom.xml, src)   port 8089
  gatewayService/  (Dockerfile, pom.xml, src)   port 8888

## Commandes
  docker --version ; docker compose version
  docker build -t client-service:1.0 ./clientService        (test d'une image seule)
  docker compose up -d --build
  docker compose ps
  docker compose logs -f consul
  docker compose logs -f client-service
  docker compose down            (ajouter -v pour effacer les bases)

## Vérifications
- Consul UI      : http://localhost:8500  > Services : gateway, service-client, service-voiture
- phpMyAdmin     : http://localhost:8081  (serveur mysql, root / root) > Micro_ClientDB, Micro_VoitureDB
  (les bases apparaissent après le démarrage des services)
- Client direct  : http://localhost:8088/api/clients
- Voiture direct : http://localhost:8089/api/voitures
- Gateway        : http://localhost:8888/actuator/health

## Tests complets via la Gateway
POST http://localhost:8888/service-client/api/clients    {"nom":"Salma","age":22}
POST http://localhost:8888/service-voiture/api/voitures  {"marque":"Toyota","modele":"Yaris","matricule":"12345-A-1","clientId":1}
GET  http://localhost:8888/service-voiture/api/voitures

## Défis
1. docker compose restart client-service   -> observer Consul (le service disparaît puis revient)
2. docker compose logs -f gateway-service  -> repérer démarrage Spring Boot, connexion Consul, enregistrement

## Dépannage
- "port is already allocated" : changer le port à gauche dans "ports" (ex: "3307:3306").
- Service absent de Consul : docker compose logs <service> ; vérifier SPRING_CLOUD_CONSUL_HOST=consul.
- Service en rouge dans Consul : actuator manquant ou service pas encore démarré.
- Erreur MySQL : attendre le healthcheck, vérifier root/root et l'URL jdbc:mysql://mysql:3306/...
