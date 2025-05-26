#!/usr/bin/env groovy
def call(){
    echo "Deploying docker image to EC2..."
    def tagShellCmd = "bash ./tag-var.sh ${IMAGE_NAME}"
    /*def dockerComposeCmd = "docker-compose -f docker-compose.yaml up --detach"*/
    def ec2Instance = "ec2-user@18.195.122.242"
    sshagent(['ec2-server-key']) {
        sh "scp -o StrictHostKeyChecking=no tag-var.sh ${ec2Instance}:/home/ec2-user"
        sh "scp -o StrictHostKeyChecking=no docker-compose.yaml ${ec2Instance}:/home/ec2-user"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${tagShellCmd}"
    }
}
