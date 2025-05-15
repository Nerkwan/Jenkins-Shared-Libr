#!/usr/bin/env groovy

def call(){
    sh "curl \"https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip\" -o \"awscliv2.zip\""
    sh "rm -f README.md"
    sh "rm -rf aws"
    sh "unzip awscliv2.zip"
    sh "mkdir /usr/local/aws-cli && chmod -R 755 /usr/local/aws-cli/"
    sh "./aws/install"
}