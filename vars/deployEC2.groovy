stage("deploy") {
    steps {
        script {
            echo "Deploying docker image to EC2..."

            def dockerCmd = 'docker run -p 5000:5000 -d 158.160.178.106:8083/spring-homework:1.0'
            def ec2Instance = "ec2-user@158.160.178.106"

            sshagent(['ec2-server-key']){
                sh "scp docker-compose.yaml ${ec2Instance}:/home/ec2-user"
                sh "docker-compose -f docker-compose.yaml up --detach"
                sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerCmd}"
            }
        }
    }
}