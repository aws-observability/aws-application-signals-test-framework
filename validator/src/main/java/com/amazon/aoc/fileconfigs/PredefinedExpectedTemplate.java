/*
 * Copyright Amazon.com, Inc. or its affiliates.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 *  http://aws.amazon.com/apache2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

package com.amazon.aoc.fileconfigs;

import java.net.URL;

/**
 * PredefinedExpectedTemplate includes all the built-in expected data templates,
 * which are under resources/expected-data-templates.
 */
public enum PredefinedExpectedTemplate implements FileConfig {
  /** JAVA EKS Test Case Validations */
  JAVA_EKS_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/eks/outgoing-http-call-log.mustache"),
  JAVA_EKS_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/java/eks/outgoing-http-call-metric.mustache"),
  JAVA_EKS_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/java/eks/outgoing-http-call-trace.mustache"),

  JAVA_EKS_AWS_SDK_CALL_LOG("/expected-data-template/java/eks/aws-sdk-call-log.mustache"),
  JAVA_EKS_AWS_SDK_CALL_METRIC("/expected-data-template/java/eks/aws-sdk-call-metric.mustache"),
  JAVA_EKS_AWS_SDK_CALL_TRACE("/expected-data-template/java/eks/aws-sdk-call-trace.mustache"),

  JAVA_EKS_REMOTE_SERVICE_LOG("/expected-data-template/java/eks/remote-service-log.mustache"),
  JAVA_EKS_REMOTE_SERVICE_METRIC("/expected-data-template/java/eks/remote-service-metric.mustache"),
  JAVA_EKS_REMOTE_SERVICE_TRACE("/expected-data-template/java/eks/remote-service-trace.mustache"),

  JAVA_EKS_CLIENT_CALL_LOG("/expected-data-template/java/eks/client-call-log.mustache"),
  JAVA_EKS_CLIENT_CALL_METRIC("/expected-data-template/java/eks/client-call-metric.mustache"),
  JAVA_EKS_CLIENT_CALL_TRACE("/expected-data-template/java/eks/client-call-trace.mustache"),

  JAVA_EKS_RDS_MYSQL_LOG("/expected-data-template/java/eks/rds-mysql-log.mustache"),
  JAVA_EKS_RDS_MYSQL_METRIC("/expected-data-template/java/eks/rds-mysql-metric.mustache"),
  JAVA_EKS_RDS_MYSQL_TRACE("/expected-data-template/java/eks/rds-mysql-trace.mustache"),

  /** JAVA EKS Test Case Validations */
  JAVA_EKS_OTLP_OCB_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/eks-otlp-ocb/outgoing-http-call-log.mustache"),
  JAVA_EKS_OTLP_OCB_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/java/eks-otlp-ocb/outgoing-http-call-metric.mustache"),
  JAVA_EKS_OTLP_OCB_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/java/eks-otlp-ocb/outgoing-http-call-trace.mustache"),

  JAVA_EKS_OTLP_OCB_AWS_SDK_CALL_LOG("/expected-data-template/java/eks-otlp-ocb/aws-sdk-call-log.mustache"),
  JAVA_EKS_OTLP_OCB_AWS_SDK_CALL_METRIC("/expected-data-template/java/eks-otlp-ocb/aws-sdk-call-metric.mustache"),
  JAVA_EKS_OTLP_OCB_AWS_SDK_CALL_TRACE("/expected-data-template/java/eks-otlp-ocb/aws-sdk-call-trace.mustache"),

  JAVA_EKS_OTLP_OCB_REMOTE_SERVICE_LOG("/expected-data-template/java/eks-otlp-ocb/remote-service-log.mustache"),
  JAVA_EKS_OTLP_OCB_REMOTE_SERVICE_METRIC("/expected-data-template/java/eks-otlp-ocb/remote-service-metric.mustache"),
  JAVA_EKS_OTLP_OCB_REMOTE_SERVICE_TRACE("/expected-data-template/java/eks-otlp-ocb/remote-service-trace.mustache"),

  JAVA_EKS_OTLP_OCB_CLIENT_CALL_LOG("/expected-data-template/java/eks-otlp-ocb/client-call-log.mustache"),
  JAVA_EKS_OTLP_OCB_CLIENT_CALL_METRIC("/expected-data-template/java/eks-otlp-ocb/client-call-metric.mustache"),
  JAVA_EKS_OTLP_OCB_CLIENT_CALL_TRACE("/expected-data-template/java/eks-otlp-ocb/client-call-trace.mustache"),

  /** Java EC2 Dynamic Instrumentation Test Case Validations */
  JAVA_EC2_ADOT_DI_SNAPSHOT_LINE_BREAKPOINT(
      "/expected-data-template/java/ec2/adot-di/di-snapshot-line-breakpoint.mustache"),
  JAVA_EC2_ADOT_DI_SNAPSHOT_METHOD_PROBE(
      "/expected-data-template/java/ec2/adot-di/di-snapshot-method-probe.mustache"),
  JAVA_EC2_ADOT_DI_SNAPSHOT_METHOD_BREAKPOINT(
      "/expected-data-template/java/ec2/adot-di/di-snapshot-method-breakpoint.mustache"),
  JAVA_EC2_ADOT_DI_SNAPSHOT_METHOD_PROBE_EXCEPTION(
      "/expected-data-template/java/ec2/adot-di/di-snapshot-method-probe-exception.mustache"),

  /** Java EC2 Default Test Case Validations */
  JAVA_EC2_DEFAULT_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/ec2/default/outgoing-http-call-log.mustache"),
  JAVA_EC2_DEFAULT_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/java/ec2/default/outgoing-http-call-metric.mustache"),
  JAVA_EC2_DEFAULT_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/java/ec2/default/outgoing-http-call-trace.mustache"),

  JAVA_EC2_DEFAULT_AWS_SDK_CALL_LOG("/expected-data-template/java/ec2/default/aws-sdk-call-log.mustache"),
  JAVA_EC2_DEFAULT_AWS_SDK_CALL_METRIC("/expected-data-template/java/ec2/default/aws-sdk-call-metric.mustache"),
  JAVA_EC2_DEFAULT_AWS_SDK_CALL_TRACE("/expected-data-template/java/ec2/default/aws-sdk-call-trace.mustache"),

    /** Java EC2 Default Custom Metrics Test Case Validations */
  JAVA_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC_V11_23("/expected-data-template/java/ec2/default/aws-otel-custom-metrics-v11-23.mustache"),
  JAVA_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC_V8("/expected-data-template/java/ec2/default/aws-otel-custom-metrics-v8.mustache"),
  JAVA_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC_V25("/expected-data-template/java/ec2/default/aws-otel-custom-metrics-v25.mustache"),

  JAVA_EC2_DEFAULT_REMOTE_SERVICE_LOG("/expected-data-template/java/ec2/default/remote-service-log.mustache"),
  JAVA_EC2_DEFAULT_REMOTE_SERVICE_METRIC("/expected-data-template/java/ec2/default/remote-service-metric.mustache"),
  JAVA_EC2_DEFAULT_REMOTE_SERVICE_TRACE("/expected-data-template/java/ec2/default/remote-service-trace.mustache"),

  JAVA_EC2_DEFAULT_CLIENT_CALL_LOG("/expected-data-template/java/ec2/default/client-call-log.mustache"),
  JAVA_EC2_DEFAULT_CLIENT_CALL_METRIC("/expected-data-template/java/ec2/default/client-call-metric.mustache"),
  JAVA_EC2_DEFAULT_CLIENT_CALL_TRACE("/expected-data-template/java/ec2/default/client-call-trace.mustache"),

  /** Java EC2 Service Events Test Case Validations */
  JAVA_EC2_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/java/ec2/service-events/deployment-event.mustache"),
  JAVA_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/java/ec2/service-events/incident-snapshot.mustache"),
  JAVA_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/java/ec2/service-events/incident-snapshot-latency.mustache"),
  JAVA_EC2_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/java/ec2/service-events/endpoint-error-metric.mustache"),
  JAVA_EC2_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/java/ec2/service-events/function-call-metric.mustache"),

