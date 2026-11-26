package com.orgmind.query;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.orgmind.ingest.EventLog;
import com.orgmind.ingest.EventLogRepository;
import com.orgmind.state.StateMetric;
import com.orgmind.state.StateMetricRepository;

/**
 * 指标与事件流查询 API(M0 最小查询面)
 */
@RestController
@RequestMapping("/api")
public class MetricController {

    private final StateMetricRepository metricRepository;
    private final EventLogRepository eventLogRepository;

    public MetricController(StateMetricRepository metricRepository, EventLogRepository eventLogRepository) {
        this.metricRepository = metricRepository;
        this.eventLogRepository = eventLogRepository;
    }

    /** 指标查询:按 key(如 sd.backlog.amount) */
    @GetMapping("/metrics")
    public List<StateMetric> metrics(@RequestParam(required = false) String key) {
        if (key != null && !key.isBlank()) {
            return metricRepository.findTop200ByMetricKeyOrderByMetricKeyAsc(key);
        }
        return metricRepository.findAll();
    }

    /** 最近入湖事件(驾驶舱事件流) */
    @GetMapping("/events/recent")
    public List<EventLog> recentEvents() {
        return eventLogRepository.findTop200ByOrderByIngestedAtDesc();
    }
}
