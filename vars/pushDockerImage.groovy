def call(String imageName, String imageTag) {

    if (!(imageName ==~ /[a-zA-Z0-9._\/-]+/)) {
        error("Invalid Docker image repository: ${imageName}")
    }

    if (!(imageTag ==~ /[a-zA-Z0-9_.-]+/)) {
        error("Invalid Docker image tag: ${imageTag}")
    }

    echo "Pushing Docker image: ${imageName}:${imageTag}"

    sh "docker push '${imageName}:${imageTag}'"

    echo 'Docker image pushed successfully.'
}