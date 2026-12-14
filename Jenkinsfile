pipeline {
    agent any
    environment {
        REPO_URL = 'https://github.com/SantiagoBole/java-automation-training.git'
        FRAMEWORK_BRANCH = 'task/unit_3_practice'
        IMAGE = 'gprestes/the-internet'
        CONTAINER_NAME = 'the-internet'
        APP_PORT = '5000'
        BASE_URL = 'http://localhost:5000'
        LOGIN_USERNAME = credentials('login-username')
        LOGIN_PASSWORD = credentials('login-password')
        BASIC_AUTH_USERNAME = credentials('basic-auth-username')
        BASIC_AUTH_PASSWORD = credentials('basic-auth-password')
    }
    stages {
        stage('Preparation') {
            steps {
                git branch: "${FRAMEWORK_BRANCH}", credentialsId: 'github-token-cred', url: "${REPO_URL}"
            }
        }

        stage('Cleanup') {
            steps {
                bat '''
                docker stop %CONTAINER_NAME% || ver > nul
                docker rm %CONTAINER_NAME% || ver > nul
                '''
            }
        }

        stage('Deployment') {
            steps {
                bat 'docker pull %IMAGE%'
                bat 'docker run -d --name %CONTAINER_NAME% -p %APP_PORT%:5000 %IMAGE%'
            }
        }

        stage('Health Verification') {
            steps {
                timeout(time: 2, unit: 'MINUTES') {
                    waitUntil {
                        script {
                            def status = bat(script: '@curl -s -o nul -w "%%{http_code}" %BASE_URL% || ver > nul', returnStdout: true).trim()
                            echo "Status: ${status}"
                            return status == '200'
                        }
                    }
                }
            }
        }

        stage('Test Execution') {
            steps {
                bat 'mvn clean test'
            }
        }
    }
    post {
        always {
            bat '''
            docker stop %CONTAINER_NAME% || ver > nul
            docker rm %CONTAINER_NAME% || ver > nul
            '''
        }
    }
}
