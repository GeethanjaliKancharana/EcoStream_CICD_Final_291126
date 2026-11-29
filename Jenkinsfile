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
    }

    post {
        success {
            echo 'EcoStream CI pipeline completed successfully.'
        }

        failure {
            echo 'EcoStream CI pipeline failed. Check the stage logs.'
        }
    }
}
