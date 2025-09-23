# Compilar y empaquetar
mvn clean package

# Construir imagen Docker
docker build -t kuber-api:1.0.0 .

# Ejecutar con Docker Compose (incluye Kafka)
docker-compose up -d

# Desplegar en Kubernetes
kubectl apply -f kubernetes/configmap.yaml
kubectl apply -f kubernetes/secret.yaml
kubectl apply -f kubernetes/deployment.yaml
kubectl apply -f kubernetes/service.yaml

# Verificar el despliegue
kubectl get pods
kubectl get services
kubectl get deployments

# Ver logs de un pod específico
kubectl logs -f deployment/kuber-api

# Escalar la aplicación
kubectl scale deployment/kuber-api --replicas=5