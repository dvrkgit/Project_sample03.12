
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
            steps {
                checkout scm
            }
        }

        stage('2 - Build, Unit Test and Package') {
            steps {
                script {
                    def mvn = tool 'Maven-3.9'

                    sh """
                        ${mvn}/bin/mvn -B clean package jacoco:report
                    """
                }
            }

            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml',
                          allowEmptyResults: true

                    archiveArtifacts artifacts:
                        'target/site/jacoco/**,target/devops-webapp.war',
                        allowEmptyArchive: true
                }
            }
        }

        stage('3 - SonarQube Analysis') {
            steps {
                script {
                    def mvn = tool 'Maven-3.9'

                    withSonarQubeEnv("${SONARQUBE_SERVER}") {
                        sh """
                            ${mvn}/bin/mvn -B sonar:sonar \
                            -Dsonar.projectKey=${SONAR_PROJECT_KEY} \
                            -Dsonar.projectName='DevOps Web Application' \
                            -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                        """
                    }
                }
            }
        }

        stage('4 - JaCoCo Coverage Gate') {
            steps {
                script {
                    def mvn = tool 'Maven-3.9'

                    sh """
                        ${mvn}/bin/mvn -B verify -DskipTests
                    """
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
        success {
            echo 'CI/CD completed successfully: Build, Tests, JaCoCo, SonarQube and Tomcat deployment.'
        }

        failure {
            echo 'Pipeline failed. Check the failed stage and its console output.'
        }
    }
}
