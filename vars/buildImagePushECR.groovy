#!/usr/bin/env groovy
def call() {
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId:'aws-ecr', passwordVariable:'PASS', usernameVariable:'USER')]) {
        sh "aws ecr get-login-password --region eu-central-1 | docker login --username AWS --password-stdin 971915514289.dkr.ecr.eu-central-1.amazonaws.com"
        sh "docker build -t 971915514289.dkr.ecr.eu-central-1.amazonaws.com/spring-homework:$IMAGE_NAME ."
        sh "docker push 971915514289.dkr.ecr.eu-central-1.amazonaws.com/spring-homework:$IMAGE_NAME"
    }
}