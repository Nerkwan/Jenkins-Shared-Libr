#!/usr/bin/env groovy
def call() {
    echo "building the image..."
    withCredentials([aws(accessKeyVariable: 'AWS_ACCESS_KEY_ID', credentialsId: 'aws-ecr', secretKeyVariable: 'AWS_SECRET_ACCESS_KEY')]) {
        sh "aws ecr get-login-password --region eu-central-1 | docker login --username AWS --password-stdin 971915514289.dkr.ecr.eu-central-1.amazonaws.com"
        sh "docker build -t 971915514289.dkr.ecr.eu-central-1.amazonaws.com/spring-homework:$IMAGE_NAME ."
        sh "docker push 971915514289.dkr.ecr.eu-central-1.amazonaws.com/spring-homework:$IMAGE_NAME"
    }
}