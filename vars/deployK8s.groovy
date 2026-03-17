def call() {
    echo "Deploying application to Kubernetes"
    sh "kubectl apply -f kubernetes/deployment.yaml"
}