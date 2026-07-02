package com.bdqn.rabbitmq.simple;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.bdqn.rabbitmq")
public class SimpleApplication {
    public static void main(String[] args) {
        SpringApplication.run(SimpleApplication.class, args);
        System.out.println("========================================");
        System.out.println("简单模式启动成功！");
        System.out.println("访问: http://localhost:8081/simple/send?msg=Hello");
        System.out.println("========================================");
    }
}