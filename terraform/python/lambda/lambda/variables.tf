variable "function_name" {
  type        = string
  description = "Name of sample app function / API gateway"
  default     = "aws-opentelemetry-distro-python"
}

variable "sdk_layer_name" {
  type        = string
  description = "Name of published SDK layer"
  default     = "AWSOpenTelemetryDistroPython"
}

variable "tracing_mode" {
  type        = string
  description = "Lambda function tracing mode"
  default     = "Active"
}

variable "runtime" {
  type        = string
  description = "Python runtime version used for sample Lambda Function"
  default     = "python3.13"
}

variable "architecture" {
  type        = string
  description = "Lambda function architecture, valid values are arm64 or x86_64"
  default     = "x86_64"
}

variable "region" {
  type        = string
  description = "Lambda function running region, default value is us-west-2"
  default     = "us-west-2"
}

variable "layer_artifacts_directory" {
  type        = string
  default     = "./layer_artifacts"
  description = "Lambda layer and function artifacts directory"
}

variable "lite_sdk" {
  type        = bool
  description = "When true, deploy with the lite SDK (fast start) configuration instead of the full SDK"
  default     = false
}

variable "lambda_role_arn" {
  type        = string
  description = "ARN of a pre-provisioned Lambda execution role. When empty, the module creates a role for the function. When set, the role must trust lambda.amazonaws.com and grant what the created role would get: s3:ListAllMyBuckets on *, the AWSLambdaBasicExecutionRole managed policy (CloudWatch Logs) and the AWSXRayDaemonWriteAccess managed policy (X-Ray)."
  default     = ""
}
