/**
 * 成本滚算引擎 —— BOM 展开三层滚算(材料/工时/归集,CKIS 形态快照)
 * 经业务模块根包 Facade 读 BOM/工艺/价格;不 import 业务内部包
 *
 * 类型: CLOSED
 * 依赖: shared, supply(根 Facade), production(根 Facade)
 */
@ApplicationModule(displayName = "成本滚算引擎", allowedDependencies = {"shared", "supply", "production"})
package com.nexterp.engine.costing;

import org.springframework.modulith.ApplicationModule;
