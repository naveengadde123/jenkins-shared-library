def call(String imageName) {
    echo "Pushing Docker Image ${imageName}"
    sh "docker push ${imageName}"
}