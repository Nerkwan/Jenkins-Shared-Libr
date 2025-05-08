#!/usr/bin/env groovy
def call() {
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId:'nexus-docker-repo', passwordVariable:'PASS', usernameVariable:'USER')]) {
            sh "docker build -t 158.160.184.151:8083/$IMAGE_NAME ."
            sh "echo '${PASS}' | docker login -u '${USER}' --password-stdin 158.160.184.151:8083"
            sh "docker push 158.160.184.151:8083/$IMAGE_NAME"
    }
}