package com.example.template.common.exception;

import com.example.template.common.response.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * 全局异常处理器
 *
 * @since 2026/12/5
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 捕获业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException e) {
        return buildResponseEntity(e.getErrorCode(), e.getMessage());
    }

    /**
     * 捕获 Spring Validation 参数校验异常
     */
    @ExceptionHandler({
            BindException.class,
            ConstraintViolationException.class,
            HandlerMethodValidationException.class
    })
    public ResponseEntity<ApiResponse<Void>> handleValidationException() {
        return buildResponseEntity(ErrorCode.BAD_REQUEST);
    }

    /**
     * 捕获请求资源不存在异常
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNoResourceFoundException() {
        return buildResponseEntity(ErrorCode.NOT_FOUND);
    }

    /**
     * 统一捕获其他 ServletException
     */
    @ExceptionHandler(ServletException.class)
    public ResponseEntity<ApiResponse<Void>> handleServletException(ServletException e) {
        log.error("未考虑到的其他 ServletException：", e);
        return buildResponseEntity(ErrorCode.SYSTEM_ERROR);
    }

    /*
     * 其他需要单独处理的异常，应在此处追加对应的异常处理方法。
     * 特别注意异常之间的层次关系！
     */

    /**
     * 捕获非预期的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntimeException(RuntimeException e) {
        log.error("非预期的运行时异常：", e);
        return buildResponseEntity(ErrorCode.SYSTEM_ERROR);
    }

    /**
     * 捕获非预期的受检异常
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception e) {
        log.error("非预期的受检异常：", e);
        return buildResponseEntity(ErrorCode.SYSTEM_ERROR);
    }

    private ResponseEntity<ApiResponse<Void>> buildResponseEntity(ErrorCode errorCode) {
        return buildResponseEntity(errorCode, errorCode.getMessage());
    }

    private ResponseEntity<ApiResponse<Void>> buildResponseEntity(ErrorCode errorCode, String msg) {
        return ResponseEntity.status(toHttpStatus(errorCode))
                .body(ApiResponse.fail(errorCode, msg));
    }

    private HttpStatus toHttpStatus(ErrorCode errorCode) {
        return switch (errorCode) {
            case BAD_REQUEST -> HttpStatus.BAD_REQUEST;
            case UNAUTHORIZED -> HttpStatus.UNAUTHORIZED;
            case FORBIDDEN -> HttpStatus.FORBIDDEN;
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case SYSTEM_ERROR -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }
}
