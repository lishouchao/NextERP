/**
 * MRP 引擎 —— 物料需求计划的纯计算核(SAP MRP NextERP 化,供需记录对模型)
 * 五件套:运行头 + 需求记录 + 供给记录 + 计划订单 + 预留(RESB)
 * 输入输出全 DTO,不 import 业务模块;业务模块(supply/production)负责编排
 *
 * 类型: CLOSED
 * 依赖: shared
 */
@ApplicationModule(displayName = "MRP引擎", allowedDependencies = {"shared"})
package com.nexterp.engine.mrp;

import org.springframework.modulith.ApplicationModule;
