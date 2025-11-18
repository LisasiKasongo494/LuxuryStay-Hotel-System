pipeline {
    agent any

    tools {
        jdk 'JDK11'  // Make sure this matches your Java version
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Luxury Stay Hotel System...'
                bat 'javac --version'  // Windows - use 'sh' for Linux/Mac
            }
        }

        stage('Test Compilation') {
            steps {
                echo 'Testing module compilation...'
                bat 'javac -d build hotel.management/src/hotel/management/HotelManagementSystem.java luxury.rooms/src/luxury/rooms/*.java premium.guests/src/premium/guests/*.java'
            }
        }

        stage('Run') {
            steps {
                echo 'Running the application...'
                bat 'java -cp build hotel.management.HotelManagementSystem'
            }
        }
    }

    post {
        always {
            echo 'Luxury Stay Hotel System pipeline completed.'
        }
        success {
            echo '✅ Build and test successful!'
        }
        failure {
            echo '❌ Build or test failed!'
        }
    }
}