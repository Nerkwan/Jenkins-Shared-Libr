#!/usr/bin/env groovy
def call() {
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId:'nexus-docker-repo', passwordVariable:'PASS', usernameVariable:'USER')]) {
            sh "docker build -t 158.160.178.106:8083/spring-homework:1.0 ."
            sh "echo '${PASS}' | docker login -u '${USER}' --password-stdin 192.168.122.159:8083"
            sh "docker push 158.160.178.106:8083/spring-homework:1.0"
    }
}