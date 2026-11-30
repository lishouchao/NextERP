/**
 * 定价引擎 —— 配置驱动的条件技术(SAP 条件技术 NextERP 化)
 * 四件套:配置表(条件类型/存取序列/定价过程) + 执行器 + KONV 式快照 + 业务侧事件
 *
 * 类型: CLOSED
 * 依赖: shared
 */
@ApplicationModule(displayName = "定价引擎", allowedDependencies = {"shared"})
package com.nexterp.engine.pricing;

import org.springframework.modulith.ApplicationModule;
