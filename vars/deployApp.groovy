def call(String imageRepository, String imageTag, String composeDir = '.') {

    if (!(imageRepository ==~ /[a-zA-Z0-9._\/-]+/)) {
        error("Invalid Docker image repository: ${imageRepository}")
    }

    if (!(imageTag ==~ /[a-zA-Z0-9_.-]+/)) {
        error("Invalid Docker image tag: ${imageTag}")
    }

    dir(composeDir) {
        echo "Deploying application using image: ${imageRepository}:${imageTag}"

        sh """
            set -eu

            docker compose config --quiet

            docker pull '${imageRepository}:${imageTag}'

            docker compose up -d --no-build

            docker compose ps
        """

        echo 'Deployment completed successfully.'
    }
}