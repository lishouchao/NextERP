package com.orgmind.projector;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orgmind.ingest.EventEnvelope;

/**
 * 投影派发器:按事件类型路由到已注册的投影器。
 *
 * <p>未接线的事件仅记账不投影(W3–4 逐步补齐 MM/PP),
 * 事件账本保留全量,后续可重放补投影。</p>
 */
@Component
public class ProjectorDispatcher {

    private static final Logger log = LoggerFactory.getLogger(ProjectorDispatcher.class);

    private final List<Projector> projectors;
    private final ObjectMapper objectMapper;

    public ProjectorDispatcher(List<Projector> projectors, ObjectMapper objectMapper) {
        this.projectors = projectors;
        this.objectMapper = objectMapper;
    }

    public void dispatch(EventEnvelope envelope) {
        try {
            JsonNode payload = objectMapper.readTree(envelope.payloadJson());
            boolean routed = false;
            for (Projector projector : projectors) {
                if (projector.supports(envelope.eventType())) {
                    projector.apply(envelope, payload);
                    routed = true;
                }
            }
            if (!routed) {
                log.debug("事件暂无投影器(仅记账): {}", envelope.eventType());
            }
        } catch (Exception e) {
            throw new ProjectionException("投影失败: " + envelope.eventType(), e);
        }
    }

    /** 投影失败(触发事务回滚与消息重投) */
    static class ProjectionException extends RuntimeException {
        ProjectionException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
