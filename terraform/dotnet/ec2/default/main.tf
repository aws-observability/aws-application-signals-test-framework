# ------------------------------------------------------------------------
# Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
#
# Licensed under the Apache License, Version 2.0 (the "License").
# You may not use this file except in compliance with the License.
# A copy of the License is located at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# or in the "license" file accompanying this file. This file is distributed
# on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
# express or implied. See the License for the specific language governing
# permissions and limitations under the License.
# -------------------------------------------------------------------------

terraform {
  required_providers {
    aws = {
      source = "hashicorp/aws"
    }
  }
}

# Define the provider for AWS
provider "aws" {}

resource "aws_default_vpc" "default" {}

resource "tls_private_key" "ssh_key" {
  algorithm = "RSA"
  rsa_bits  = 4096
}

resource "aws_key_pair" "aws_ssh_key" {
  key_name   = "instance_key-${var.test_id}"
  public_key = tls_private_key.ssh_key.public_key_openssh
}

locals {
  ssh_key_name        = aws_key_pair.aws_ssh_key.key_name
  private_key_content = tls_private_key.ssh_key.private_key_pem
  instance_type       = var.cpu_architecture == "arm64" ? "t4g.small" : "t3.small"
  # Directory of the native profiler inside the ADOT distro zip
  profiler_dir = var.cpu_architecture == "arm64" ? "linux-arm64" : "linux-x64"
}

data "aws_ami" "ami" {
  owners      = ["amazon"]
  most_recent = true
  filter {
    name   = "name"
    values = ["al2023-ami-minimal-*-${var.cpu_architecture}"]
  }
  filter {
    name   = "state"
    values = ["available"]
  }
  filter {
    name   = "architecture"
    values = [var.cpu_architecture]
  }
  filter {
    name   = "image-type"
    values = ["machine"]
  }

  filter {
    name   = "root-device-name"
    values = ["/dev/xvda"]
  }

  filter {
    name   = "root-device-type"
    values = ["ebs"]
  }

  filter {
    name   = "virtualization-type"
    values = ["hvm"]
  }
}

resource "aws_instance" "main_service_instance" {
  ami                                  = data.aws_ami.ami.id # Amazon Linux 2 (free tier)
  instance_type                        = local.instance_type
  key_name                             = local.ssh_key_name
  iam_instance_profile                 = "APP_SIGNALS_EC2_TEST_ROLE"
  vpc_security_group_ids               = [aws_default_vpc.default.default_security_group_id]
  associate_public_ip_address          = true
  instance_initiated_shutdown_behavior = "terminate"

  metadata_options {
    http_endpoint = "enabled"
    http_tokens   = "required"
  }

  root_block_device {
    volume_size = 5
  }

  tags = {
    Name = "main-service-${var.test_id}"
  }
}

