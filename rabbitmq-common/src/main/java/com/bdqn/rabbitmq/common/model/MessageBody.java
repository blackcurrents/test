package com.bdqn.rabbitmq.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 统一消息体封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageBody {

    // 消息ID
    private String messageId;

    // 消息内容
    private String content;

    // 发送时间
    private LocalDateTime sendTime;

    // 消息来源
    private String source;

    // 自定义构建方法
    public static MessageBody of(String content, String source) {
        return new MessageBody(
                UUID.randomUUID().toString(),
                content,
                LocalDateTime.now(),
                source
        );
    }
}