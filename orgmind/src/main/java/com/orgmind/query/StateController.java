package com.orgmind.query;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.orgmind.state.StateEntity;
import com.orgmind.state.StateEntityRepository;

/**
 * 实体状态查询 API(M0 最小查询面,驱动驾驶舱)
 */
@RestController
@RequestMapping("/api/state")
public class StateController {

    private final StateEntityRepository repository;

    public StateController(StateEntityRepository repository) {
        this.repository = repository;
    }

    /** 按实体类型查询状态列表,可按状态过滤 */
    @GetMapping("/{entityType}")
    public List<StateEntity> byType(@PathVariable String entityType,
            @RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            return repository.findTop200ByEntityTypeAndStatusOrderByUpdatedAtDesc(entityType, status);
        }
        return repository.findTop200ByEntityTypeOrderByUpdatedAtDesc(entityType);
    }
}
