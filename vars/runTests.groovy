def call(String projectDir = '.', String command = './mvnw test') {
    dir(projectDir) {
        echo "Running tests in: ${projectDir}"

        sh 'chmod +x mvnw'
        sh command

        echo 'Tests completed successfully.'
    }
}