  /** Java EC2 Profiler Test Case Validations (CloudWatch Profiles) */
  JAVA_EC2_PROFILER_WALL_PROFILE("/expected-data-template/java/ec2/profiler/wall-profile.mustache"),
  JAVA_EC2_PROFILER_OPERATION_LABEL(
      "/expected-data-template/java/ec2/profiler/operation-label.mustache"),
  JAVA_EC2_PROFILER_THREAD_STATE_LABEL(
      "/expected-data-template/java/ec2/profiler/thread-state-label.mustache"),
  JAVA_EC2_PROFILER_APP_STACK_FRAMES(
      "/expected-data-template/java/ec2/profiler/app-stack-frames.mustache"),
  JAVA_EC2_PROFILER_APP_CONTROLLER_FRAMES(
      "/expected-data-template/java/ec2/profiler/app-controller-frames.mustache"),
  JAVA_EC2_PROFILER_OPERATION_ATTRIBUTION(
      "/expected-data-template/java/ec2/profiler/operation-attribution.mustache"),
  JAVA_EC2_PROFILER_TRACE_CORRELATION(
      "/expected-data-template/java/ec2/profiler/trace-correlation.mustache"),
  JAVA_EC2_PROFILER_ALLOC_SPACE_PROFILE(
      "/expected-data-template/java/ec2/profiler/alloc-space-profile.mustache"),
  JAVA_EC2_PROFILER_ALLOC_OBJECTS_PROFILE(
      "/expected-data-template/java/ec2/profiler/alloc-objects-profile.mustache"),
  JAVA_EC2_PROFILER_ROTATION_WINDOWS(
      "/expected-data-template/java/ec2/profiler/rotation-windows.mustache"),
  JAVA_EC2_PROFILER_CPU_PROFILE("/expected-data-template/java/ec2/profiler/cpu-profile.mustache"),
  JAVA_EC2_PROFILER_CPU_OPERATION_LABEL(
      "/expected-data-template/java/ec2/profiler/cpu-operation-label.mustache"),
  JAVA_EC2_PROFILER_CPU_NO_THREAD_STATE(
      "/expected-data-template/java/ec2/profiler/cpu-no-thread-state.mustache"),
  JAVA_EC2_PROFILER_UNSAMPLED_OPERATION_LABEL(
      "/expected-data-template/java/ec2/profiler/unsampled-operation-label.mustache"),
  JAVA_EC2_PROFILER_IDENTITY("/expected-data-template/java/ec2/profiler/identity.mustache"),
  JAVA_EC2_PROFILER_CPU_IDENTITY("/expected-data-template/java/ec2/profiler/cpu-identity.mustache"),
  JAVA_EC2_PROFILER_UNSAMPLED_IDENTITY(
      "/expected-data-template/java/ec2/profiler/unsampled-identity.mustache"),
  JAVA_EC2_PROFILER_UNSAMPLED_NO_TRACE_LINK(
      "/expected-data-template/java/ec2/profiler/unsampled-no-trace-link.mustache"),
  JAVA_EC2_PROFILER_NONE_WALL_PROFILE(
      "/expected-data-template/java/ec2/profiler/none-wall-profile.mustache"),
  JAVA_EC2_PROFILER_NONE_OPERATION_ATTRIBUTION(
      "/expected-data-template/java/ec2/profiler/none-operation-attribution.mustache"),
  JAVA_EC2_PROFILER_THREAD_COUNT("/expected-data-template/java/ec2/profiler/thread-count.mustache"),
  JAVA_EC2_PROFILER_HOTSPOTS("/expected-data-template/java/ec2/profiler/hotspots.mustache"),
  JAVA_EC2_PROFILER_CPU_HOTSPOTS("/expected-data-template/java/ec2/profiler/cpu-hotspots.mustache"),
  JAVA_EC2_PROFILER_DATA_INTEGRITY(
      "/expected-data-template/java/ec2/profiler/data-integrity.mustache"),
  JAVA_EC2_PROFILER_CPU_DATA_INTEGRITY(
      "/expected-data-template/java/ec2/profiler/cpu-data-integrity.mustache"),
  JAVA_EC2_PROFILER_UNSAMPLED_DATA_INTEGRITY(
      "/expected-data-template/java/ec2/profiler/unsampled-data-integrity.mustache"),
  JAVA_EC2_PROFILER_NONE_DATA_INTEGRITY(
      "/expected-data-template/java/ec2/profiler/none-data-integrity.mustache"),

  /** Java EKS Service Events Test Case Validations */
  JAVA_EKS_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/java/eks/service-events/deployment-event.mustache"),
  JAVA_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/java/eks/service-events/incident-snapshot.mustache"),
  JAVA_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/java/eks/service-events/incident-snapshot-latency.mustache"),
  JAVA_EKS_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/java/eks/service-events/endpoint-error-metric.mustache"),
  JAVA_EKS_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/java/eks/service-events/function-call-metric.mustache"),

  /** Java EC2 ASG Test Case Validations */
  JAVA_EC2_ASG_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/ec2/asg/outgoing-http-call-log.mustache"),
  JAVA_EC2_ASG_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/java/ec2/asg/outgoing-http-call-metric.mustache"),
  JAVA_EC2_ASG_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/java/ec2/asg/outgoing-http-call-trace.mustache"),

  JAVA_EC2_ASG_AWS_SDK_CALL_LOG("/expected-data-template/java/ec2/asg/aws-sdk-call-log.mustache"),
  JAVA_EC2_ASG_AWS_SDK_CALL_METRIC("/expected-data-template/java/ec2/asg/aws-sdk-call-metric.mustache"),
  JAVA_EC2_ASG_AWS_SDK_CALL_TRACE("/expected-data-template/java/ec2/asg/aws-sdk-call-trace.mustache"),

  JAVA_EC2_ASG_REMOTE_SERVICE_LOG("/expected-data-template/java/ec2/asg/remote-service-log.mustache"),
  JAVA_EC2_ASG_REMOTE_SERVICE_METRIC("/expected-data-template/java/ec2/asg/remote-service-metric.mustache"),
  JAVA_EC2_ASG_REMOTE_SERVICE_TRACE("/expected-data-template/java/ec2/asg/remote-service-trace.mustache"),

  JAVA_EC2_ASG_CLIENT_CALL_LOG("/expected-data-template/java/ec2/asg/client-call-log.mustache"),
  JAVA_EC2_ASG_CLIENT_CALL_METRIC("/expected-data-template/java/ec2/asg/client-call-metric.mustache"),
  JAVA_EC2_ASG_CLIENT_CALL_TRACE("/expected-data-template/java/ec2/asg/client-call-trace.mustache"),

  /** Java EC2 Ubuntu Test Case Validations */
  JAVA_EC2_UBUNTU_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/ec2/ubuntu/outgoing-http-call-log.mustache"),
  JAVA_EC2_UBUNTU_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/java/ec2/ubuntu/outgoing-http-call-metric.mustache"),
  JAVA_EC2_UBUNTU_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/java/ec2/ubuntu/outgoing-http-call-trace.mustache"),

  JAVA_EC2_UBUNTU_AWS_SDK_CALL_LOG("/expected-data-template/java/ec2/ubuntu/aws-sdk-call-log.mustache"),
  JAVA_EC2_UBUNTU_AWS_SDK_CALL_METRIC("/expected-data-template/java/ec2/ubuntu/aws-sdk-call-metric.mustache"),
  JAVA_EC2_UBUNTU_AWS_SDK_CALL_TRACE("/expected-data-template/java/ec2/ubuntu/aws-sdk-call-trace.mustache"),

  JAVA_EC2_UBUNTU_REMOTE_SERVICE_LOG("/expected-data-template/java/ec2/ubuntu/remote-service-log.mustache"),
  JAVA_EC2_UBUNTU_REMOTE_SERVICE_METRIC("/expected-data-template/java/ec2/ubuntu/remote-service-metric.mustache"),
  JAVA_EC2_UBUNTU_REMOTE_SERVICE_TRACE("/expected-data-template/java/ec2/ubuntu/remote-service-trace.mustache"),

