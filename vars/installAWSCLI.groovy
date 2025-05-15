#!/usr/bin/env groovy

def call(){
    sh "curl \"https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip\" -o \"awscliv2.zip\""
    sh "rm -f README.md"
    sh "rm -rf aws"
    sh "unzip awscliv2.zip"
    sh "sudo su"
    sh "./aws/install"
}