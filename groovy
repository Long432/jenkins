pipeline {
    agent any
    stages {
        stage('Hello') {
            steps {
                echo 'Kế nối thành công và chạy Jenkinsfile hoàn tất!'
            }
        }
    }
}
