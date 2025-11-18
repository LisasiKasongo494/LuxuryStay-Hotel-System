pipeline {
    agent any

    tools {
        jdk 'JDK11'  // This should now work after configuration
    }

    stages {
        stage('Checkout') {
            steps {
                echo '✅ Checking out Luxury Stay Hotel System from GitHub...'
                checkout scm
            }
        }

        stage('Environment Info') {
            steps {
                echo '🔧 Checking environment...'
                bat 'java -version'
                bat 'javac -version'
                bat 'git --version'
            }
        }

        stage('Project Structure') {
            steps {
                echo '📁 Displaying project structure...'
                bat 'dir'
                bat 'tree /F .'
            }
        }

        stage('Success') {
            steps {
                echo '🎉 Luxury Stay Hotel System - Jenkins pipeline working!'
                echo 'All systems operational!'
            }
        }
    }

    post {
        always {
            echo '🏁 Luxury Stay Hotel System pipeline completed.'
        }
    }
}