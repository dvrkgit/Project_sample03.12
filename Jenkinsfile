pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 25, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    environment {
        SONARQUBE_SERVER = 'SonarQube-Server'
        SONAR_PROJECT_KEY = 'devops-webapp'
        TOMCAT_URL = 'http://172.31.22.130:8080'
        TOMCAT_CONTEXT = '/devops-webapp'
    }

    stages {
        stage('1 - Checkout') {
            steps { checkout scm }
        }

        stage('2 - Build and Unit Test') {
            steps { sh 'mvn -B clean test' }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: false
                }
            }
        }

        stage('3 - JaCoCo Coverage Gate and WAR Package') {
            steps { sh 'mvn -B verify' }
            post {
                always {
                    archiveArtifacts artifacts: 'target/site/jacoco/**', allowEmptyArchive: true
                }
            }
        }

        stage('4 - SonarQube Analysis') {
            steps {
                withSonarQubeEnv("${SONARQUBE_SERVER}") {
                    sh 'mvn -B sonar:sonar -Dsonar.projectKey=devops-webapp -Dsonar.projectName="DevOps Web Application"'
                }
            }
        }

        stage('5 - SonarQube Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('6 - Deploy to Tomcat 10') {
            when { branch 'master' }
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'df353169-ed85-4948-bdbd-07373ffa4504',
                    usernameVariable: 'TOMCAT_USER',
                    passwordVariable: 'TOMCAT_PASSWORD'
                )]) {
                    sh '''
                      set +x
                      curl --fail --silent --show-error \
                        --user "$TOMCAT_USER:$TOMCAT_PASSWORD" \
                        --upload-file target/devops-webapp.war \
                        "$TOMCAT_URL/manager/text/deploy?path=$TOMCAT_CONTEXT&update=true"
                    '''
                }
            }
        }
    }

    post {
        success { echo 'CI/CD completed: tests, coverage, SonarQube gate and deployment passed.' }
        failure { echo 'Pipeline failed. Review the stage log and correct the reported issue.' }
    }
}
