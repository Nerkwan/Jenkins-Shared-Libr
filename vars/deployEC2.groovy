#!/usr/bin/env groovy
def call(){
    echo "Deploying docker image to EC2..."
    def dockerRmCmd = "docker  rm -f ec2-user-spring-homework-1"
    def dockerRmiCmd = " docker rmi -f 158.160.184.151:8083/spring-homework:1.0"
    def dockerComposeCmd = "docker-compose -f docker-compose.yaml up --detach"
    def ec2Instance = "ec2-user@52.59.224.51"
    withCredentials([usernamePassword(credentialsId:'nexus-docker-repo', passwordVariable:'PASS', usernameVariable:'USER')]) {
        sh "echo '${PASS}' | docker login -u '${USER}' --password-stdin 158.160.184.151:8083"
    }
    sshagent(['ec2-server-key']){
        sh "scp -o StrictHostKeyChecking=no docker-compose.yaml ${ec2Instance}:/home/ec2-user"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerRmCmd}"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerRmiCmd}"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerComposeCmd}"
    }
}
