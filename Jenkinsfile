pipeline {
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Java Build and Test') {
            steps {
                dir('java-service') {
                    bat '"C:\\Users\\K.GEETHANJALI\\Downloads\\apache-maven-3.9.16-bin\\apache-maven-3.9.16\\bin\\mvn.cmd" clean test'
                }
            }
        }

        stage('Frontend Build') {
            steps {
                dir('app/client') {
                    bat 'npm ci'
                    bat 'npm run build'
                }
            }
        }

        stage('Backend Dependency Check') {
            steps {
                dir('app/server') {
                    bat 'npm ci'
                }
            }
        }

        stage('Backend Docker Build') {
            steps {
                dir('app/server') {
                    bat 'docker build -t ecostream-backend:latest .'
                }
            }
        }

        stage('Save and Import Docker Image into Kubernetes') {
            steps {
                dir('app/server') {
                    bat 'docker save -o ecostream-backend.tar ecostream-backend:latest'
                    bat 'minikube image load ecostream-backend:latest'
                    bat 'minikube image ls'
                }
            }
        }
    }

    post {
        success {
            echo 'EcoStream CI/CD pipeline completed successfully.'
        }

        failure {
            echo 'EcoStream CI/CD pipeline failed. Check the stage logs.'
        }
    }
}
