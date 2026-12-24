package jenkins.jenkinsfiles

node {
    stage('Failure'){
        error 'shoold fail'
    }
}

