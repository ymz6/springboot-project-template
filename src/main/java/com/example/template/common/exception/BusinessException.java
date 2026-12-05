package com.example.template.common.exception;

import lombok.Getter;

/**
 * 业务异常
 *
 * @since 2026/12/5
 */
@Getter
public class BusinessException extends RuntimeException {
    private final ErrorCode errorCode;

    private BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * 构建带有自定义提示信息的业务异常
     *
     * @param errorCode 业务错误码
     * @param msg 自定义提示信息
     * @return BusinessException
     */
    public static BusinessException of(ErrorCode errorCode, String msg) {
        return new BusinessException(errorCode, msg);
    }

    /**
     * 构建使用业务错误码内置的提示信息的业务异常
     *
     * @param errorCode 业务错误码
     * @return BusinessException
     */
    public static BusinessException of(ErrorCode errorCode) {
        return new BusinessException(errorCode, errorCode.getMessage());
    }
}
