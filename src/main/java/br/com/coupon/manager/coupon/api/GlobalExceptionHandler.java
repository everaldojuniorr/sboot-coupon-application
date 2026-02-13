package br.com.coupon.manager.coupon.api;

import br.com.coupon.manager.coupon.dto.response.ErrorResponse;
import br.com.coupon.manager.coupon.domain.exception.CouponAlreadyDeletedException;
import br.com.coupon.manager.coupon.domain.exception.CouponNotFoundException;
import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CouponNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCouponNotFound(CouponNotFoundException ex, WebRequest request) {
        ErrorResponse body = new ErrorResponse(ex.getMessage(), request.getDescription(false).replace("uri=", ""), Instant.now(), HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(CouponAlreadyDeletedException.class)
    public ResponseEntity<ErrorResponse> handleCouponAlreadyDeleted(CouponAlreadyDeletedException ex, WebRequest request) {
        ErrorResponse body = new ErrorResponse(ex.getMessage(), request.getDescription(false).replace("uri=", ""), Instant.now(), HttpStatus.CONFLICT.value());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(InvalidCouponException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCoupon(InvalidCouponException ex, WebRequest request) {
        ErrorResponse body = new ErrorResponse(ex.getMessage(), request.getDescription(false).replace("uri=", ""), Instant.now(), HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, WebRequest request) {
        String message = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .collect(Collectors.joining("; "));
        ErrorResponse body = new ErrorResponse(message, request.getDescription(false).replace("uri=", ""), Instant.now(), HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.badRequest().body(body);
    }
}
