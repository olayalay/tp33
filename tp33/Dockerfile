# Dockerfile modifié pour TP33
# Utilise une image Java officielle
FROM openjdk:17-jdk-slim

# Définit le répertoire de travail
WORKDIR /app

# Copie le fichier jar généré
COPY target/demo_k8s-0.0.1-SNAPSHOT.jar app.jar

# Expose le port utilisé par l'application
EXPOSE 8080

# Commande de lancement
ENTRYPOINT ["java", "-jar", "app.jar"]