  JAVA_EC2_UBUNTU_CLIENT_CALL_LOG("/expected-data-template/java/ec2/ubuntu/client-call-log.mustache"),
  JAVA_EC2_UBUNTU_CLIENT_CALL_METRIC("/expected-data-template/java/ec2/ubuntu/client-call-metric.mustache"),
  JAVA_EC2_UBUNTU_CLIENT_CALL_TRACE("/expected-data-template/java/ec2/ubuntu/client-call-trace.mustache"),

  /** Java EC2 ADOT SigV4 (ADOT Stand-Alone) Test Case Validations */
  JAVA_EC2_ADOT_SIGV4_OTLP_METRIC(
      "/expected-data-template/java/ec2/adot-aws-otlp/custom-otlp-metric.mustache"),
  JAVA_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/ec2/adot-aws-otlp/outgoing-http-call-log.mustache"),
  JAVA_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/java/ec2/adot-aws-otlp/outgoing-http-call-metric.mustache"),
  JAVA_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/java/ec2/adot-aws-otlp/outgoing-http-call-trace.mustache"),

  JAVA_EC2_ADOT_SIGV4_AWS_SDK_CALL_LOG("/expected-data-template/java/ec2/adot-aws-otlp/aws-sdk-call-log.mustache"),
  JAVA_EC2_ADOT_SIGV4_AWS_SDK_CALL_METRIC("/expected-data-template/java/ec2/adot-aws-otlp/aws-sdk-call-metric.mustache"),
  JAVA_EC2_ADOT_SIGV4_AWS_SDK_CALL_TRACE("/expected-data-template/java/ec2/adot-aws-otlp/aws-sdk-call-trace.mustache"),

  JAVA_EC2_ADOT_SIGV4_REMOTE_SERVICE_LOG("/expected-data-template/java/ec2/adot-aws-otlp/remote-service-log.mustache"),
  JAVA_EC2_ADOT_SIGV4_REMOTE_SERVICE_METRIC("/expected-data-template/java/ec2/adot-aws-otlp/remote-service-metric.mustache"),
  JAVA_EC2_ADOT_SIGV4_REMOTE_SERVICE_TRACE("/expected-data-template/java/ec2/adot-aws-otlp/remote-service-trace.mustache"),

  JAVA_EC2_ADOT_SIGV4_CLIENT_CALL_LOG("/expected-data-template/java/ec2/adot-aws-otlp/client-call-log.mustache"),
  JAVA_EC2_ADOT_SIGV4_CLIENT_CALL_METRIC("/expected-data-template/java/ec2/adot-aws-otlp/client-call-metric.mustache"),
  JAVA_EC2_ADOT_SIGV4_CLIENT_CALL_TRACE("/expected-data-template/java/ec2/adot-aws-otlp/client-call-trace.mustache"),

  /** Java EC2 ADOT SigV4 Log Exporter Test Case Validation */
  JAVA_EC2_ADOT_SIGV4_OTLP_LOG("/expected-data-template/java/ec2/adot-aws-otlp/custom-otlp-log.mustache"),

  /** Java EC2 X-Ray Adaptive Sampling Test Case Validation */
  JAVA_EC2_ADAPTIVE_SAMPLING_FULL_TRACE("/expected-data-template/java/ec2/adaptive-sampling/full-trace.mustache"),
  JAVA_EC2_ADAPTIVE_SAMPLING_PARTIAL_TRACE("/expected-data-template/java/ec2/adaptive-sampling/partial-trace.mustache"),

  /** Java EC2 K8s Test Case Validations */
  JAVA_K8S_OUTGOING_HTTP_CALL_LOG("/expected-data-template/java/k8s/outgoing-http-call-log.mustache"),
  JAVA_K8S_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/java/k8s/outgoing-http-call-metric.mustache"),
  JAVA_K8S_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/java/k8s/outgoing-http-call-trace.mustache"),

  JAVA_K8S_AWS_SDK_CALL_LOG("/expected-data-template/java/k8s/aws-sdk-call-log.mustache"),
  JAVA_K8S_AWS_SDK_CALL_METRIC("/expected-data-template/java/k8s/aws-sdk-call-metric.mustache"),
  JAVA_K8S_AWS_SDK_CALL_TRACE("/expected-data-template/java/k8s/aws-sdk-call-trace.mustache"),

  JAVA_K8S_REMOTE_SERVICE_LOG("/expected-data-template/java/k8s/remote-service-log.mustache"),
  JAVA_K8S_REMOTE_SERVICE_METRIC("/expected-data-template/java/k8s/remote-service-metric.mustache"),
  JAVA_K8S_REMOTE_SERVICE_TRACE("/expected-data-template/java/k8s/remote-service-trace.mustache"),

  JAVA_K8S_CLIENT_CALL_LOG("/expected-data-template/java/k8s/client-call-log.mustache"),
  JAVA_K8S_CLIENT_CALL_METRIC("/expected-data-template/java/k8s/client-call-metric.mustache"),
  JAVA_K8S_CLIENT_CALL_TRACE("/expected-data-template/java/k8s/client-call-trace.mustache"),

  /** Java ECS Test Case Validations */
  JAVA_ECS_HC_CALL_LOG("/expected-data-template/java/ecs/hc-log.mustache"),
  JAVA_ECS_HC_CALL_METRIC("/expected-data-template/java/ecs/hc-metric.mustache"),
  JAVA_ECS_HC_CALL_TRACE("/expected-data-template/java/ecs/hc-trace.mustache"),

  /** Metric Limiter Test Case Validations */
  JAVA_METRIC_LIMITER_METRIC("/expected-data-template/java/metric_limiter/metric-limiter-metric.mustache"),

  JAVA_RUNTIME_METRIC_LOG("/expected-data-template/java/runtime/runtime-log.mustache"),
  JAVA_RUNTIME_METRIC("/expected-data-template/java/runtime/runtime-metric.mustache"),

  /** Python EKS Test Case Validations */
  PYTHON_EKS_OUTGOING_HTTP_CALL_LOG("/expected-data-template/python/eks/outgoing-http-call-log.mustache"),
  PYTHON_EKS_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/python/eks/outgoing-http-call-metric.mustache"),
  PYTHON_EKS_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/python/eks/outgoing-http-call-trace.mustache"),

  PYTHON_EKS_AWS_SDK_CALL_LOG("/expected-data-template/python/eks/aws-sdk-call-log.mustache"),
  PYTHON_EKS_AWS_SDK_CALL_METRIC("/expected-data-template/python/eks/aws-sdk-call-metric.mustache"),
  PYTHON_EKS_AWS_SDK_CALL_TRACE("/expected-data-template/python/eks/aws-sdk-call-trace.mustache"),

  PYTHON_EKS_REMOTE_SERVICE_LOG("/expected-data-template/python/eks/remote-service-log.mustache"),
  PYTHON_EKS_REMOTE_SERVICE_METRIC("/expected-data-template/python/eks/remote-service-metric.mustache"),
  PYTHON_EKS_REMOTE_SERVICE_TRACE("/expected-data-template/python/eks/remote-service-trace.mustache"),

  PYTHON_EKS_CLIENT_CALL_LOG("/expected-data-template/python/eks/client-call-log.mustache"),
  PYTHON_EKS_CLIENT_CALL_METRIC("/expected-data-template/python/eks/client-call-metric.mustache"),
  PYTHON_EKS_CLIENT_CALL_TRACE("/expected-data-template/python/eks/client-call-trace.mustache"),

  PYTHON_EKS_RDS_MYSQL_LOG("/expected-data-template/python/eks/rds-mysql-log.mustache"),
  PYTHON_EKS_RDS_MYSQL_METRIC("/expected-data-template/python/eks/rds-mysql-metric.mustache"),
  PYTHON_EKS_RDS_MYSQL_TRACE("/expected-data-template/python/eks/rds-mysql-trace.mustache"),

