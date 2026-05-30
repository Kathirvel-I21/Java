pipeline {
    agent any

    stages {
        stage('Checkout Code') {
            steps {
                git branch:'main', url:'https://github.com//Kathirvel-I21/Java.git'
            }
        }
        
        stage('Build') {
            steps {
                echo'Building Project...'
            }
        }
        stage('Test') {
            steps {
                echo'Testing application...'
            }
        }

        stage('Run') {
            steps {
                echo'Running Application...'
            }
        }
    }
}