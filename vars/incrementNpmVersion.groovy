#!/usr/bin/env groovy
def call() {
    echo 'incrementing app version...'
    sh 'git config --global user.email "jenkins@example.com"'
    sh 'git config --global user.name "Jenkins CI"'
    sh 'npm version patch'
    def matcher = readFile('package.json') =~ '"version" (.+)'
    def version = matcher[0][1]
    env.IMAGE_NAME = "$version-$BUILD_NUMBER"

}