  /** Python EC2 Default Test Case Validations */
  PYTHON_EC2_DEFAULT_OUTGOING_HTTP_CALL_LOG(
      "/expected-data-template/python/ec2/default/outgoing-http-call-log.mustache"),
  PYTHON_EC2_DEFAULT_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/python/ec2/default/outgoing-http-call-metric.mustache"),
  PYTHON_EC2_DEFAULT_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/python/ec2/default/outgoing-http-call-trace.mustache"),

  PYTHON_EC2_DEFAULT_AWS_SDK_CALL_LOG("/expected-data-template/python/ec2/default/aws-sdk-call-log.mustache"),
  PYTHON_EC2_DEFAULT_AWS_SDK_CALL_METRIC("/expected-data-template/python/ec2/default/aws-sdk-call-metric.mustache"),
  PYTHON_EC2_DEFAULT_AWS_SDK_CALL_TRACE("/expected-data-template/python/ec2/default/aws-sdk-call-trace.mustache"),

  PYTHON_EC2_DEFAULT_REMOTE_SERVICE_LOG("/expected-data-template/python/ec2/default/remote-service-log.mustache"),
  PYTHON_EC2_DEFAULT_REMOTE_SERVICE_METRIC("/expected-data-template/python/ec2/default/remote-service-metric.mustache"),
  PYTHON_EC2_DEFAULT_REMOTE_SERVICE_TRACE("/expected-data-template/python/ec2/default/remote-service-trace.mustache"),

  PYTHON_EC2_DEFAULT_CLIENT_CALL_LOG("/expected-data-template/python/ec2/default/client-call-log.mustache"),
  PYTHON_EC2_DEFAULT_CLIENT_CALL_METRIC("/expected-data-template/python/ec2/default/client-call-metric.mustache"),
  PYTHON_EC2_DEFAULT_CLIENT_CALL_TRACE("/expected-data-template/python/ec2/default/client-call-trace.mustache"),

  /** Python EC2 Default Custom Metrics Test Case Validations */
  PYTHON_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC("/expected-data-template/python/ec2/default/aws-otel-custom-metrics.mustache"),

  /** Python EC2 Asg Test Case Validations */
  PYTHON_EC2_ASG_OUTGOING_HTTP_CALL_LOG("/expected-data-template/python/ec2/asg/outgoing-http-call-log.mustache"),
  PYTHON_EC2_ASG_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/python/ec2/asg/outgoing-http-call-metric.mustache"),
  PYTHON_EC2_ASG_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/python/ec2/asg/outgoing-http-call-trace.mustache"),

  PYTHON_EC2_ASG_AWS_SDK_CALL_LOG("/expected-data-template/python/ec2/asg/aws-sdk-call-log.mustache"),
  PYTHON_EC2_ASG_AWS_SDK_CALL_METRIC("/expected-data-template/python/ec2/asg/aws-sdk-call-metric.mustache"),
  PYTHON_EC2_ASG_AWS_SDK_CALL_TRACE("/expected-data-template/python/ec2/asg/aws-sdk-call-trace.mustache"),

  PYTHON_EC2_ASG_REMOTE_SERVICE_LOG("/expected-data-template/python/ec2/asg/remote-service-log.mustache"),
  PYTHON_EC2_ASG_REMOTE_SERVICE_METRIC("/expected-data-template/python/ec2/asg/remote-service-metric.mustache"),
  PYTHON_EC2_ASG_REMOTE_SERVICE_TRACE("/expected-data-template/python/ec2/asg/remote-service-trace.mustache"),

  PYTHON_EC2_ASG_CLIENT_CALL_LOG("/expected-data-template/python/ec2/asg/client-call-log.mustache"),
  PYTHON_EC2_ASG_CLIENT_CALL_METRIC("/expected-data-template/python/ec2/asg/client-call-metric.mustache"),
  PYTHON_EC2_ASG_CLIENT_CALL_TRACE("/expected-data-template/python/ec2/asg/client-call-trace.mustache"),

  /** Python EC2 ADOT SigV4 (Stand Alone ADOT) Test Case Validations */
  PYTHON_EC2_ADOT_SIGV4_OTLP_METRIC(
      "/expected-data-template/python/ec2/adot-aws-otlp/custom-otlp-metric.mustache"),
  PYTHON_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_LOG(
      "/expected-data-template/python/ec2/adot-aws-otlp/outgoing-http-call-log.mustache"),
  PYTHON_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/python/ec2/adot-aws-otlp/outgoing-http-call-metric.mustache"),
  PYTHON_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/python/ec2/adot-aws-otlp/outgoing-http-call-trace.mustache"),

  PYTHON_EC2_ADOT_SIGV4_AWS_SDK_CALL_LOG("/expected-data-template/python/ec2/adot-aws-otlp/aws-sdk-call-log.mustache"),
  PYTHON_EC2_ADOT_SIGV4_AWS_SDK_CALL_METRIC("/expected-data-template/python/ec2/adot-aws-otlp/aws-sdk-call-metric.mustache"),
  PYTHON_EC2_ADOT_SIGV4_AWS_SDK_CALL_TRACE("/expected-data-template/python/ec2/adot-aws-otlp/aws-sdk-call-trace.mustache"),

  PYTHON_EC2_ADOT_SIGV4_REMOTE_SERVICE_LOG("/expected-data-template/python/ec2/adot-aws-otlp/remote-service-log.mustache"),
  PYTHON_EC2_ADOT_SIGV4_REMOTE_SERVICE_METRIC("/expected-data-template/python/ec2/adot-aws-otlp/remote-service-metric.mustache"),
  PYTHON_EC2_ADOT_SIGV4_REMOTE_SERVICE_TRACE("/expected-data-template/python/ec2/adot-aws-otlp/remote-service-trace.mustache"),

  PYTHON_EC2_ADOT_SIGV4_CLIENT_CALL_LOG("/expected-data-template/python/ec2/adot-aws-otlp/client-call-log.mustache"),
  PYTHON_EC2_ADOT_SIGV4_CLIENT_CALL_METRIC("/expected-data-template/python/ec2/adot-aws-otlp/client-call-metric.mustache"),
  PYTHON_EC2_ADOT_SIGV4_CLIENT_CALL_TRACE("/expected-data-template/python/ec2/adot-aws-otlp/client-call-trace.mustache"),

  /** Python EC2 ADOT SigV4 Log Exporter Test Case Validation */
  PYTHON_EC2_ADOT_SIGV4_OTLP_LOG("/expected-data-template/python/ec2/adot-aws-otlp/custom-otlp-log.mustache"),

  /** Python EC2 ADOT Gen AI v1 Test Case Validation */
  PYTHON_EC2_ADOT_GENAI_LOG("/expected-data-template/python/ec2/adot-genai-v1/genai-log.mustache"),
  PYTHON_EC2_ADOT_GENAI_TRACE("/expected-data-template/python/ec2/adot-genai-v1/genai-trace.mustache"),
  PYTHON_EC2_ADOT_GENAI_METRIC("/expected-data-template/python/ec2/adot-genai-v1/genai-metric.mustache"),
  PYTHON_EC2_ADOT_GENAI_TRUNCATED_LOG("/expected-data-template/python/ec2/adot-genai-v1/genai-log-truncated.mustache"),

  /** Python EC2 GenAI v2 (AgentCore Collector) Test Case Validations */
  PYTHON_EC2_ADOT_GENAI_V2_TRACE("/expected-data-template/python/ec2/adot-genai-v2/genai-trace.mustache"),
  PYTHON_EC2_ADOT_GENAI_V2_LLO_SPAN_ATTRIBUTE_LOG("/expected-data-template/python/ec2/adot-genai-v2/genai-log-llo-span-attribute.mustache"),
  PYTHON_EC2_ADOT_GENAI_V2_METRIC("/expected-data-template/python/ec2/adot-genai-v2/genai-metric.mustache"),

