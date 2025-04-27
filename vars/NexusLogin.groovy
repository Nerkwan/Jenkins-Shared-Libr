#!/usr/bin/env groovy
def call(String imageName){
    withCredentials([usernamePassword(credentialsId:'nexus-docker-repo', passwordVariable:'PASS', usernameVariable:'USER')]) {
        sh "echo '${PASS}' | docker login -u '${USER}' --password-stdin 192.168.122.159:8083"
        sh "docker push 192.168.122.159:8083/$imageName"
    }
}