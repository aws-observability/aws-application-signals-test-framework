locals {
  architecture = var.architecture == "x86_64" ? "amd64" : "arm64"
}
resource "aws_lambda_layer_version" "sdk_layer" {
  count               = 1
  layer_name          = var.sdk_layer_name
  filename            = "${var.layer_artifacts_directory}/layer.zip"
  compatible_runtimes = ["python3.10", "python3.11", "python3.12", "python3.13", "python3.14", "python3.15"]
  license_info        = "Apache-2.0"
  source_code_hash    = filebase64sha256("${var.layer_artifacts_directory}/layer.zip")
  #   filename = "${var.kube_directory_path}/config"
}

module "hello-lambda-function" {
  source  = "terraform-aws-modules/lambda/aws"
  version = ">= 2.24.0"

  architectures = compact([var.architecture])
  function_name = var.function_name
  handler       = "lambda_function.lambda_handler"
  runtime       = var.runtime

  create_package         = false
  local_existing_package = "${var.layer_artifacts_directory}/pyfunction.zip"

  memory_size = 512
  timeout     = 30

  layers = [aws_lambda_layer_version.sdk_layer[0].arn]

  environment_variables = var.lite_sdk ? {
    AWS_LAMBDA_EXEC_WRAPPER              = "/opt/otel-instrument"
    OTEL_AWS_LAMBDA_FAST_START           = "true"
    OTEL_METRICS_EXPORTER                = "none"
    OTEL_LOGS_EXPORTER                   = "none"
    OTEL_AWS_APPLICATION_SIGNALS_ENABLED = "true"
    } : {
    AWS_LAMBDA_EXEC_WRAPPER                          = "/opt/otel-instrument"
    OTEL_LOGS_EXPORTER                               = "otlp,console"
    OTEL_EXPORTER_OTLP_LOGS_ENDPOINT                 = "https://logs.${var.region}.amazonaws.com/v1/logs"
    OTEL_EXPORTER_OTLP_LOGS_HEADERS                  = "x-aws-log-group=/aws/lambda/${var.function_name},x-aws-log-stream=otlp-logs"
    OTEL_PYTHON_LOGGING_AUTO_INSTRUMENTATION_ENABLED = "true"
    OTEL_PYTHON_DISABLED_INSTRUMENTATIONS            = "none"
    OTEL_PYTHON_LOG_LEVEL                            = "info"
    ADOT_TEST_EXPORT_PATH_ENABLED                    = "true"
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
        "s3:ListAllMyBuckets"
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
  count          = var.lite_sdk ? 0 : 1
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

