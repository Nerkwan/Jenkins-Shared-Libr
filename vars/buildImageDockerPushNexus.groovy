#!/usr/bin/env groovy
def call() {
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId:'nexus-docker-repo', passwordVariable:'PASS', usernameVariable:'USER')]) {
            sh "docker build -t 192.168.122.159:8083/spring-homework:$IMAGE_NAME ."
            sh "echo '${PASS}' | docker login -u '${USER}' --password-stdin 192.168.122.159:8083"
            sh "docker push 192.168.122.159:8083/spring-homework:$IMAGE_NAME"
    }
}