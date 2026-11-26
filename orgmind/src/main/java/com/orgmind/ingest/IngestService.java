package com.orgmind.ingest;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.orgmind.projector.ProjectorDispatcher;

/**
 * 事件入湖服务:幂等写入事件账本,并派发给投影器。
 *
 * <p>同一事务内完成记账与投影:投影失败则整体回滚(含账本),
 * 消息重投后可重试;重复事件直接跳过(A4 幂等验收)。</p>
 */
@Service
public class IngestService {

    private final EventLogRepository eventLogRepository;
    private final ProjectorDispatcher projectorDispatcher;

    public IngestService(EventLogRepository eventLogRepository, ProjectorDispatcher projectorDispatcher) {
        this.eventLogRepository = eventLogRepository;
        this.projectorDispatcher = projectorDispatcher;
    }

    /**
     * @return true = 新事件(已记账并投影);false = 重复事件(已跳过)
     */
    @Transactional
    public boolean ingest(EventEnvelope envelope) {
        if (eventLogRepository.existsByEventTypeAndEventId(envelope.eventType(), envelope.eventId())) {
            return false;
        }
        eventLogRepository.save(EventLog.of(envelope));
        projectorDispatcher.dispatch(envelope);
        return true;
    }
}
