stage("deploy") {
    steps {
        script {
            echo "Deploying docker image to EC2..."

            def dockerCmd = 'docker run -p 5000:5000 -d '
            def ec2Instance = "ec2-user@52.59.224.51"

            sshagent(['ec2-server-key']){
                sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} ${dockerCmd}"
            }
        }
    }
}