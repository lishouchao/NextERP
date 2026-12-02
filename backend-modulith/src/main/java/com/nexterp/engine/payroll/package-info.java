/**
 * 薪资计算引擎 —— 结构化估值特征(不用表达式 DSL)+ 运行目录状态机(HRPY_RGDIR 范式)
 * 纯计算核:输入输出全 DTO,不 import 业务模块;hrm 编排层经根包 Facade 供数
 *
 * 类型: CLOSED
 * 依赖: shared
 */
@ApplicationModule(displayName = "薪资引擎", allowedDependencies = {"shared"})
package com.nexterp.engine.payroll;

import org.springframework.modulith.ApplicationModule;
