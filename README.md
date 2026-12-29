# Jenkins Shared Library

Reusable Jenkins Pipeline functions written in Groovy.

## Library Structure

- vars/: Reusable pipeline functions
- src/: Reusable Groovy classes
- resources/: Static resources

## Available Functions

| Function | Description |
|---|---|
| buildApp() | Builds and packages Maven application |
| runTests() | Executes Maven tests |
| buildDockerImage(name, tag) | Builds Docker image |
| pushDockerImage(name, tag) | Pushes Docker image |
| deployApp(service) | Deploys Docker Compose service |

## Usage

Import the library in Jenkinsfile:

    @Library('jenkins-shared-library') _

Example:

    pipeline {
        agent any
        stages {
            stage('Build') {
                steps {
                    buildApp()
                }
            }
        }
    }

## Requirements

- Jenkins Pipeline support
- Java
- Maven
- Git
- Docker CLI and Docker daemon access for Docker functions
