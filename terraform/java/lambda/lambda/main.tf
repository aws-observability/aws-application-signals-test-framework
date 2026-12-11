locals {
  architecture = var.architecture == "x86_64" ? "x64" : "arm64"
}

resource "aws_lambda_layer_version" "sdk_layer" {
  count               = 1
  layer_name          = var.sdk_layer_name
  filename            = "${var.layer_artifacts_directory}/layer.zip"
  compatible_runtimes = ["java11", "java17", "java21", "java25"]
  license_info        = "Apache-2.0"
  source_code_hash    = filebase64sha256("${var.layer_artifacts_directory}/layer.zip")
}

module "hello-lambda-function" {
  source  = "terraform-aws-modules/lambda/aws"
  version = ">= 2.24.0"

  architectures = compact([var.architecture])
  function_name = var.function_name
  handler       = "com.amazon.sampleapp.LambdaHandler::handleRequest"
  runtime       = var.runtime

  create_package         = false
  local_existing_package = "${var.layer_artifacts_directory}/java-function.zip"

  memory_size = 1024
  timeout     = 30

  layers = [aws_lambda_layer_version.sdk_layer[0].arn]

  environment_variables = {
    AWS_LAMBDA_EXEC_WRAPPER                        = "/opt/otel-instrument"
    OTEL_SERVICE_NAME                              = var.function_name
    OTEL_LOGS_EXPORTER                             = "otlp,console"
    OTEL_EXPORTER_OTLP_LOGS_ENDPOINT               = "https://logs.${var.region}.amazonaws.com/v1/logs"
    OTEL_EXPORTER_OTLP_LOGS_HEADERS                = "x-aws-log-group=/aws/lambda/${var.function_name},x-aws-log-stream=otlp-logs"
    OTEL_EXPORTER_OTLP_LOGS_PROTOCOL               = "http/protobuf"
    OTEL_INSTRUMENTATION_LOGBACK_APPENDER_ENABLED  = "true"
    OTEL_INSTRUMENTATION_JAVA_UTIL_LOGGING_ENABLED = "true"
    ADOT_TEST_EXPORT_PATH_ENABLED                  = "true"
  }

  tracing_mode = var.tracing_mode

  # When lambda_role_arn is set, no role is created and the policy_statements below and the
  # policy attachments at the end of this file are skipped. The pre-provisioned role must grant them
  # itself (see the lambda_role_arn description in variables.tf).
  create_role = var.lambda_role_arn == ""
  lambda_role = var.lambda_role_arn

  attach_policy_statements = true
  policy_statements = {
    s3 = {
      effect = "Allow"
      actions = [
        "s3:ListAllMyBuckets",
        "s3:ListBucket"
      ]
      resources = [
        "*"
      ]
    }
  }
}

module "api-gateway" {
  source = "../api-gateway-proxy"

  name                = var.function_name
  function_name       = module.hello-lambda-function.lambda_function_name
  function_invoke_arn = module.hello-lambda-function.lambda_function_invoke_arn
  enable_xray_tracing = var.tracing_mode == "Active"
}

resource "aws_cloudwatch_log_stream" "otlp_logs" {
  name           = "otlp-logs"
  log_group_name = "/aws/lambda/${var.function_name}"
  depends_on     = [module.hello-lambda-function]
}

resource "aws_iam_role_policy_attachment" "hello-lambda-cloudwatch" {
  count      = var.lambda_role_arn == "" ? 1 : 0
  role       = module.hello-lambda-function.lambda_function_name
  policy_arn = "arn:aws:iam::aws:policy/service-role/AWSLambdaBasicExecutionRole"
}

resource "aws_iam_role_policy_attachment" "test_xray" {
  count      = var.lambda_role_arn == "" ? 1 : 0
  role       = module.hello-lambda-function.lambda_function_name
  policy_arn = "arn:aws:iam::aws:policy/AWSXRayDaemonWriteAccess"
}
