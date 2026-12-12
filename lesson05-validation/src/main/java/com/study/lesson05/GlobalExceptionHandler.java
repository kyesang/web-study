package com.study.lesson05;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


/**
 * 전역 예외 처리기.
 *
 * TODO 1. 클래스에 @RestControllerAdvice 를 붙이세요.
 * TODO 2. MethodArgumentNotValidException -> 400, 본문 {"errors":{"필드명":"메시지", ...}}
 *         (e.getBindingResult().getFieldErrors() 를 사용)
 * TODO 3. NotFoundException -> 404, 본문 {"message":"예외 메시지"}
 *
 * 힌트: @ExceptionHandler, @ResponseStatus 또는 ResponseEntity
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException e){
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError fe : e.getBindingResult().getFieldErrors()){
            errors.put(fe.getField(), fe.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(Map.of("errors", errors));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
    }

}
