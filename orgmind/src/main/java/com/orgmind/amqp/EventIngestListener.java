package com.orgmind.amqp;

import java.nio.charset.StandardCharsets;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orgmind.ingest.BusinessKeyExtractor;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.ingest.IngestService;

/**
 * RabbitMQ 事件消费入口
 *
 * <p>NextERP 经 Spring Modulith 事件外化发布业务事件:
 * JSON 载荷 + header __TypeId__(事件全限定类名)。</p>
 */
@Component
public class EventIngestListener {

    private static final Logger log = LoggerFactory.getLogger(EventIngestListener.class);

    private final IngestService ingestService;
    private final ObjectMapper objectMapper;

    public EventIngestListener(IngestService ingestService, ObjectMapper objectMapper) {
        this.ingestService = ingestService;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = "${orgmind.amqp.queue:orgmind.events}")
    public void onMessage(Message message) {
        String eventType = resolveEventType(message);
        String payload = new String(message.getBody(), StandardCharsets.UTF_8);

        EventEnvelope envelope = new EventEnvelope(
                eventType,
                BusinessKeyExtractor.extract(eventType, payload),
                resolveTenant(payload),
                payload);

        boolean fresh = ingestService.ingest(envelope);
        if (fresh) {
            log.debug("已入湖事件: {} / {}", eventType, envelope.eventId());
        } else {
            log.debug("重复事件已跳过: {} / {}", eventType, envelope.eventId());
        }
    }

    private String resolveEventType(Message message) {
        Map<String, Object> headers = message.getMessageProperties().getHeaders();
        for (String candidate : new String[] {"__TypeId__", "eventType", "type"}) {
            Object value = headers.get(candidate);
            if (value != null) {
                return value.toString();
            }
        }
        return "unknown";
    }

    private Long resolveTenant(String payload) {
        try {
            JsonNode node = objectMapper.readTree(payload).get("tenantId");
            return node == null || node.isNull() ? null : node.asLong();
        } catch (Exception e) {
            return null;
        }
    }
}