  /** Python EC2 Dynamic Instrumentation Test Case Validations */
  PYTHON_EC2_ADOT_DI_SNAPSHOT_LINE_BREAKPOINT(
      "/expected-data-template/python/ec2/adot-di/di-snapshot-line-breakpoint.mustache"),
  PYTHON_EC2_ADOT_DI_SNAPSHOT_METHOD_PROBE(
      "/expected-data-template/python/ec2/adot-di/di-snapshot-method-probe.mustache"),
  PYTHON_EC2_ADOT_DI_SNAPSHOT_METHOD_BREAKPOINT(
      "/expected-data-template/python/ec2/adot-di/di-snapshot-method-breakpoint.mustache"),
  PYTHON_EC2_ADOT_DI_SNAPSHOT_METHOD_PROBE_EXCEPTION(
      "/expected-data-template/python/ec2/adot-di/di-snapshot-method-probe-exception.mustache"),
  
  /** Python EC2 Service Events Test Case Validations */
  PYTHON_EC2_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/python/ec2/service-events/deployment-event.mustache"),
  PYTHON_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/python/ec2/service-events/incident-snapshot.mustache"),
  PYTHON_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/python/ec2/service-events/incident-snapshot-latency.mustache"),
  PYTHON_EC2_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/python/ec2/service-events/endpoint-error-metric.mustache"),
  PYTHON_EC2_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/python/ec2/service-events/function-call-metric.mustache"),

  /** Python EKS Service Events Test Case Validations */
  PYTHON_EKS_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/python/eks/service-events/deployment-event.mustache"),
  PYTHON_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/python/eks/service-events/incident-snapshot.mustache"),
  PYTHON_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/python/eks/service-events/incident-snapshot-latency.mustache"),
  PYTHON_EKS_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/python/eks/service-events/endpoint-error-metric.mustache"),
  PYTHON_EKS_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/python/eks/service-events/function-call-metric.mustache"),

  /** Python K8S Test Case Validations */
  PYTHON_K8S_OUTGOING_HTTP_CALL_LOG("/expected-data-template/python/k8s/outgoing-http-call-log.mustache"),
  PYTHON_K8S_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/python/k8s/outgoing-http-call-metric.mustache"),
  PYTHON_K8S_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/python/k8s/outgoing-http-call-trace.mustache"),

  PYTHON_K8S_AWS_SDK_CALL_LOG("/expected-data-template/python/k8s/aws-sdk-call-log.mustache"),
  PYTHON_K8S_AWS_SDK_CALL_METRIC("/expected-data-template/python/k8s/aws-sdk-call-metric.mustache"),
  PYTHON_K8S_AWS_SDK_CALL_TRACE("/expected-data-template/python/k8s/aws-sdk-call-trace.mustache"),

  PYTHON_K8S_REMOTE_SERVICE_LOG("/expected-data-template/python/k8s/remote-service-log.mustache"),
  PYTHON_K8S_REMOTE_SERVICE_METRIC("/expected-data-template/python/k8s/remote-service-metric.mustache"),
  PYTHON_K8S_REMOTE_SERVICE_TRACE("/expected-data-template/python/k8s/remote-service-trace.mustache"),

  PYTHON_K8S_CLIENT_CALL_LOG("/expected-data-template/python/k8s/client-call-log.mustache"),
  PYTHON_K8S_CLIENT_CALL_METRIC("/expected-data-template/python/k8s/client-call-metric.mustache"),
  PYTHON_K8S_CLIENT_CALL_TRACE("/expected-data-template/python/k8s/client-call-trace.mustache"),

  /** Python ECS Test Case Validations */
  PYTHON_ECS_HC_CALL_LOG("/expected-data-template/python/ecs/hc-log.mustache"),
  PYTHON_ECS_HC_CALL_METRIC("/expected-data-template/python/ecs/hc-metric.mustache"),
  PYTHON_ECS_HC_CALL_TRACE("/expected-data-template/python/ecs/hc-trace.mustache"),

  PYTHON_RUNTIME_METRIC_LOG("/expected-data-template/python/runtime/runtime-log.mustache"),
  PYTHON_RUNTIME_METRIC("/expected-data-template/python/runtime/runtime-metric.mustache"),

  /** Python EC2 X-Ray Adaptive Sampling Test Case Validation */
  PYTHON_EC2_ADAPTIVE_SAMPLING_FULL_TRACE("/expected-data-template/python/ec2/adaptive-sampling/full-trace.mustache"),
  PYTHON_EC2_ADAPTIVE_SAMPLING_PARTIAL_TRACE("/expected-data-template/python/ec2/adaptive-sampling/partial-trace.mustache"),

  /** DotNet EC2 Default Test Case Validations */
  DOTNET_EC2_DEFAULT_OUTGOING_HTTP_CALL_LOG(
      "/expected-data-template/dotnet/ec2/default/outgoing-http-call-log.mustache"),
  DOTNET_EC2_DEFAULT_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/dotnet/ec2/default/outgoing-http-call-metric.mustache"),
  DOTNET_EC2_DEFAULT_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/dotnet/ec2/default/outgoing-http-call-trace.mustache"),

  DOTNET_EC2_DEFAULT_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/ec2/default/aws-sdk-call-log.mustache"),
  DOTNET_EC2_DEFAULT_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/ec2/default/aws-sdk-call-metric.mustache"),
  DOTNET_EC2_DEFAULT_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/ec2/default/aws-sdk-call-trace.mustache"),

  DOTNET_EC2_DEFAULT_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/ec2/default/remote-service-log.mustache"),
  DOTNET_EC2_DEFAULT_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/ec2/default/remote-service-metric.mustache"),
  DOTNET_EC2_DEFAULT_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/ec2/default/remote-service-trace.mustache"),

  DOTNET_EC2_DEFAULT_CLIENT_CALL_LOG("/expected-data-template/dotnet/ec2/default/client-call-log.mustache"),
  DOTNET_EC2_DEFAULT_CLIENT_CALL_METRIC("/expected-data-template/dotnet/ec2/default/client-call-metric.mustache"),
  DOTNET_EC2_DEFAULT_CLIENT_CALL_TRACE("/expected-data-template/dotnet/ec2/default/client-call-trace.mustache"),

  /** DotNet EC2 Default Custom Metrics Test Case Validations */
  DOTNET_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC("/expected-data-template/dotnet/ec2/default/aws-otel-custom-metrics.mustache"),

  /** DotNet EC2 Windows Default Test Case Validations */
  DOTNET_EC2_WINDOWS_DEFAULT_OUTGOING_HTTP_CALL_LOG(
          "/expected-data-template/dotnet/ec2/windows/outgoing-http-call-log.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_OUTGOING_HTTP_CALL_METRIC(
          "/expected-data-template/dotnet/ec2/windows/outgoing-http-call-metric.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_OUTGOING_HTTP_CALL_TRACE(
          "/expected-data-template/dotnet/ec2/windows/outgoing-http-call-trace.mustache"),

  DOTNET_EC2_WINDOWS_DEFAULT_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/ec2/windows/aws-sdk-call-log.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/ec2/windows/aws-sdk-call-metric.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/ec2/windows/aws-sdk-call-trace.mustache"),

  DOTNET_EC2_WINDOWS_DEFAULT_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/ec2/windows/remote-service-log.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/ec2/windows/remote-service-metric.mustache"),
//  Because of a time sync issue, block the remote service trace check for now
//  DOTNET_EC2_WINDOWS_DEFAULT_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/ec2/windows/remote-service-trace.mustache"),

