#!/usr/bin/env groovy
def call(String imageName) {
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId: 'docker-hub-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh "docker build -t $imageName ."
    }
}