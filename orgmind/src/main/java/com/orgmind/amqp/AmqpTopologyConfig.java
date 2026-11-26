package com.orgmind.amqp;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * AMQP 拓扑声明
 *
 * <p>生产端(NextERP)将业务事件发布到交换机 nexterp.events,
 * 路由键为事件全限定类名;此处声明持久化队列并按前缀绑定全部业务事件。</p>
 */
@Configuration
public class AmqpTopologyConfig {

    @Value("${orgmind.amqp.exchange:nexterp.events}")
    private String exchange;

    @Value("${orgmind.amqp.queue:orgmind.events}")
    private String queue;

    @Value("${orgmind.amqp.binding-key:com.nexterp.business.#}")
    private String bindingKey;

    @Bean
    public Declarables orgmindTopology() {
        TopicExchange topicExchange = new TopicExchange(exchange, true, false);
        Queue durableQueue = QueueBuilder.durable(queue).build();
        return new Declarables(
                topicExchange,
                durableQueue,
                BindingBuilder.bind(durableQueue).to(topicExchange).with(bindingKey));
    }
}
