package com.orgmind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * OrgMind 组织智能平台内核
 *
 * <p>M0(组织状态模型):消费 NextERP 外化的领域事件,维护实体状态与指标。</p>
 *
 * @author OrgMind
 */
@SpringBootApplication
public class OrgMindApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrgMindApplication.class, args);
    }
}
