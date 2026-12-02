package com.orgmind.projector;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.orgmind.state.StateEntity;
import com.orgmind.state.StateEntityRepository;

/**
 * 投影测试共用断言辅助(随测试上下文组件扫描装配)。
 */
@Component
public class TestStateSupport {

    @Autowired
    private StateEntityRepository repository;

    public void assertThatState(String type, String key, String status) {
        Optional<StateEntity> entity = repository.findByTenantIdAndEntityTypeAndEntityKey(1L, type, key);
        assertThat(entity).as("实体状态应存在: " + type + "/" + key).isPresent();
        assertThat(entity.get().getStatus()).isEqualTo(status);
    }
}
