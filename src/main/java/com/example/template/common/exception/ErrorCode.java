package com.example.template.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 业务错误码
 *
 * @since 2026/12/5
 */
@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    BAD_REQUEST(40000, "请求参数错误"),
    UNAUTHORIZED(40100, "未登录"),
    FORBIDDEN(40300, "无权限"),
    NOT_FOUND(40400, "请求数据不存在"),
    SYSTEM_ERROR(50000, "系统内部错误");

    private final int code;
    private final String message;
}
