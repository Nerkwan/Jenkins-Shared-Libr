#!/usr/bin/env groovy
def call(){
    echo "Deploying docker image to EC2..."
    def dockerComposeCmd = "docker-compose -f docker-compose.yaml up --detach"
    def ec2Instance = "ec2-user@3.121.40.150"
    withCredentials([aws(accessKeyVariable: 'AWS_ACCESS_KEY_ID', credentialsId: 'aws-ecr', secretKeyVariable: 'AWS_SECRET_ACCESS_KEY')]) {
        sh "aws ecr get-login-password --region eu-central-1 | sudo docker login --username AWS --password-stdin 971915514289.dkr.ecr.eu-central-1.amazonaws.com"
        sshagent(['ec2-server-key']) {
            sh "scp -o StrictHostKeyChecking=no docker-compose.yaml ${ec2Instance}:/home/ec2-user"
            sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerComposeCmd}"
        }
    }
}
