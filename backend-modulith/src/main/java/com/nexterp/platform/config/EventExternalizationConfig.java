package com.nexterp.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.modulith.events.EventExternalizationConfiguration;
import org.springframework.modulith.events.RoutingTarget;

/**
 * 领域事件外化配置(OrgMind 接入通道)
 *
 * <p>将 com.nexterp.business 包下的全部业务事件外化到 RabbitMQ,
 * 供 OrgMind(组织智能平台)等外部系统消费。仅做事件路由,不含业务逻辑;
 * 业务模块对此无感知(不需要 @Externalized 注解)。</p>
 *
 * <p>消息格式:JSON(Jackson),header __TypeId__ = 事件全限定类名。</p>
 */
@Configuration
public class EventExternalizationConfig {

    /** 外化事件交换机(OrgMind 消费) */
    public static final String EXTERNAL_EVENT_EXCHANGE = "nexterp.events";

    @Bean
    EventExternalizationConfiguration eventExternalizationConfiguration() {
        return EventExternalizationConfiguration.externalizing()
                .selectByPackage("com.nexterp.business")
                .routeAllByType(type -> RoutingTarget.forTarget(EXTERNAL_EVENT_EXCHANGE)
                        .andKey(type.getName()))
                .build();
    }
}
