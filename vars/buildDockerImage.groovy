def call(String imageName, String imageTag, String contextDir = '.') {

    if (!(imageName ==~ /[a-zA-Z0-9._\/-]+/)) {
        error("Invalid Docker image repository: ${imageName}")
    }

    if (!(imageTag ==~ /[a-zA-Z0-9_.-]+/)) {
        error("Invalid Docker image tag: ${imageTag}")
    }

    dir(contextDir) {
        echo "Building Docker image: ${imageName}:${imageTag}"

        sh "docker build -t '${imageName}:${imageTag}' ."

        echo 'Docker image build completed successfully.'
    }
}