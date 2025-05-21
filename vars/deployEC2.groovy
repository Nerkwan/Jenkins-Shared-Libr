#!/usr/bin/env groovy
def call(){
    echo "Deploying docker image to EC2..."
    def dockerComposeCmd = "docker-compose -f docker-compose.yaml up --pull --detach"
    def ec2Instance = "ec2-user@18.197.123.15"
    sshagent(['ec2-server-key']){
        sh "scp -o StrictHostKeyChecking=no docker-compose.yaml ${ec2Instance}:/home/ec2-user"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerComposeCmd}"
    }
}
