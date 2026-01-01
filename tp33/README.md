# TP33 - Déploiement d'une application Spring Boot sur Kubernetes

Ce projet est une adaptation du TP33 pour le déploiement d'une application Java Spring Boot sur Kubernetes.

## Structure du projet
- `Dockerfile` : Image Docker pour l'application Spring Boot
- `k8s-configmap.yaml` : ConfigMap pour injecter des variables d'environnement
- `k8s-deployment.yaml` : Déploiement Kubernetes de l'application
- `k8s-service.yaml` : Service Kubernetes pour exposer l'application
- `src/` : Code source Java et ressources
- `pom.xml` : Configuration Maven

## Lancement rapide

1. **Build du projet**
   ```sh
   ./mvnw clean package
   ```
2. **Build de l'image Docker**
   ```sh
   docker build -t demo-k8s:latest .
   ```
3. **Déploiement sur Kubernetes**
   ```sh
   kubectl apply -f k8s-configmap.yaml
   kubectl apply -f k8s-deployment.yaml
   kubectl apply -f k8s-service.yaml
   ```
4. **Accès à l'application**
   - L'application est exposée sur le port 30033 de votre cluster Minikube ou Kubernetes local.

## Auteur
- Adapté pour TP33, Janvier 2026
