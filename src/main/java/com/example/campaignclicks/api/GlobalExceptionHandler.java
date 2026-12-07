package com.example.campaignclicks.api;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<ApiError> badRequest(IllegalArgumentException ex) {
  return ResponseEntity.badRequest().body(new ApiError("BAD_REQUEST",ex.getMessage()));
 }
 public record ApiError(String error,String message) {}
}