def call(String projectDir = '.', String command = './mvnw clean verify') {
    dir(projectDir) {
        echo "Building application in: ${projectDir}"

        sh 'chmod +x mvnw'
        sh command

        echo 'Application build completed successfully.'
    }
}