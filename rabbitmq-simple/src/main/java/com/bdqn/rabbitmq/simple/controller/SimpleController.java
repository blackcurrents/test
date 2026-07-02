package com.bdqn.rabbitmq.simple.controller;

import com.bdqn.rabbitmq.common.model.MessageBody;
import com.bdqn.rabbitmq.simple.producer.SimpleProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/simple")
@Slf4j
public class SimpleController {

    @Autowired
    private SimpleProducer simpleProducer;

    @GetMapping("/send")
    public String sendMessage(@RequestParam String msg) {
        log.info("接收到发送请求: {}", msg);
        simpleProducer.sendMessage(msg);
        return "消息已发送: " + msg;
    }

    @PostMapping("/sendJson")
    public String sendJsonMessage(@RequestBody MessageBody message) {
        log.info("接收到JSON消息发送请求: {}", message);
        simpleProducer.sendMessage(message);
        return "JSON消息已发送: " + message.getMessageId();
    }
}