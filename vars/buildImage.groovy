#!/usr/bin/env groovy
def call(){
    echo "building the image..."
    withCredentials([usernamePassword(credentialsId:'docker-hub-repo', passwordVariable:'PASS', usernameVariable:'USER')]){
        sh 'docker build -t nerkwan1/demo-app:jma-2.1 .'
        sh 'echo $PASS | docker login -u $USER --password-stdin'
        sh 'docker push nerkwan1/demo-app:jma-2.1'
    }
}