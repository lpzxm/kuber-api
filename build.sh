#!/bin/bash

# Build the project
mvn clean package

# Build Docker image
docker build -t kuber-api:1.0.0 .

# Load image to kind (if using local Kubernetes)
kind load docker-image kuber-api:1.0.0

# Deploy to Kubernetes
kubectl apply -f kubernetes/configmap.yaml
kubectl apply -f kubernetes/secret.yaml
kubectl apply -f kubernetes/deployment.yaml
kubectl apply -f kubernetes/service.yaml

# Wait for deployment to complete
kubectl rollout status deployment/kuber-api

# Show services
kubectl get services