resource "null_resource" "main_service_setup" {
  connection {
    type        = "ssh"
    user        = var.user
    private_key = local.private_key_content
    host        = aws_instance.main_service_instance.public_ip
  }

  provisioner "remote-exec" {
    inline = [
      <<-EOF
      #!/bin/bash
      set -e

      # Install DotNet and wget
      sudo yum install -y wget unzip
      sudo rpm --import https://packages.microsoft.com/keys/microsoft.asc
      sudo wget -O /etc/yum.repos.d/microsoft-prod.repo https://packages.microsoft.com/config/fedora/37/prod.repo
      if ! sudo dnf install -y dotnet-sdk-${var.language_version}; then
        echo "dnf install failed, falling back to dotnet-install.sh"
        sudo dnf install -y icu
        curl -sSL https://dot.net/v1/dotnet-install.sh | bash /dev/stdin --channel ${var.language_version}
        export PATH="$HOME/.dotnet:$PATH"
      fi

      # Copy in CW Agent configuration
      agent_config='${replace(replace(file("./amazon-cloudwatch-agent.json"), "/\\s+/", ""), "$REGION", var.aws_region)}'
      echo $agent_config > amazon-cloudwatch-agent.json

      # Get and run CW agent rpm
      ${var.get_cw_agent_rpm_command}
      sudo rpm -U ./cw-agent.rpm
      sudo /opt/aws/amazon-cloudwatch-agent/bin/amazon-cloudwatch-agent-ctl -a fetch-config -m ec2 -s -c file:./amazon-cloudwatch-agent.json

      # Get ADOT distro and unzip it
      ${var.get_adot_distro_command}

      # Get and run the sample application with configuration
      aws s3 cp ${var.sample_app_zip} ./dotnet-sample-app.zip
      unzip -o dotnet-sample-app.zip

      # Get Absolute Path
      current_dir=$(pwd)
      echo $current_dir

      # Export environment variables for instrumentation
      cd ./asp_frontend_service
      dotnet build
      export CORECLR_ENABLE_PROFILING=1
      export CORECLR_PROFILER={918728DD-259F-4A6A-AC2B-B85E1B658318}
      export CORECLR_PROFILER_PATH=$current_dir/dotnet-distro/${local.profiler_dir}/OpenTelemetry.AutoInstrumentation.Native.so
      export DOTNET_ADDITIONAL_DEPS=$current_dir/dotnet-distro/AdditionalDeps
      export DOTNET_SHARED_STORE=$current_dir/dotnet-distro/store
      export DOTNET_STARTUP_HOOKS=$current_dir/dotnet-distro/net/OpenTelemetry.AutoInstrumentation.StartupHook.dll
      export OTEL_DOTNET_AUTO_HOME=$current_dir/dotnet-distro
      export OTEL_DOTNET_AUTO_PLUGINS="AWS.Distro.OpenTelemetry.AutoInstrumentation.Plugin, AWS.Distro.OpenTelemetry.AutoInstrumentation"
      export OTEL_EXPORTER_OTLP_PROTOCOL=http/protobuf
      export OTEL_EXPORTER_OTLP_ENDPOINT=http://127.0.0.1:4316
      export OTEL_AWS_APPLICATION_SIGNALS_EXPORTER_ENDPOINT=http://127.0.0.1:4316/v1/metrics
      export OTEL_METRICS_EXPORTER=otlp
      export OTEL_EXPORTER_OTLP_METRICS_ENDPOINT=http://127.0.0.1:4318/v1/metrics
      export OTEL_DOTNET_AUTO_METRICS_ADDITIONAL_SOURCES=myMeterSource
      # CloudWatch drops EMF metrics with more than 30 dimensions. The 5 os.* attributes from this detector push the agent_based metrics to 31.
      export OTEL_DOTNET_AUTO_OPERATINGSYSTEM_RESOURCE_DETECTOR_ENABLED=false
      # Keep the agent_based dimensions the same across ADOT releases: v1.15.0 emits container.id on EC2 and no
      # host.image.id; v1.16.0 emits host.image.id and no container.id.
      export OTEL_DOTNET_AUTO_CONTAINER_RESOURCE_DETECTOR_ENABLED=false
      export SERVICE_NAME="dotnet-sample-application-${var.test_id}"
      export DEPLOYMENT_ENVIRONMENT_NAME="ec2:default"
      export OTEL_RESOURCE_ATTRIBUTES="service.name=$${SERVICE_NAME},deployment.environment.name=$${DEPLOYMENT_ENVIRONMENT_NAME},host.image.id=${data.aws_ami.ami.id}"
      export OTEL_AWS_APPLICATION_SIGNALS_ENABLED=true
      export OTEL_AWS_APPLICATION_SIGNALS_RUNTIME_ENABLED=false
      export OTEL_TRACES_SAMPLER=always_on
      export ASPNETCORE_URLS=http://0.0.0.0:8080
      nohup dotnet bin/Debug/netcoreapp${var.language_version}/asp_frontend_service.dll &

      # The application needs time to come up and reach a steady state, this should not take longer than 30 seconds
      sleep 30

      # Check if the application is up. If it is not up, then exit 1.
      attempt_counter=0
      max_attempts=30
      until $(curl --output /dev/null --silent --fail $(echo "http://localhost:8080" | tr -d '"')); do
        if [ $attempt_counter -eq $max_attempts ];then
          echo "Failed to connect to endpoint. Will attempt to redeploy sample app."
          deployment_failed=1
          break
        fi
        echo "Attempting to connect to the main endpoint. Tried $attempt_counter out of $max_attempts"
        attempt_counter=$(($attempt_counter+1))
        sleep 10
      done

      EOF
    ]
  }

  depends_on = [aws_instance.main_service_instance]
}

resource "aws_instance" "remote_service_instance" {
  ami                                  = data.aws_ami.ami.id # Amazon Linux 2 (free tier)
  instance_type                        = local.instance_type
  key_name                             = local.ssh_key_name
  iam_instance_profile                 = "APP_SIGNALS_EC2_TEST_ROLE"
  vpc_security_group_ids               = [aws_default_vpc.default.default_security_group_id]
  associate_public_ip_address          = true
  instance_initiated_shutdown_behavior = "terminate"

  metadata_options {
    http_endpoint = "enabled"
    http_tokens   = "required"
  }

  root_block_device {
    volume_size = 5
  }

  tags = {
    Name = "remote-service-${var.test_id}"
  }
}

