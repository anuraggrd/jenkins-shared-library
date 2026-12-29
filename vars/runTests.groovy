def call() {
    echo 'Starting Maven tests...'
    sh 'mvn test'
    echo 'All tests completed successfully.'
}
