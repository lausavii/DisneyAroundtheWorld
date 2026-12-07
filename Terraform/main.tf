terraform {
  required_providers {
    local = {
      source  = "hashicorp/local"
      version = "~> 2.5"
    }
  }
}

provider "local" {}

resource "local_file" "disney_app_config" {
  filename = "${path.module}/disney-app-config.txt"

    content = <<-EOT
      Application: Disney Around the World
      Framework: Spring Boot
      Server Port: 8081
      Environment: Local Development
      Managed By: Terraform
      Application Version: 2.0
      Feature: Explore Disney Parks Worldwide
    EOT
}
