#!/usr/bin/env groovy
def call() {
    echo 'incrementing app version...'
    sh 'npm version patch'
    def matcher = readFile('package.json') =~ '"version" (.+)'
    def version = matcher[0][1]
    /*env.IMAGE_NAME = "$version-$BUILD_NUMBER"*/
    env.IMAGE_NAME = "$version"
}