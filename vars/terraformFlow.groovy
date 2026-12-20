def call(Map config = [:]) {

    def terraformDir = config.terraformDir ?: '.'

    stage('Terraform Init') {
        dir(terraformDir) {
            sh 'terraform init'
        }
    }

    stage('Terraform Format') {
        dir(terraformDir) {
            sh 'terraform fmt -check'
        }
    }

    stage('Terraform Validate') {
        dir(terraformDir) {
            sh 'terraform validate'
        }
    }

    stage('Terraform Plan') {
        dir(terraformDir) {
            sh 'terraform plan'
        }
    }

    stage('Terraform Apply') {
        dir(terraformDir) {
            sh 'terraform apply -auto-approve'
        }
    }
}
