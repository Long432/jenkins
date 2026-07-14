pipeline {
    agent any

    tools {
        // Khai báo công cụ Maven (đảm bảo tên này trùng với tên Maven đã cấu hình trong Manage Jenkins -> Tools)
        maven 'Maven3' 
    }

    stages {
        stage('Checkout Code') {
            steps {
                echo 'Đang kéo mã nguồn từ GitHub...'
            }
        }

        stage('Build & Test với Maven') {
            steps {
                echo 'Đang biên dịch ứng dụng Java...'
                // Lệnh chạy Maven biên dịch mã nguồn (nếu bài học của bạn đã có tệp pom.xml)
                // sh 'mvn clean package' 
            }
        }

        stage('Run Application') {
            steps {
                echo '----------------------------------------'
                echo 'Hello Jenkins!'
                echo '----------------------------------------'
            }
        }
    }
}
