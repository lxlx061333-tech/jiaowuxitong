package com.example.sprintboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("SprintMvc")
@MapperScan("MyBatis")
@ComponentScan("Lei")
@ComponentScan("Tool")
public class SprintbootApplication {
    public static void main(String[] args) {
        SpringApplication.run(SprintbootApplication.class, args);
    }

}
