package com.orgmind.state;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 实体状态仓储
 */
public interface StateEntityRepository extends JpaRepository<StateEntity, Long> {

    Optional<StateEntity> findByTenantIdAndEntityTypeAndEntityKey(Long tenantId, String entityType, String entityKey);

    List<StateEntity> findTop200ByEntityTypeOrderByUpdatedAtDesc(String entityType);

    List<StateEntity> findTop200ByEntityTypeAndStatusOrderByUpdatedAtDesc(String entityType, String status);
}
