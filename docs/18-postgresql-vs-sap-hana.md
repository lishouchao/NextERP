# PostgreSQL 与 SAP HANA 在 NextERP 负载下的差距

评估日期为 2026 年 12 月 3 日，NextERP 源码基线为 `a655dfe`。本文对比项目实际部署的 PostgreSQL 16 和 SAP HANA 数据库引擎。性能判断依据存储机制和项目访问路径，尚无两种数据库在同数据、同硬件、同并发条件下的实测结果。[NextERP 数据库部署配置](../deploy/docker/docker-compose.yml)

**建议继续使用 PostgreSQL 作为交易主库。** HANA 最值得研究的能力，是在交易持续写入时，对大量最新明细做压缩列扫描和多维聚合。NextERP 眼下有两类更直接的问题：MRP 逐物料往返数据库，会增加批量计算成本；试算平衡查询没有按传入的会计期间过滤，会改变数字的业务含义。第一项适合做查询实验，第二项需要先修正取数口径。[MRP 编排服务](../backend-modulith/src/main/java/com/nexterp/business/supply/application/service/MrpOrchestrationService.java) · [财务报表服务](../backend-modulith/src/main/java/com/nexterp/platform/report/service/FinancialReportService.java)

## 五类 ERP 负载

| 场景 | PostgreSQL 与 HANA 的能力差异 | 对 NextERP 的影响 |
|---|---|---|
| 逐笔交易与并发过账 | PostgreSQL 用行式存储、索引、事务和多版本并发控制支撑单据读写。HANA 同时支持行存和列存，列存将修改写入增量区，查询同时读取主区和增量区。两种架构都能承载交易。 | 当前没有证据表明 PostgreSQL 已限制开票或过账。已有自动记账路径缺少强制借贷平衡检查；无论使用哪种数据库，都要明确过账校验、重复事件处理和单据唯一性。[PG 并发控制](https://www.postgresql.org/docs/16/mvcc-intro.html) · [HANA 列存机制](https://help.sap.com/docs/HANA_CLOUD_DATABASE/f9c5015e72e04fffa14d7d4f7267d897/bd6e6be8bb5710149e34e14608e07b76.html) · [自动记账实现](../backend-modulith/src/main/java/com/nexterp/business/finance/application/service/FiAutoPostingService.java) |
| 跨年明细与多维汇总 | 当凭证行有几十个字段，而报表只需公司、期间、科目、利润中心和金额时，HANA 压缩列存可以集中读取所需列。PostgreSQL 可用索引、分区裁剪和并行查询缩小工作量。随着分析维度和组合增加，索引、执行计划与预汇总策略需要一起评估。 | 用跨公司、跨期间的明细按“产品 × 客户 × 利润中心”重算毛利，能更好地检验差距。实验前须确认一笔交易在各维度归属正确。[PG 分区裁剪](https://www.postgresql.org/docs/16/ddl-partitioning.html) · [PG 并行查询](https://www.postgresql.org/docs/16/parallel-query.html) · [HANA 列存](https://help.sap.com/docs/HANA_CLOUD_DATABASE/f9c5015e72e04fffa14d7d4f7267d897/bd6e6be8bb5710149e34e14608e07b76.html) |
| 交易与实时分析并行 | PostgreSQL 可以直接查询当前事务快照可见的已提交明细，也可用物化视图加速固定报表，后者的新鲜度取决于刷新。HANA 查询同时读取列存主区和增量区，增量合并会消耗 CPU 和内存。 | 在月结汇总运行期间，同时测量订单保存延迟与新凭证出现在财务报表中的时间。单查一条报表 SQL 会漏掉业务人员最关心的写入等待。[PG 物化视图](https://www.postgresql.org/docs/16/rules-materializedviews.html) · [HANA 增量合并](https://help.sap.com/docs/hana-cloud-database/sap-hana-cloud-sap-hana-database-administration-guide/delta-merge-operation) |
| 计算下推与指标复用 | 两者都能在数据库执行连接、过滤和聚合。HANA Calculation View 可把属性、度量与计算组合成可供多个分析应用消费的模型。PostgreSQL 可以用 SQL、视图和函数实现业务公式，指标版本、权限和消费接口需要由项目组织。 | 为 NextERP 与 OrgMind 统一净销售额定义，包括折扣、冲销、币种和会计期间。否则两个系统即使都算得快，也可能给出不同数字。[HANA Calculation View](https://help.sap.com/docs/hana-cloud-database/sap-hana-cloud-sap-hana-database-modeling-guide-for-sap-business-application-studio/92143ac2a1c5460688c5a7177b49e0fd.html) |
| 恢复、维护与投入 | PostgreSQL 支持 WAL 归档和时间点恢复，需要维护索引、统计信息和旧行版本。HANA 以保存点和重做日志持久化数据，还需为列存和增量合并规划资源。总成本取决于数据规模、服务等级、部署方式和团队能力。 | 从备份恢复一个已过账期间，记录恢复耗时，核对凭证、未清项与下游事件消费结果。现有部署清单不足以证明恢复目标已达成。[PG 时间点恢复](https://www.postgresql.org/docs/16/continuous-archiving.html) · [PG 日常维护](https://www.postgresql.org/docs/16/routine-vacuuming.html) · [HANA 持久化与恢复](https://help.sap.com/docs/SAP_HANA_PLATFORM/6b94445c94ae495c83a19646e7c3fd56/4a9a3970fb634a319f32bb76e1c59dd5.html) |

## 下一轮实验

1. **测 MRP 的数据库往返。** 固定租户、工厂、物料和供需数据，在 PostgreSQL 上比较现有逐物料读取与批量读取。先核对采购申请、计划单和缺口数量，再记录 SQL 次数、读取行数及整批耗时。这组实验能判断当前瓶颈有多少来自应用访问方式。[MRP 主循环](../backend-modulith/src/main/java/com/nexterp/business/supply/application/service/MrpOrchestrationService.java)
2. **测持续过账时的期间报表。** 使用同一份凭证明细、相同权限与会计口径，保持过账并发，逐步增加期间跨度和分析维度。一起记录报表耗时、订单保存 P95 延迟、新凭证可见时间以及资源成本。若加入 HANA 或独立列存方案，沿用同一组输入和验收数字。
3. **以一笔跨期间冲销核对结果。** 在 A 公司开票过账，重复投递一次事件，再于次月冲销。核对 A 公司两期金额、重复投递后的余额和 B 公司余额。只有候选方案返回一致结果，延迟与资源数字才有可比性。

在完成这些实验前，优先投入统一凭证行与期间口径、减少不必要的数据库往返、验证恢复能力。若在目标交易并发下，经过这些改进的 PostgreSQL 仍不能满足报表时效，再比较原生汇总、独立分析库和 HANA 的投入与收益。