  DOTNET_EC2_WINDOWS_DEFAULT_CLIENT_CALL_LOG("/expected-data-template/dotnet/ec2/windows/client-call-log.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_CLIENT_CALL_METRIC("/expected-data-template/dotnet/ec2/windows/client-call-metric.mustache"),
  DOTNET_EC2_WINDOWS_DEFAULT_CLIENT_CALL_TRACE("/expected-data-template/dotnet/ec2/windows/client-call-trace.mustache"),

  /** DotNet EC2 Asg Test Case Validations */
  DOTNET_EC2_ASG_OUTGOING_HTTP_CALL_LOG("/expected-data-template/dotnet/ec2/asg/outgoing-http-call-log.mustache"),
  DOTNET_EC2_ASG_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/dotnet/ec2/asg/outgoing-http-call-metric.mustache"),
  DOTNET_EC2_ASG_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/dotnet/ec2/asg/outgoing-http-call-trace.mustache"),

  DOTNET_EC2_ASG_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/ec2/asg/aws-sdk-call-log.mustache"),
  DOTNET_EC2_ASG_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/ec2/asg/aws-sdk-call-metric.mustache"),
  DOTNET_EC2_ASG_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/ec2/asg/aws-sdk-call-trace.mustache"),

  DOTNET_EC2_ASG_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/ec2/asg/remote-service-log.mustache"),
  DOTNET_EC2_ASG_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/ec2/asg/remote-service-metric.mustache"),
  DOTNET_EC2_ASG_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/ec2/asg/remote-service-trace.mustache"),

  DOTNET_EC2_ASG_CLIENT_CALL_LOG("/expected-data-template/dotnet/ec2/asg/client-call-log.mustache"),
  DOTNET_EC2_ASG_CLIENT_CALL_METRIC("/expected-data-template/dotnet/ec2/asg/client-call-metric.mustache"),
  DOTNET_EC2_ASG_CLIENT_CALL_TRACE("/expected-data-template/dotnet/ec2/asg/client-call-trace.mustache"),

  /** DotNet EC2 ADOT SigV4 (Stand Alone ADOT) Test Case Validations */
  DOTNET_EC2_ADOT_SIGV4_OTLP_METRIC(
      "/expected-data-template/dotnet/ec2/adot-sigv4/custom-otlp-metric.mustache"),
  DOTNET_EC2_ADOT_SIGV4_OTLP_LOG(
      "/expected-data-template/dotnet/ec2/adot-sigv4/custom-otlp-log.mustache"),
  DOTNET_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_LOG(
      "/expected-data-template/dotnet/ec2/adot-sigv4/outgoing-http-call-log.mustache"),
  DOTNET_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/dotnet/ec2/adot-sigv4/outgoing-http-call-metric.mustache"),
  DOTNET_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/dotnet/ec2/adot-sigv4/outgoing-http-call-trace.mustache"),

  DOTNET_EC2_ADOT_SIGV4_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/ec2/adot-sigv4/aws-sdk-call-log.mustache"),
  DOTNET_EC2_ADOT_SIGV4_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/ec2/adot-sigv4/aws-sdk-call-metric.mustache"),
  DOTNET_EC2_ADOT_SIGV4_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/ec2/adot-sigv4/aws-sdk-call-trace.mustache"),

  DOTNET_EC2_ADOT_SIGV4_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/ec2/adot-sigv4/remote-service-log.mustache"),
  DOTNET_EC2_ADOT_SIGV4_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/ec2/adot-sigv4/remote-service-metric.mustache"),
  DOTNET_EC2_ADOT_SIGV4_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/ec2/adot-sigv4/remote-service-trace.mustache"),

  DOTNET_EC2_ADOT_SIGV4_CLIENT_CALL_LOG("/expected-data-template/dotnet/ec2/adot-sigv4/client-call-log.mustache"),
  DOTNET_EC2_ADOT_SIGV4_CLIENT_CALL_METRIC("/expected-data-template/dotnet/ec2/adot-sigv4/client-call-metric.mustache"),
  DOTNET_EC2_ADOT_SIGV4_CLIENT_CALL_TRACE("/expected-data-template/dotnet/ec2/adot-sigv4/client-call-trace.mustache"),

  /** DotNet EC2 Service Events Test Case Validations */
  DOTNET_EC2_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/dotnet/ec2/service-events/deployment-event.mustache"),
  DOTNET_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/dotnet/ec2/service-events/incident-snapshot.mustache"),
  DOTNET_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/dotnet/ec2/service-events/incident-snapshot-latency.mustache"),
  DOTNET_EC2_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/dotnet/ec2/service-events/endpoint-error-metric.mustache"),
  DOTNET_EC2_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/dotnet/ec2/service-events/function-call-metric.mustache"),

  /** DotNet EKS Service Events Test Case Validations */
  DOTNET_EKS_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/dotnet/eks/service-events/deployment-event.mustache"),
  DOTNET_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/dotnet/eks/service-events/incident-snapshot.mustache"),
  DOTNET_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/dotnet/eks/service-events/incident-snapshot-latency.mustache"),
  DOTNET_EKS_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/dotnet/eks/service-events/endpoint-error-metric.mustache"),
  DOTNET_EKS_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/dotnet/eks/service-events/function-call-metric.mustache"),

  /** DotNet K8s Test Case Validations */
  DOTNET_K8S_OUTGOING_HTTP_CALL_LOG("/expected-data-template/dotnet/k8s/outgoing-http-call-log.mustache"),
  DOTNET_K8S_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/dotnet/k8s/outgoing-http-call-metric.mustache"),
  DOTNET_K8S_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/dotnet/k8s/outgoing-http-call-trace.mustache"),

  DOTNET_K8S_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/k8s/aws-sdk-call-log.mustache"),
  DOTNET_K8S_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/k8s/aws-sdk-call-metric.mustache"),
  DOTNET_K8S_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/k8s/aws-sdk-call-trace.mustache"),

  DOTNET_K8S_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/k8s/remote-service-log.mustache"),
  DOTNET_K8S_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/k8s/remote-service-metric.mustache"),
  DOTNET_K8S_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/k8s/remote-service-trace.mustache"),

  DOTNET_K8S_CLIENT_CALL_LOG("/expected-data-template/dotnet/k8s/client-call-log.mustache"),
  DOTNET_K8S_CLIENT_CALL_METRIC("/expected-data-template/dotnet/k8s/client-call-metric.mustache"),
  DOTNET_K8S_CLIENT_CALL_TRACE("/expected-data-template/dotnet/k8s/client-call-trace.mustache"),


  /** DotNet EKS Linux Test Case Validations */
  DOTNET_EKS_LINUX_OUTGOING_HTTP_CALL_LOG("/expected-data-template/dotnet/eks/linux/outgoing-http-call-log.mustache"),
  DOTNET_EKS_LINUX_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/dotnet/eks/linux/outgoing-http-call-metric.mustache"),
  DOTNET_EKS_LINUX_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/dotnet/eks/linux/outgoing-http-call-trace.mustache"),

  DOTNET_EKS_LINUX_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/eks/linux/aws-sdk-call-log.mustache"),
  DOTNET_EKS_LINUX_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/eks/linux/aws-sdk-call-metric.mustache"),
  DOTNET_EKS_LINUX_AWS_SDK_CALL_TRACE("/expected-data-template/dotnet/eks/linux/aws-sdk-call-trace.mustache"),

  DOTNET_EKS_LINUX_REMOTE_SERVICE_LOG("/expected-data-template/dotnet/eks/linux/remote-service-log.mustache"),
  DOTNET_EKS_LINUX_REMOTE_SERVICE_METRIC("/expected-data-template/dotnet/eks/linux/remote-service-metric.mustache"),
  DOTNET_EKS_LINUX_REMOTE_SERVICE_TRACE("/expected-data-template/dotnet/eks/linux/remote-service-trace.mustache"),

  DOTNET_EKS_LINUX_CLIENT_CALL_LOG("/expected-data-template/dotnet/eks/linux/client-call-log.mustache"),
  DOTNET_EKS_LINUX_CLIENT_CALL_METRIC("/expected-data-template/dotnet/eks/linux/client-call-metric.mustache"),
  DOTNET_EKS_LINUX_CLIENT_CALL_TRACE("/expected-data-template/dotnet/eks/linux/client-call-trace.mustache"),

  /** NODE EKS Test Case Validations */
  NODE_EKS_OUTGOING_HTTP_CALL_LOG("/expected-data-template/node/eks/outgoing-http-call-log.mustache"),
  NODE_EKS_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/node/eks/outgoing-http-call-metric.mustache"),
  NODE_EKS_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/node/eks/outgoing-http-call-trace.mustache"),

  NODE_EKS_AWS_SDK_CALL_LOG("/expected-data-template/node/eks/aws-sdk-call-log.mustache"),
  NODE_EKS_AWS_SDK_CALL_METRIC("/expected-data-template/node/eks/aws-sdk-call-metric.mustache"),
  NODE_EKS_AWS_SDK_CALL_TRACE("/expected-data-template/node/eks/aws-sdk-call-trace.mustache"),

  NODE_EKS_REMOTE_SERVICE_LOG("/expected-data-template/node/eks/remote-service-log.mustache"),
  NODE_EKS_REMOTE_SERVICE_METRIC("/expected-data-template/node/eks/remote-service-metric.mustache"),
  NODE_EKS_REMOTE_SERVICE_TRACE("/expected-data-template/node/eks/remote-service-trace.mustache"),

  NODE_EKS_CLIENT_CALL_LOG("/expected-data-template/node/eks/client-call-log.mustache"),
  NODE_EKS_CLIENT_CALL_METRIC("/expected-data-template/node/eks/client-call-metric.mustache"),
  NODE_EKS_CLIENT_CALL_TRACE("/expected-data-template/node/eks/client-call-trace.mustache"),
  
  /** Node EC2 Dynamic Instrumentation Test Case Validations */
  NODE_EC2_ADOT_DI_SNAPSHOT_LINE_BREAKPOINT(
      "/expected-data-template/node/ec2/adot-di/di-snapshot-line-breakpoint.mustache"),

  /** Node EC2 Service Events Test Case Validations */
  NODE_EC2_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/node/ec2/service-events/deployment-event.mustache"),
  NODE_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/node/ec2/service-events/incident-snapshot.mustache"),
  NODE_EC2_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/node/ec2/service-events/incident-snapshot-latency.mustache"),
  NODE_EC2_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/node/ec2/service-events/endpoint-error-metric.mustache"),
  NODE_EC2_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/node/ec2/service-events/function-call-metric.mustache"),

  /** Node EKS Service Events Test Case Validations */
  NODE_EKS_SERVICE_EVENTS_DEPLOYMENT_EVENT(
      "/expected-data-template/node/eks/service-events/deployment-event.mustache"),
  NODE_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT(
      "/expected-data-template/node/eks/service-events/incident-snapshot.mustache"),
  NODE_EKS_SERVICE_EVENTS_INCIDENT_SNAPSHOT_LATENCY(
      "/expected-data-template/node/eks/service-events/incident-snapshot-latency.mustache"),
  NODE_EKS_SERVICE_EVENTS_ENDPOINT_ERROR_METRIC(
      "/expected-data-template/node/eks/service-events/endpoint-error-metric.mustache"),
  NODE_EKS_SERVICE_EVENTS_FUNCTION_CALL_METRIC(
      "/expected-data-template/node/eks/service-events/function-call-metric.mustache"),

  /** Node EC2 Default Test Case Validations */
  NODE_EC2_DEFAULT_OUTGOING_HTTP_CALL_LOG("/expected-data-template/node/ec2/default/outgoing-http-call-log.mustache"),
  NODE_EC2_DEFAULT_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/node/ec2/default/outgoing-http-call-metric.mustache"),
  NODE_EC2_DEFAULT_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/node/ec2/default/outgoing-http-call-trace.mustache"),

  NODE_EC2_DEFAULT_AWS_SDK_CALL_LOG("/expected-data-template/node/ec2/default/aws-sdk-call-log.mustache"),
  NODE_EC2_DEFAULT_AWS_SDK_CALL_METRIC("/expected-data-template/node/ec2/default/aws-sdk-call-metric.mustache"),
  NODE_EC2_DEFAULT_AWS_SDK_CALL_TRACE("/expected-data-template/node/ec2/default/aws-sdk-call-trace.mustache"),

  /** Node EC2 Default Custom Metrics Test Case Validations */
  NODE_EC2_DEFAULT_AWS_OTEL_CUSTOM_METRIC("/expected-data-template/node/ec2/default/aws-otel-custom-metrics.mustache"),

  NODE_EC2_DEFAULT_REMOTE_SERVICE_LOG("/expected-data-template/node/ec2/default/remote-service-log.mustache"),
  NODE_EC2_DEFAULT_REMOTE_SERVICE_METRIC("/expected-data-template/node/ec2/default/remote-service-metric.mustache"),
  NODE_EC2_DEFAULT_REMOTE_SERVICE_TRACE("/expected-data-template/node/ec2/default/remote-service-trace.mustache"),

  NODE_EC2_DEFAULT_CLIENT_CALL_LOG("/expected-data-template/node/ec2/default/client-call-log.mustache"),
  NODE_EC2_DEFAULT_CLIENT_CALL_METRIC("/expected-data-template/node/ec2/default/client-call-metric.mustache"),
  NODE_EC2_DEFAULT_CLIENT_CALL_TRACE("/expected-data-template/node/ec2/default/client-call-trace.mustache"),

  /** Node EC2 ASG Test Case Validations */
  NODE_EC2_ASG_OUTGOING_HTTP_CALL_LOG("/expected-data-template/node/ec2/asg/outgoing-http-call-log.mustache"),
  NODE_EC2_ASG_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/node/ec2/asg/outgoing-http-call-metric.mustache"),
  NODE_EC2_ASG_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/node/ec2/asg/outgoing-http-call-trace.mustache"),

  NODE_EC2_ASG_AWS_SDK_CALL_LOG("/expected-data-template/node/ec2/asg/aws-sdk-call-log.mustache"),
  NODE_EC2_ASG_AWS_SDK_CALL_METRIC("/expected-data-template/node/ec2/asg/aws-sdk-call-metric.mustache"),
  NODE_EC2_ASG_AWS_SDK_CALL_TRACE("/expected-data-template/node/ec2/asg/aws-sdk-call-trace.mustache"),

  NODE_EC2_ASG_REMOTE_SERVICE_LOG("/expected-data-template/node/ec2/asg/remote-service-log.mustache"),
  NODE_EC2_ASG_REMOTE_SERVICE_METRIC("/expected-data-template/node/ec2/asg/remote-service-metric.mustache"),
  NODE_EC2_ASG_REMOTE_SERVICE_TRACE("/expected-data-template/node/ec2/asg/remote-service-trace.mustache"),

  NODE_EC2_ASG_CLIENT_CALL_LOG("/expected-data-template/node/ec2/asg/client-call-log.mustache"),
  NODE_EC2_ASG_CLIENT_CALL_METRIC("/expected-data-template/node/ec2/asg/client-call-metric.mustache"),
  NODE_EC2_ASG_CLIENT_CALL_TRACE("/expected-data-template/node/ec2/asg/client-call-trace.mustache"),

  /** Node EC2 ASG Test Case Validations */
  NODE_K8S_OUTGOING_HTTP_CALL_LOG("/expected-data-template/node/k8s/outgoing-http-call-log.mustache"),
  NODE_K8S_OUTGOING_HTTP_CALL_METRIC("/expected-data-template/node/k8s/outgoing-http-call-metric.mustache"),
  NODE_K8S_OUTGOING_HTTP_CALL_TRACE("/expected-data-template/node/k8s/outgoing-http-call-trace.mustache"),

  NODE_K8S_AWS_SDK_CALL_LOG("/expected-data-template/node/k8s/aws-sdk-call-log.mustache"),
  NODE_K8S_AWS_SDK_CALL_METRIC("/expected-data-template/node/k8s/aws-sdk-call-metric.mustache"),
  NODE_K8S_AWS_SDK_CALL_TRACE("/expected-data-template/node/k8s/aws-sdk-call-trace.mustache"),

  NODE_K8S_REMOTE_SERVICE_LOG("/expected-data-template/node/k8s/remote-service-log.mustache"),
  NODE_K8S_REMOTE_SERVICE_METRIC("/expected-data-template/node/k8s/remote-service-metric.mustache"),
  NODE_K8S_REMOTE_SERVICE_TRACE("/expected-data-template/node/k8s/remote-service-trace.mustache"),

  NODE_K8S_CLIENT_CALL_LOG("/expected-data-template/node/k8s/client-call-log.mustache"),
  NODE_K8S_CLIENT_CALL_METRIC("/expected-data-template/node/k8s/client-call-metric.mustache"),
  NODE_K8S_CLIENT_CALL_TRACE("/expected-data-template/node/k8s/client-call-trace.mustache"),

  /** Node EC2 ADOT SigV4 (Stand Alone ADOT) Test Case Validations */
  NODE_EC2_ADOT_SIGV4_OTLP_METRIC(
      "/expected-data-template/node/ec2/adot-aws-otlp/custom-otlp-metric.mustache"),
  NODE_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_LOG(
      "/expected-data-template/node/ec2/adot-aws-otlp/outgoing-http-call-log.mustache"),
  NODE_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_METRIC(
      "/expected-data-template/node/ec2/adot-aws-otlp/outgoing-http-call-metric.mustache"),
  NODE_EC2_ADOT_SIGV4_OUTGOING_HTTP_CALL_TRACE(
      "/expected-data-template/node/ec2/adot-aws-otlp/outgoing-http-call-trace.mustache"),

  NODE_EC2_ADOT_SIGV4_AWS_SDK_CALL_LOG("/expected-data-template/node/ec2/adot-aws-otlp/aws-sdk-call-log.mustache"),
  NODE_EC2_ADOT_SIGV4_AWS_SDK_CALL_METRIC("/expected-data-template/node/ec2/adot-aws-otlp/aws-sdk-call-metric.mustache"),
  NODE_EC2_ADOT_SIGV4_AWS_SDK_CALL_TRACE("/expected-data-template/node/ec2/adot-aws-otlp/aws-sdk-call-trace.mustache"),

  NODE_EC2_ADOT_SIGV4_REMOTE_SERVICE_LOG("/expected-data-template/node/ec2/adot-aws-otlp/remote-service-log.mustache"),
  NODE_EC2_ADOT_SIGV4_REMOTE_SERVICE_METRIC("/expected-data-template/node/ec2/adot-aws-otlp/remote-service-metric.mustache"),
  NODE_EC2_ADOT_SIGV4_REMOTE_SERVICE_TRACE("/expected-data-template/node/ec2/adot-aws-otlp/remote-service-trace.mustache"),

  NODE_EC2_ADOT_SIGV4_CLIENT_CALL_LOG("/expected-data-template/node/ec2/adot-aws-otlp/client-call-log.mustache"),
  NODE_EC2_ADOT_SIGV4_CLIENT_CALL_METRIC("/expected-data-template/node/ec2/adot-aws-otlp/client-call-metric.mustache"),
  NODE_EC2_ADOT_SIGV4_CLIENT_CALL_TRACE("/expected-data-template/node/ec2/adot-aws-otlp/client-call-trace.mustache"),

  /** Node EC2 ADOT SigV4 Log Exporter Test Case Validation */
  NODE_EC2_ADOT_SIGV4_OTLP_LOG("/expected-data-template/node/ec2/adot-aws-otlp/custom-otlp-log.mustache"),

  /** Node ECS Test Case Validations */
  NODE_ECS_HC_CALL_LOG("/expected-data-template/node/ecs/hc-log.mustache"),
  NODE_ECS_HC_CALL_METRIC("/expected-data-template/node/ecs/hc-metric.mustache"),
  NODE_ECS_HC_CALL_TRACE("/expected-data-template/node/ecs/hc-trace.mustache"),

  /** Node Lambda Test Case Validations */
  NODE_LAMBDA_INVOKE_LOG("/expected-data-template/node/lambda/lambda-invoke-log.mustache"),
  NODE_LAMBDA_INVOKE_METRIC("/expected-data-template/node/lambda/lambda-invoke-metric.mustache"),
  NODE_LAMBDA_INVOKE_TRACE("/expected-data-template/node/lambda/lambda-invoke-trace.mustache"),
  NODE_LAMBDA_AWS_SDK_CALL_LOG("/expected-data-template/node/lambda/aws-sdk-call-log.mustache"),
  NODE_LAMBDA_AWS_SDK_CALL_METRIC("/expected-data-template/node/lambda/aws-sdk-call-metric.mustache"),

  /** Python Lambda Test Case Validations */
  PYTHON_LAMBDA_INVOKE_LOG("/expected-data-template/python/lambda/lambda-invoke-log.mustache"),
  PYTHON_LAMBDA_INVOKE_METRIC("/expected-data-template/python/lambda/lambda-invoke-metric.mustache"),
  PYTHON_LAMBDA_INVOKE_TRACE("/expected-data-template/python/lambda/lambda-invoke-trace.mustache"),
  PYTHON_LAMBDA_AWS_SDK_CALL_LOG("/expected-data-template/python/lambda/aws-sdk-call-log.mustache"),
  PYTHON_LAMBDA_AWS_SDK_CALL_METRIC("/expected-data-template/python/lambda/aws-sdk-call-metric.mustache"),

  /** Python Lambda Lite SDK (Fast Start) Test Case Validations */
  PYTHON_LAMBDA_LITE_SDK_INVOKE_TRACE("/expected-data-template/python/lambda-lite-sdk/lambda-invoke-trace.mustache"),

  /** Node Lambda Lite SDK (Fast Start) Test Case Validations */
  NODE_LAMBDA_LITE_SDK_INVOKE_TRACE("/expected-data-template/node/lambda-lite-sdk/lambda-invoke-trace.mustache"),

  /** DotNet Lambda Test Case Validations */
  DOTNET_LAMBDA_INVOKE_LOG("/expected-data-template/dotnet/lambda/lambda-invoke-log.mustache"),
  DOTNET_LAMBDA_INVOKE_METRIC("/expected-data-template/dotnet/lambda/lambda-invoke-metric.mustache"),
  DOTNET_LAMBDA_INVOKE_TRACE("/expected-data-template/dotnet/lambda/lambda-invoke-trace.mustache"),
  DOTNET_LAMBDA_AWS_SDK_CALL_LOG("/expected-data-template/dotnet/lambda/aws-sdk-call-log.mustache"),
  DOTNET_LAMBDA_AWS_SDK_CALL_METRIC("/expected-data-template/dotnet/lambda/aws-sdk-call-metric.mustache"),

  /** Java Lambda Test Case Validations */
  JAVA_LAMBDA_INVOKE_LOG("/expected-data-template/java/lambda/lambda-invoke-log.mustache"),
  JAVA_LAMBDA_INVOKE_METRIC("/expected-data-template/java/lambda/lambda-invoke-metric.mustache"),
  JAVA_LAMBDA_INVOKE_TRACE("/expected-data-template/java/lambda/lambda-invoke-trace.mustache"),
  JAVA_LAMBDA_AWS_SDK_CALL_LOG("/expected-data-template/java/lambda/aws-sdk-call-log.mustache"),
  JAVA_LAMBDA_AWS_SDK_CALL_METRIC("/expected-data-template/java/lambda/aws-sdk-call-metric.mustache"),

  /** Console log schema — includes droppedAttributes, flags, scope.version, resource.schemaUrl. */
  LAMBDA_LOG_SCHEMA("/expected-data-template/java/lambda/log-schema.mustache"),
  /** OTLP log schema — core fields only (backend omits default-value fields). */
  LAMBDA_LOG_SCHEMA_OTLP("/expected-data-template/java/lambda/log-schema-otlp.mustache"),
  /** .NET console log schema — observedTimeUnixNano allows 0. */
  LAMBDA_LOG_SCHEMA_DOTNET("/expected-data-template/java/lambda/log-schema-dotnet.mustache"),
  ;

  private String path;

  PredefinedExpectedTemplate(String path) {
    this.path = path;
  }

  @Override
  public URL getPath() {
    return getClass().getResource(path);
  }
}
