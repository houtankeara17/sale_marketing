package edu.keara.sale_maketing.exception;

import edu.keara.sale_maketing.base.BaseError;
import edu.keara.sale_maketing.base.FieldError;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ===== 400 BAD REQUEST =====
    @ExceptionHandler({ MethodArgumentNotValidException.class, BindException.class })
    public ResponseEntity<BaseError<List<FieldError>>> handleValidationException(BindException ex) {
        log.warn("Validation failed: {}", ex.getMessage());

        List<FieldError> fieldErrors = new ArrayList<>();
        ex.getFieldErrors().forEach(error -> {
            fieldErrors.add(FieldError.builder()
                    .field(error.getField())
                    .message(error.getDefaultMessage())
                    .build());
        });

        var baseError = BaseError.<List<FieldError>>builder()
                .message("Validation failed")
                .status(false)
                .code(HttpStatus.BAD_REQUEST.value())
                .timestamp(LocalDateTime.now())
                .errors(fieldErrors)
                .build();

        return new ResponseEntity<>(baseError, HttpStatus.BAD_REQUEST);
    }

    // ===== 404 NOT FOUND =====
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<BaseError<String>> handleEntityNotFound(EntityNotFoundException ex) {
        log.warn("Entity not found: {}", ex.getMessage());

        var baseError = BaseError.<String>builder()
                .message("Resource not found")
                .status(false)
                .code(HttpStatus.NOT_FOUND.value())
                .timestamp(LocalDateTime.now())
                .errors(ex.getMessage())
                .build();

        return new ResponseEntity<>(baseError, HttpStatus.NOT_FOUND);
    }

    // ===== CUSTOM BUSINESS EXCEPTIONS =====
    @ExceptionHandler(CustomBusinessException.class)
    public ResponseEntity<BaseError<String>> handleCustomBusiness(CustomBusinessException ex) {
        log.warn("Custom business exception: {}", ex.getMessage());

        HttpStatus status = HttpStatus.resolve(ex.getStatusCode());
        if (status == null) {
            status = HttpStatus.BAD_REQUEST;
        }

        var baseError = BaseError.<String>builder()
                .message(getMessageForStatus(status))
                .status(false)
                .code(ex.getStatusCode())
                .timestamp(LocalDateTime.now())
                .errors(ex.getMessage())
                .build();

        return new ResponseEntity<>(baseError, status);
    }

    // ===== RESPONSE STATUS EXCEPTION =====
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<BaseError<String>> handleResponseStatus(ResponseStatusException ex) {
        log.error("ResponseStatusException: {}", ex.getReason(), ex);

        var baseError = BaseError.<String>builder()
                .message(getMessageForStatus(ex.getStatusCode()))
                .status(false)
                .code(ex.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .errors(ex.getReason() != null ? ex.getReason() : "No additional information")
                .build();

        return new ResponseEntity<>(baseError, ex.getStatusCode());
    }

    // ===== 500 INTERNAL SERVER ERROR =====
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseError<String>> handleGenericException(Exception ex) {
        log.error("Unexpected error: {}", ex.getMessage(), ex);

        var baseError = BaseError.<String>builder()
                .message("Internal server error")
                .status(false)
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .timestamp(LocalDateTime.now())
                .errors("An unexpected error occurred. Please try again later.")
                .build();

        return new ResponseEntity<>(baseError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private String getMessageForStatus(org.springframework.http.HttpStatusCode statusCode) {
        if (statusCode.is4xxClientError()) {
            return switch (statusCode.value()) {
                case 400 -> "Bad request";
                case 401 -> "Unauthorized";
                case 403 -> "Forbidden";
                case 404 -> "Not found";
                case 409 -> "Conflict";
                case 413 -> "Payload too large";
                default -> "Client error";
            };
        } else if (statusCode.is5xxServerError()) {
            return "Server error";
        }
        return "Request processed";
    }
}
