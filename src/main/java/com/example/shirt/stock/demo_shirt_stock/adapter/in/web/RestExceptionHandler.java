package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.CriterionWeightNotFoundException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.DuplicateCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.InvalidWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.MissingCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.UnknownCriterionException;
import com.mongodb.MongoException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors().stream()
                .map(RestExceptionHandler::formatFieldError)
                .toList();
        return buildProblemDetail(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", String.join("; ", errors));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleMissingBody(HttpMessageNotReadableException exception) {
        return buildProblemDetail(HttpStatus.BAD_REQUEST, "INVALID_REQUEST_BODY",
                "Request body is missing or unreadable.");
    }

    @ExceptionHandler({
            MissingCriterionWeightException.class,
            UnknownCriterionException.class,
            DuplicateCriterionWeightException.class,
            CriterionWeightNotFoundException.class,
            InvalidWeightException.class,
            IllegalArgumentException.class
    })
    public ProblemDetail handleBadRequest(RuntimeException exception) {
        String code = resolveCode(exception);
        return buildProblemDetail(HttpStatus.BAD_REQUEST, code, exception.getMessage());
    }

    @ExceptionHandler({MongoException.class, DataAccessException.class})
    public ProblemDetail handleDatabaseException(Exception exception) {
        return buildProblemDetail(HttpStatus.SERVICE_UNAVAILABLE, "DATABASE_UNAVAILABLE",
                "Database is unavailable. Please try again later.");
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception exception) {
        return buildProblemDetail(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR",
                "Unexpected error occurred.");
    }

    private static ProblemDetail buildProblemDetail(HttpStatus status, String code, String detail) {
        ProblemDetail detailResponse = ProblemDetail.forStatus(status);
        detailResponse.setTitle(status.getReasonPhrase());
        detailResponse.setDetail(detail);
        detailResponse.setProperty("code", code);
        detailResponse.setProperty("timestamp", Instant.now());
        return detailResponse;
    }

    private static String resolveCode(RuntimeException exception) {
        if (exception instanceof MissingCriterionWeightException) {
            return "MISSING_CRITERION_WEIGHT";
        }
        if (exception instanceof UnknownCriterionException) {
            return "UNKNOWN_CRITERION";
        }
        if (exception instanceof DuplicateCriterionWeightException) {
            return "DUPLICATE_CRITERION";
        }
        if (exception instanceof CriterionWeightNotFoundException) {
            return "WEIGHT_NOT_FOUND";
        }
        if (exception instanceof InvalidWeightException) {
            return "INVALID_WEIGHT";
        }
        return "BAD_REQUEST";
    }

    private static String formatFieldError(FieldError error) {
        return error.getField() + ": " + error.getDefaultMessage();
    }
}
