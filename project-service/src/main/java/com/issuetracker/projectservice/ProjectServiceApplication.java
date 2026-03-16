package com.issuetracker.projectservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class ProjectServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectServiceApplication.class, args);
    }

    @Bean
    OpenAPI projectServiceOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Project Service")
                        .description("Project Microservice for Issue Tracking System")
                        .version("1.0"));
    }

}