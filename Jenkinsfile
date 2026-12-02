pipeline {
    agent any

    environment {
        DOCKERHUB_USER = 'sarabennejma'
    }

    stages {
        stage('Récupération du projet') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/sarabenejma/DevOps-AppGestionDesProjets.git'
            }
        }

        stage("Création de l'image Docker") {
            steps {
                sh 'docker compose build'
            }
        }

        stage("Push de l'image sur Docker Hub") {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh 'docker compose push backend frontend'
                    sh 'docker logout'
                }
            }
        }

        stage('Déploiement') {
            steps {
                sh 'docker compose up -d'
            }
        }
    }
}
