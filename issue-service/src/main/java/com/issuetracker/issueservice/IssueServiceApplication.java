package com.issuetracker.issueservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class IssueServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IssueServiceApplication.class, args);
    }

    @Bean
    OpenAPI issueAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Issue Service")
                        .description("Issue Tracking Microservice")
                        .version("1.0"));
    }
}
