stage("deploy") {
    steps {
        script {
            echo "Deploying docker image to EC2..."
            def dockerComposeCmd = "docker-compose -f docker-compose.yaml up --detach"
            def ec2Instance = "ec2-user@158.160.178.106"

            sshagent(['ec2-server-key']){
                sh "scp docker-compose.yaml ${ec2Instance}:/home/ec2-user"
                sh "docker-compose -f docker-compose.yaml up --detach"
                sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerComposeCmd}"
            }
        }
    }
}