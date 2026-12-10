package com.study.lesson05;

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
public class GlobalExceptionHandler {

}
