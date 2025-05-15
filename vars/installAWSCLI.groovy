#!/usr/bin/env groovy

def call(){
    sh "curl \"https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip\" -o \"awscliv2.zip\""
    sh "unzip awscliv2.zip"
    sh "sudo bash ./aws/install"
}