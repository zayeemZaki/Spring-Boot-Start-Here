package com.example.ex_11_1.configuration;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.example.ex_11_1.proxy")
public class ProjectConfig {
}
