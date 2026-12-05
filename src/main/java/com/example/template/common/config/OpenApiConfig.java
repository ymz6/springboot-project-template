package com.example.template.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 文档配置
 *
 * @since 2026/12/5
 */
@Configuration
public class OpenApiConfig {
    /**
     * 配置 OpenAPI 文档中的信息
     *
     * @return customOpenAPI
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // 设置标题、版本等信息
                .info(new Info()
                        .title("SpringBoot3 后端项目基础模板")
                        .version("0.0.1-SNAPSHOT")
                        .description("SpringBoot3 后端项目基础模板")
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