resource "null_resource" "remote_service_setup" {
  connection {
    type        = "ssh"
    user        = var.user
    private_key = local.private_key_content
    host        = aws_instance.remote_service_instance.public_ip
  }

  provisioner "remote-exec" {
    inline = [
      <<-EOF
      #!/bin/bash
      set -e

      # Install DotNet and wget
      sudo yum install -y wget unzip
      sudo rpm --import https://packages.microsoft.com/keys/microsoft.asc
      sudo wget -O /etc/yum.repos.d/microsoft-prod.repo https://packages.microsoft.com/config/fedora/37/prod.repo
      if ! sudo dnf install -y dotnet-sdk-${var.language_version}; then
        echo "dnf install failed, falling back to dotnet-install.sh"
        sudo dnf install -y icu
        curl -sSL https://dot.net/v1/dotnet-install.sh | bash /dev/stdin --channel ${var.language_version}
        export PATH="$HOME/.dotnet:$PATH"
      fi

      # Copy in CW Agent configuration
      agent_config='${replace(replace(file("./amazon-cloudwatch-agent.json"), "/\\s+/", ""), "$REGION", var.aws_region)}'
      echo $agent_config > amazon-cloudwatch-agent.json

      # Get and run CW agent rpm
      ${var.get_cw_agent_rpm_command}
      sudo rpm -U ./cw-agent.rpm
      sudo /opt/aws/amazon-cloudwatch-agent/bin/amazon-cloudwatch-agent-ctl -a fetch-config -m ec2 -s -c file:./amazon-cloudwatch-agent.json

      # Get ADOT distro and unzip it
      ${var.get_adot_distro_command}

      # Get and run the sample application with configuration
      aws s3 cp ${var.sample_app_zip} ./dotnet-sample-app.zip
      unzip -o dotnet-sample-app.zip

      # Get Absolute Path
      current_dir=$(pwd)
      echo $current_dir

      # Export environment variables for instrumentation
      cd ./asp_remote_service
      dotnet build
      export CORECLR_ENABLE_PROFILING=1
      export CORECLR_PROFILER={918728DD-259F-4A6A-AC2B-B85E1B658318}
      export CORECLR_PROFILER_PATH=$current_dir/dotnet-distro/${local.profiler_dir}/OpenTelemetry.AutoInstrumentation.Native.so
      export DOTNET_ADDITIONAL_DEPS=$current_dir/dotnet-distro/AdditionalDeps
      export DOTNET_SHARED_STORE=$current_dir/dotnet-distro/store
      export DOTNET_STARTUP_HOOKS=$current_dir/dotnet-distro/net/OpenTelemetry.AutoInstrumentation.StartupHook.dll
      export OTEL_DOTNET_AUTO_HOME=$current_dir/dotnet-distro
      export OTEL_DOTNET_AUTO_PLUGINS="AWS.Distro.OpenTelemetry.AutoInstrumentation.Plugin, AWS.Distro.OpenTelemetry.AutoInstrumentation"
      export OTEL_EXPORTER_OTLP_PROTOCOL=http/protobuf
      export OTEL_EXPORTER_OTLP_ENDPOINT=http://127.0.0.1:4316
      export OTEL_AWS_APPLICATION_SIGNALS_EXPORTER_ENDPOINT=http://127.0.0.1:4316/v1/metrics
      export OTEL_RESOURCE_ATTRIBUTES=service.name=dotnet-sample-remote-application-${var.test_id}
      export OTEL_METRICS_EXPORTER=none
      export OTEL_AWS_APPLICATION_SIGNALS_ENABLED=true
      export OTEL_AWS_APPLICATION_SIGNALS_RUNTIME_ENABLED=false
      export OTEL_TRACES_SAMPLER=always_on
      export ASPNETCORE_URLS=http://0.0.0.0:8081
      nohup dotnet bin/Debug/netcoreapp${var.language_version}/asp_remote_service.dll &

      # The application needs time to come up and reach a steady state, this should not take longer than 30 seconds
      sleep 30

      # Check if the application is up. If it is not up, then exit 1.
      attempt_counter=0
      max_attempts=30
      until $(curl --output /dev/null --silent --fail $(echo "http://localhost:8081" | tr -d '"')); do
        if [ $attempt_counter -eq $max_attempts ];then
          echo "Failed to connect to endpoint. Will attempt to redeploy sample app."
          deployment_failed=1
          break
        fi
        echo "Attempting to connect to the remote endpoint. Tried $attempt_counter out of $max_attempts"
        attempt_counter=$(($attempt_counter+1))
        sleep 10
      done

      EOF
    ]
  }

  depends_on = [aws_instance.remote_service_instance]
}

resource "null_resource" "traffic_generator_setup" {
  connection {
    type        = "ssh"
    user        = var.user
    private_key = local.private_key_content
    host        = aws_instance.main_service_instance.public_ip
  }

  provisioner "remote-exec" {
    inline = [
      <<-EOF
        set -e

        sudo yum install nodejs aws-cli unzip tmux -y

        # Bring in the traffic generator files to EC2 Instance
        aws s3 cp s3://aws-appsignals-sample-app-prod-${var.aws_region}/traffic-generator.zip ./traffic-generator.zip
        unzip ./traffic-generator.zip -d ./

        # Install the traffic generator dependencies
        npm install

        tmux new -s traffic-generator -d
        tmux send-keys -t traffic-generator "export MAIN_ENDPOINT=\"localhost:8080\"" C-m
        tmux send-keys -t traffic-generator "export REMOTE_ENDPOINT=\"${aws_instance.remote_service_instance.private_ip}\"" C-m
        tmux send-keys -t traffic-generator "export ID=\"${var.test_id}\"" C-m
        tmux send-keys -t traffic-generator "npm start" C-m

      EOF
    ]
  }

  depends_on = [null_resource.main_service_setup, null_resource.remote_service_setup]
}
