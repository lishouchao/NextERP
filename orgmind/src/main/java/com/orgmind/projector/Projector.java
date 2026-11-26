package com.orgmind.projector;

import com.fasterxml.jackson.databind.JsonNode;
import com.orgmind.ingest.EventEnvelope;

/**
 * 事件投影器:把领域事件投影为实体状态转移与指标变化。
 *
 * <p>投影器必须幂等之外的失败可重试:异常抛出将使整个入湖事务回滚,
 * 由消息重投触发重试(重复事件由账本去重兜底)。</p>
 */
public interface Projector {

    /** 是否处理该事件类型(全限定类名) */
    boolean supports(String eventType);

    /** 应用事件:更新状态与指标 */
    void apply(EventEnvelope event, JsonNode payload);
}
