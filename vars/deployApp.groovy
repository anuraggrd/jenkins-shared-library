def call(String serviceName) {
    echo "Deploying application service: ${serviceName}"
    sh "docker compose up -d --no-deps ${serviceName}"
    echo "Deployment command completed for ${serviceName}."
}
