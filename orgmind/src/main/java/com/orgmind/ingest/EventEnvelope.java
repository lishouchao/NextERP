package com.orgmind.ingest;

/**
 * 事件信封(内部标准事件表示)
 *
 * @param eventType  事件全限定类名(来自消息 header __TypeId__)
 * @param eventId    业务事件标识(业务键或载荷摘要,用于幂等去重)
 * @param tenantId   租户(可能为空)
 * @param payloadJson 原始 JSON 载荷
 */
public record EventEnvelope(String eventType, String eventId, Long tenantId, String payloadJson) {
}
