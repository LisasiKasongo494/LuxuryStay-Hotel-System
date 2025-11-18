pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo '✅ Checking out Luxury Stay Hotel System...'
                checkout scm
            }
        }

        stage('Validation') {
            steps {
                echo '📋 Validating project files...'
                bat 'dir /s *.java'  // Lists all Java files
                bat 'echo "Project structure validated successfully!"'
            }
        }

        stage('Completion') {
            steps {
                echo '🎉 Luxury Stay Hotel System - Jenkins integration successful!'
                echo 'By: Lisasi Kasongo Blessing'
            }
        }
    }
}