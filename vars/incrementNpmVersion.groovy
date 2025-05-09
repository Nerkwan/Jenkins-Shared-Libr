#!/usr/bin/env groovy
def call() {
    echo 'incrementing app version...'
    sh 'git config --global user.email "jenkins@example.com"'
    sh 'git config --global user.name "Jenkins CI"'
    sh 'npm --no-git-tag-version version patch'
    /*def matcher = readFile('package.json') =~ '"version" (.+)'*/
    def versionCmd = sh(
            script: 'npm pkg get version --workspaces=false | tr -d \\"',
            returnStdout: true
    ).trim()
    env.IMAGE_NAME = "${versionCmd}-$BUILD_NUMBER"
    sh "echo ${IMAGE_NAME}"

}