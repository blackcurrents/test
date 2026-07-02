package com.bdqn.rabbitmq.simple.consumer;

import com.bdqn.rabbitmq.common.contants.RabbitConstants;
import com.bdqn.rabbitmq.common.model.MessageBody;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SimpleConsumer {

    @RabbitListener(queues = RabbitConstants.SIMPLE_QUEUE)
    public void receiveMessage(MessageBody message) {
        log.info("========================================");
        log.info("【简单模式消费者】收到消息:");
        log.info("  消息ID: {}", message.getMessageId());
        log.info("  内容: {}", message.getContent());
        log.info("  发送时间: {}", message.getSendTime());
        log.info("  来源: {}", message.getSource());
        log.info("========================================");
    }
}
