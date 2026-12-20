package com.logplatform.common.exceptions;

import com.logplatform.common.dto.GlobalApiResponse;
import com.logplatform.common.enums.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<GlobalApiResponse<Void>> handleBadRequest(IllegalArgumentException ex) {
    GlobalApiResponse<Void> response = new GlobalApiResponse<>();
    response.setResponseCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
    response.setResponseMsg(ex.getMessage());
    response.setStatus(ResponseStatus.FAILURE);
    return ResponseEntity.badRequest().body(response);
  }

  @ExceptionHandler(DataNotFoundException.class)
  public ResponseEntity<GlobalApiResponse<Void>> handleNotFound(DataNotFoundException ex) {
    GlobalApiResponse<Void> response = new GlobalApiResponse<>();
    response.setResponseCode(ex.getErrorCode());
    response.setResponseMsg(ex.getMessage());
    response.setStatus(ResponseStatus.FAILURE);
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }
}