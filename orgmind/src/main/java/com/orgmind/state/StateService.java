package com.orgmind.state;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 实体状态服务:状态转移的幂等 upsert。
 */
@Service
public class StateService {

    private final StateEntityRepository repository;

    public StateService(StateEntityRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void upsert(Long tenantId, String entityType, String entityKey, String status, String payload) {
        Long tenant = tenantId == null ? 0L : tenantId;
        Optional<StateEntity> existing = repository.findByTenantIdAndEntityTypeAndEntityKey(tenant, entityType, entityKey);
        if (existing.isPresent()) {
            existing.get().transition(status, payload);
        } else {
            repository.save(StateEntity.of(tenant, entityType, entityKey, status, payload));
        }
    }
}
