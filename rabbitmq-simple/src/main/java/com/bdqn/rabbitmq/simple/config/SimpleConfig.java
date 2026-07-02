package com.bdqn.rabbitmq.simple.config;

import com.bdqn.rabbitmq.common.contants.RabbitConstants;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class SimpleConfig {

    @Bean
    public Queue simpleQueue() {
        // 方式1：使用构造函数（推荐）
        return new Queue(RabbitConstants.SIMPLE_QUEUE);

        // 方式2：使用 QueueBuilder（更灵活）
        // return QueueBuilder.durable(RabbitConstants.SIMPLE_QUEUE).build();
    }
}