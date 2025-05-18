#!/usr/bin/env groovy

def call(){
    docker.withRegistry("971915514289.dkr.ecr.eu-central-1.amazonaws.com", "ecr:eu-central-1:aws-ecr") {
        sh "docker build -t 971915514289.dkr.ecr.eu-central-1.amazonaws.com/spring-homework:$IMAGE_NAME ."
        docker.image("spring-homework:$IMAGE_NAME").push()
    }
}