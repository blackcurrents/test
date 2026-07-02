package com.bdqn.rabbitmq.common.contants;

/**
 * RabbitMQ 常量类 - 集中管理所有队列和交换机名称
 */
public class RabbitConstants {

    // ============ Simple 模式 ============
    public static final String SIMPLE_QUEUE = "simple.queue";

    // ============ Work 模式 ============
    public static final String WORK_QUEUE = "work.queue";

    // ============ Fanout 模式 ============
    public static final String FANOUT_EXCHANGE = "fanout.exchange";
    public static final String FANOUT_QUEUE_1 = "fanout.queue1";
    public static final String FANOUT_QUEUE_2 = "fanout.queue2";

    // ============ Direct 模式 ============
    public static final String DIRECT_EXCHANGE = "direct.exchange";
    public static final String DIRECT_QUEUE_1 = "direct.queue1";
    public static final String DIRECT_QUEUE_2 = "direct.queue2";
    public static final String DIRECT_ROUTING_KEY_1 = "orange";
    public static final String DIRECT_ROUTING_KEY_2 = "black";

    // ============ Topic 模式 ============
    public static final String TOPIC_EXCHANGE = "topic.exchange";
    public static final String TOPIC_QUEUE_1 = "topic.queue1";
    public static final String TOPIC_QUEUE_2 = "topic.queue2";
    public static final String TOPIC_ROUTING_KEY_1 = "*.orange.*";
    public static final String TOPIC_ROUTING_KEY_2 = "*.*.rabbit";

    // ============ 通用常量 ============
    public static final String DEFAULT_ENCODING = "UTF-8";
}