#!/usr/bin/env groovy
def call() {
    echo 'incrementing app version...'
    sh 'git config --global user.email "Nerkwan@yandex.ru"'
    sh 'git config --global user.name "Nerkwan"'
    sh 'npm version patch'
    /*def matcher = readFile('package.json') =~ '"version" (.+)'*/
    def versionCmd = "npm pkg get version --workspaces=false | tr -d \\\"\n"
    env.IMAGE_NAME = "${versionCmd}-$BUILD_NUMBER"

}