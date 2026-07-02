package com.bdqn.rabbitmq.simple.producer;

import com.bdqn.rabbitmq.common.contants.RabbitConstants;
import com.bdqn.rabbitmq.common.model.MessageBody;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SimpleProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * 发送消息到简单队列
     */
    public void sendMessage(String content) {
        MessageBody message = MessageBody.of(content, "simple-producer");
        rabbitTemplate.convertAndSend(RabbitConstants.SIMPLE_QUEUE, message);
        log.info("消息发送成功 [队列: {}, 消息ID: {}, 内容: {}]",
                RabbitConstants.SIMPLE_QUEUE,
                message.getMessageId(),
                content);
    }

    /**
     * 发送消息（使用自定义消息体）
     */
    public void sendMessage(MessageBody message) {
        rabbitTemplate.convertAndSend(RabbitConstants.SIMPLE_QUEUE, message);
        log.info("消息发送成功 [队列: {}, 消息ID: {}, 内容: {}]",
                RabbitConstants.SIMPLE_QUEUE,
                message.getMessageId(),
                message.getContent());
    }
}