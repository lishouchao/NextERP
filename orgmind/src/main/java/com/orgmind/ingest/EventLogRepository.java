package com.orgmind.ingest;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 事件账本仓储
 */
public interface EventLogRepository extends JpaRepository<EventLog, Long> {

    boolean existsByEventTypeAndEventId(String eventType, String eventId);

    List<EventLog> findTop200ByOrderByIngestedAtDesc();
}
