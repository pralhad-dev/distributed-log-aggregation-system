package com.logplatform.validator;

import com.logplatform.common.dto.LogRequest;
import com.logplatform.common.enums.LogLevel;
import org.springframework.stereotype.Component;

@Component
public class LogsValidate {
  public void validateLogs(LogRequest logRequest) {
    if (logRequest == null) {
      throw new IllegalArgumentException("Log request is required");
    }
    if (logRequest.serviceName() == null || logRequest.serviceName().isBlank()) {
      throw new IllegalArgumentException("Service name is required");
    }
    if (logRequest.message() == null || logRequest.message().isBlank()) {
      throw new IllegalArgumentException("Log message is required");
    }
    if (logRequest.traceId() == null || logRequest.traceId().isBlank()) {
      throw new IllegalArgumentException("Trace ID is required");
    }

    if (logRequest.level() == null || logRequest.level().isBlank()) {
      throw new IllegalArgumentException("Log level is required");
    }

    try {
      LogLevel.valueOf(logRequest.level().trim().toUpperCase());
    } catch (Exception ex) {
      throw new IllegalArgumentException("Unsupported log level: " + logRequest.level());
    }
  }
}
