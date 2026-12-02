pipeeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                chechkout scm
            
            }
        }
        stage('Build') {
            steps {
                echo 'Complilling java application'
                bat 'javac App.java AppTest.java'

            }
        }
        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java -cp . AppTest'
            }
        }
        stage('Run Application') {
            steps {
                echo 'Running java application'
                bat 'java -cp . App'
            }
        }
    }
    post {
        success {
            echo 'CI Pipeline completed sucessfully'
        }
        failure {
            echo 'CI pipeline failed'
        }
    }
}
