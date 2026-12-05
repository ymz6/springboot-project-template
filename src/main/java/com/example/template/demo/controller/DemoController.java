package com.example.template.demo.controller;

import cn.hutool.core.util.IdUtil;
import com.example.template.common.response.ApiResponse;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 一个简单的示例 Controller
 *
 * @since 2026/12/5
 */
@Tag(name = "demo")
@Slf4j
@RestController
public class DemoController {
    @GetMapping("/hello")
    public ApiResponse<DemoResp> hello() {
        return ApiResponse.ok(new DemoResp(IdUtil.getSnowflakeNextId(), LocalDateTime.now()));
    }

    @GetMapping("/{id}")
    public ApiResponse<Void> getId(
            @PathVariable
            @Parameter(schema = @Schema(type = "string", format = "int64"))
            Long id
    ) {
        log.info("收到的id 为 {}", id);
        return ApiResponse.ok();
    }

    public record DemoResp(
            @JsonSerialize(using = ToStringSerializer.class)
            @Schema(type = "string", format = "int64")
            Long id,
            LocalDateTime now
    ) {
    }
}