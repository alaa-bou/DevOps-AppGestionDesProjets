pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    stages {
        stage('Checkout GitHub') {
            steps {
                checkout scm
            }
        }

        stage('Build Spring Boot') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    withCredentials([string(credentialsId: 'sonarqube-token', variable: 'SONAR_TOKEN')]) {
                        sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.projectKey=projet-prof-spring -Dsonar.host.url=http://127.0.0.1:9000 -Dsonar.token=$SONAR_TOKEN'
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'Build termine avec succes !'
        }
        failure {
            echo 'Erreur pendant le Build !'
        }
    }
}
