package com.hcl.hackathon.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hcl.hackathon.dto.ApiResponse.ErrorDetail;
import com.hcl.hackathon.util.ResponseBuilder;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusiness(BusinessException ex) {
        return ResponseBuilder.buildErrorResponse(
                mapToStatus(ex.getCode()).value(),
                List.of(new ErrorDetail(ex.getCode(), ex.getMessage()))
        );
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidation(ValidationException ex) {
        return ResponseBuilder.buildErrorResponse(HttpStatus.BAD_REQUEST.value(),
                List.of(new ErrorDetail(ex.getCode(), ex.getMessage())));
    }

    @ExceptionHandler(TechnicalException.class)
    public ResponseEntity<?> handleTechnical(TechnicalException ex) {
        return ResponseBuilder.buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                List.of(new ErrorDetail(ex.getCode(), ex.getMessage())));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneral(Exception ex) {
        return ResponseBuilder.buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                List.of(new ErrorDetail(ErrorCodes.INTERNAL_SERVER_ERROR, "Something went wrong, please try again")));
    }

    private HttpStatus mapToStatus(String code) {
        return switch (code) {
            case ErrorCodes.NOT_FOUND -> HttpStatus.NOT_FOUND;
            case ErrorCodes.DUPLICATE -> HttpStatus.CONFLICT;
            default -> HttpStatus.BAD_REQUEST;
        };
    }
}
