package com.example.template.common.response;

import com.example.template.common.exception.ErrorCode;

/**
 * API 统一响应实体
 *
 * @param code 状态码 请求成功时值为 0，否则为业务错误码中的 code
 * @param msg 提示信息
 * @param data 数据
 * @param <T> 数据的类型参数
 * @since 2026/12/5
 */
public record ApiResponse<T>(
        int code,
        String msg,
        T data
) {
    /**
     * 构建携带数据的成功响应
     *
     * @param data 数据
     * @return ApiResponse
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(0, "ok", data);
    }

    /**
     * 构建无需数据的成功响应
     *
     * @return ApiResponse
     */
    public static ApiResponse<Void> ok() {
        return ApiResponse.ok(null);
    }

    /**
     * 构建使用自定义提示信息的失败响应
     *
     * @param errorCode 业务错误码
     * @param msg 自定义提示信息
     * @return ApiResponse
     */
    public static ApiResponse<Void> fail(ErrorCode errorCode, String msg) {
        return new ApiResponse<>(errorCode.getCode(), msg, null);
    }

    /**
     * 构建使用业务错误码的内置提示信息的失败响应
     *
     * @param errorCode 业务错误码
     * @return ApiResponse
     */
    public static ApiResponse<Void> fail(ErrorCode errorCode) {
        return ApiResponse.fail(errorCode, errorCode.getMessage());
    }
}
