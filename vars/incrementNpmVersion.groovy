#!/usr/bin/env groovy
def call() {
    echo 'incrementing app version...'
    sh 'git config --global user.email "jenkins@example.com"'
    sh 'git config --global user.name "Jenkins CI"'
    /*sh 'npm version patch'*/
    /*def matcher = readFile('package.json') =~ '"version" (.+)'*/
    def versionCmd = 'sh "npm pkg get version --workspaces=false | tr -d \\\"\n"'
    env.IMAGE_NAME = "'${versionCmd}'-$BUILD_NUMBER"
    sh "echo '${IMAGE_NAME}'"

}