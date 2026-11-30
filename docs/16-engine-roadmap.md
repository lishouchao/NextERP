# 16. NextERP 引擎补全路线图 —— 达到并超越 S/4HANA 对应模块

> 版本:v0.1(2026-11-27)
> 性质:路线图 / 引擎规划
> 前置:[15-nexterp-vs-s4hana-gap.md](15-nexterp-vs-s4hana-gap.md)(差距评估:"骨架完整、引擎缺失")、[14-orgmind-m0-tech-plan.md](14-orgmind-m0-tech-plan.md)(OrgMind M0 已交付)
> 数据来源:backend-modulith 代码实况扫描 + [research/sap-database/](../research/sap-database/README.md)(约 1500 张逐表结构研究)
> 已拍板决策(2026-11-27):①范围 = 现有 6 模块(SD/MM/PP/FI/CO/HR),QM/PM/PS/TR 明确放弃;②超越维度 = 配置驱动引擎 + 中国本土化 + AI 互哺;③本文件为路线图,规划完成前不开工写代码;④OrgMind 并行互哺
> 状态:已规划

---

## 1. 总体策略:配置驱动的六引擎

### 1.1 什么是"引擎"

SAP S/4HANA 的复杂度大头不在表的数量,而在**配置驱动的计算引擎**(T001~T09X 定制表簇是它们的配置面)。NextERP 当前 Service 硬编码,本质是缺了引擎的三要素:

| # | 要素 | 说明 | 当前状态 |
|---|------|------|---------|
| ① | **规则外置为配置数据** | 条件表/参数表/特征表,规则是数据不是代码 | 缺失(规则写死在 Service) |
| ② | **通用执行器** | 不认识任何具体客户规则,只执行配置 | 缺失(previewPricing 半硬编码) |
| ③ | **计算快照落表** | 结果可追溯、可重算、可审计 | 部分具备(凭证已有,定价无快照) |

### 1.2 六引擎总纲

| 引擎 | 主责模块 | 对标 SAP | 现状一句话 |
|------|---------|---------|-----------|
| E-P 定价引擎 | SD | T685/T682/T683/KONV | SdCondition 已是 KONP 形态,过程不可配置 |
| E-M MRP 引擎 | MM | MARC/PLAF/RESB/PPH_* | MmMaterialPlant 参数面纯存储无消费者 |
| E-B BOM 展开+成本滚算 | PP+CO | MAST/STPO/CKIS | ProRoutingDetail 四费率"只缺乘法" |
| E-S CO 结算与分摊 | CO | COEP/COBRA/COBRB | CoSettlementRule 有规则无执行 |
| E-PY 薪资计算引擎 | HR | T512W/HRPY_RGDIR | HrWageType.calcFormula 无解析器 |
| E-FA AR/AP+平行账 | FI | ACDOCA(RLDNR)/BSID | FiJournalEntryItm 维度齐,无未清项子账簿 |

**引擎 × 模块关系**(事件流即 OrgMind 互哺面):

```
SD 订单 ──E-P定价──▶ 净价 ──▶ E-FA 自动记账
SD 需求 ──┐
MM 库存 ──┼──E-M MRP──▶ 采购申请/计划订单 ──▶ PP 生产订单
PP 订单 ──┘
PP BOM+Routing ──E-B 滚算──▶ 标准成本 ──▶ CO 成本对象
CO 订单/成本中心 ──E-S 结算──▶ CO 行项目 ──▶ FI 过账
HR 员工+工资类型 ──E-PY 计算──▶ 薪资结果 ──▶ E-FA 过账
```

### 1.3 组织方式

- 引擎作为**横切组件**归属新包 `engine/`(`engine/pricing`、`engine/mrp`、`engine/costing`、`engine/settlement`、`engine/payroll`、`engine/accounting`),模块保留业务编排;
- 每个引擎交付**四件套模板**(E1 先立范式,后续引擎照此复制):`配置表 + 执行器 + 快照落表 + 领域事件`;
- Spring Modulith 边界:引擎包用 `package-info.java` 固化,与 business 模块的依赖关系纳入 ModularityTest。

### 1.4 三个超越维度的定义与衡量

| 维度 | 定义 | 衡量标准 |
|------|------|---------|
| **配置驱动** | 客户规则零代码交付 | 验收命题式:新增定价规则/分摊循环/工资类型,不改一行 Java 仅配置即生效(§5.1) |
| **中国本土化** | 中式财务/人力深度 | 清单完成度:个税/五险一金/中式凭证/金税预留/本土报表(§5.2) |
| **AI 互哺** | ERP→OrgMind 结构化事件流 | 每引擎事件数与 OrgMind 投影覆盖数(§5.3) |

### 1.5 不追平原则

承接 docs/15 分层结论:**覆盖率不设 1062 表目标**。终点定义 = 六引擎闭环 + 三维度差异化,而非全功能对齐。QM/PM/PS/TR 永久放弃(§6)。

---

## 2. 引擎设计

每节四段式:**目标(SAP 对标)→ 现状资产 → 设计要点(SAP 模式 NextERP 化,不照抄表)→ 事件与 OrgMind 互哺**。

### 2.1 E-P 定价引擎(SD)

**目标**:对标 SAP 条件技术三层结构——条件类型层(T685)、存取序列层(T682/T682I)、定价过程层(T683/T683S),凭证定价快照 KONV(72 字段,每行带 STUNR 步骤号)。

**现状资产**:
- `sales/domain/model/SdCondition.java` 已是 KONP 形态:conditionType(PR00/K004/KF00/MWST)、calculationType(A/B/C)、validFrom/validTo、salesOrg/distributionChannel/customer/material 维度——**直接升级为条件记录表,推倒重来**;
- `SdConditionService.previewPricing` 半硬编码(固定顺序 PR00→K004→KF00,税率硬编码 0.13),骨架可保留为执行器雏形。

**设计要点**:
1. **四张新表**(配置面):条件类型定义表(对标 T685:类型/存取序列引用/计算类型/类别/统计标志)、存取序列表(对标 T682/T682I:序列→维度组合顺序)、定价过程步骤表(对标 T683S:过程/步骤号/条件类型/小计)、凭证定价快照表(对标 KONV:单据号/行号/步骤号/条件值/来源条件记录 ID/统计标志);
2. **存取序列通用匹配器**:用"维度→检索条件"的元数据驱动检索替代 SAP 的 access 码,匹配器不理解任何具体维度含义;
3. **税率走配置**:MWST 条件记录驱动,废除 `new BigDecimal("0.13")` 硬编码;
4. **快照行带步骤号 + 来源条件 ID**:定价结果可复算(同 SAP KONV 设计意图);
5. 定价过程确定链:客户主数据(对标 KNVV.KALKS)→ 单据类型 → 订单头,逐级覆盖。

**事件与互哺**:`PricingDetermined`(订单级,含条件明细数组)→ OrgMind 毛利率、折扣画像、价格异常检测。

### 2.2 E-M MRP 引擎(MM)

**目标**:对标 MARC 物料×工厂 MRP 参数面、PLAF 计划订单、RESB 预留;S/4 MRP Live 的 **PPH_DEMAND/PPH_SUPPLY 供需记录对**模型(把计算从逐层临时表改为按需物化的供需记录)。

**现状资产**:
- `supply/domain/model/MmMaterialPlant.java` MRP 字段齐全(mrpType/mrpController/lotSizeProcedure/minLotSize/maxLotSize/safetyStock/reorderPoint/plannedDelivTime/procurementType)——**纯存储,零消费者**;
- `MmStock` 粒度够(material/plant/sloc 三级库存量),但无在途/预留/需求量。

**设计要点**:
1. **供需记录对模型**(S/4 PPH_* 化,而非传统净需求黑盒):需求记录(SD 需求/PP 相关需求/安全库存缺口)+ 供给记录(现有库存/在途采购单/计划订单),按日期序展开覆盖天数——每条供需独立落表,可解释、可增量;
2. **预留实体落表**(对标 RESB):订单/BOM 展开对库存的占用量,先于 MRP 本身存在;
3. **批量策略**:策略接口 + 配置表(exact/min/max/fixed 四种起步),new 策略类不如注册策略 Bean;
4. **MmMaterialPlant 字段零改动直接消费**:参数面已齐,缺的只是运行时;
5. MRP Run:按 mrpController 分组异步执行(仿 SAP MRP 控制员批次),产出采购申请(自动触发,替代手动 createPurchaseReq)与计划订单。

**事件与互哺**:`MrpRunCompleted`(run 级统计)、`RequisitionAutoCreated`(单据级)→ OrgMind 缺料风险指数、库存健康度、提前期画像。

### 2.3 E-B BOM 展开 + 成本滚算(PP+CO)

**目标**:对标 CKIS 成本行项目(行类别 TYPPS M/B/E/L、估算身份五元组:核算类型/成本日期/版本/估值变式、ELEMT 成本组件拆分)与 STPO 的 BOM 行三要素(废品率/生效期/变更号)。

**现状资产**:
- `ProBomDetail` 已有 scrapRate/effectiveStartDate/EffectiveEndDate/isKeyComponent/substituteGroup——**BOM 行三要素齐**;
- `ProRoutingDetail` 已有 standardManHours/standardMachineHours + **四个费率字段**(laborRate/machineRate/variableOverheadRate/fixedOverheadRate)——**工时×单价只缺乘法**;
- `CoCostEstimate/CoCostComponent` 已有 fixed/variable 拆分,与 Routing 无代码联动。

**设计要点**:
1. **递归 BOM 展开器**:替代组择优规则、生效期切片(按订单日期取有效版本)、废品率放大系数(逐层累计);
2. **三层滚算**:材料层(BOM×标准价)→ 工时层(Routing×费率,四个费率字段直接乘)→ 归集层(逐层汇总 fixed/variable 到成本组件,复用 CoCostComponent);
3. **估算身份窄版**:核算类型 + 成本日期 + 版本(不做 SAP 五元组全量,估值变式后补),同一物料多版本成本并存;
4. **生产订单展开**:ProProductionOrderService 创建时自动展开 BOM 生成明细(替代手工录入),明细行回链 BOM 节点。

**事件与互哺**:`CostEstimateReleased`(物料级,含料工费结构)→ OrgMind 单位成本趋势、料工费占比、成本异常预警。

### 2.4 E-S CO 结算与分摊(CO)

**目标**:对标 COEP 行项目流(OBJNR 22 位统一对象号 + VRGNG 业务交易 + PAROB1 对手对象)与结算配置簇 TKB1A(结算配置文件)→ TKB5A(分配结构)→ COBRA/COBRB(规则行:百分比/当量/金额/有效期)。

**现状资产**:
- `CoSettlementRule` 已有 receiverType/percentage/amount/costElement/validFrom/validTo——规则存储齐;
- `CoPaDimension` 是特性元数据模型,**天然面向配置驱动**;
- `CoCostComponent` 有 fixed/variable 拆分。

**设计要点**:
1. **先落 CO 行项目流**(docs/15 判定的核心缺口):统一 CO 行项目表,字段含对象号(统一对象号规则:类型前缀+主键拼接)、业务交易(订单结转/作业分摊/成本中心分摊)、值类型(实际/计划/结算)、对手对象——CO 一切动作落同一张表,这是后续所有 CO 计算的地基;
2. **结算规则执行器**:按内部订单/生产订单的结算规则展开为规则行执行,产出结算 CO 行项目 + FI 过账(与 E-FA 联动);
3. **分摊循环配置化**:发送方→接收方→追踪因子(比例/金额/作业量)三段配置,循环执行器逐段执行;SAP TKSIS/TKES 分摊循环表 research 未收录,按 COEP/COBRB 概念自研;
4. **CoPaDimension 落地为获利段生成器**:按维度元数据自动生成获利段键值对。

**事件与互哺**:`SettlementExecuted`(对象级)、`AllocationCycleCompleted`(循环级)→ OrgMind 成本对象盈亏、期间费用结构。

### 2.5 E-PY 薪资计算引擎(HR)

**目标**:对标 T512W 工资类型特征(GVBLA/GVALA/GVPRO 估值基准:引用其他工资类型×百分比 + VKLAS 处理类串)、T503/T500L 分组维度、HRPY_RGDIR 运行目录(释放状态/修正运行)。

**现状资产**:
- `HrWageType` 已有 calcType/fixedAmount/ratio/calcFormula/isTaxable/isSocialBase/isFundBase/dcIndicator——**估值字段有,结构待立**;
- `TimeValidEntity`(validFrom/validTo)已在 HrmOrgObject/IT 系列落地,时效追溯范式现成;
- PA0224(个税专项扣除 DED01-07)/PA0591/0592(五险一金)本土化模型位已有对应实体。

**设计要点**:
1. **结构化估值特征,不用表达式 DSL**(刻意决策):calcFormula 字符串解析是激进方案——改用**结构化字段 + 运算符枚举**(基准工资类型引用 × 系数 + 运算符),配置门槛与排查难度都可控;SAP T512W 本身就是结构化特征而非脚本引擎;
2. **工资类型估值链**:计算顺序由"依赖的工资类型"拓扑排序,支持累进(基数=前序结果);
3. **运行目录状态机**(对标 HRPY_RGDIR):批次/期间/员工 → 释放→试算→确认→修正运行,每次运行产物按(员工×期间×序号)寻址;
4. **薪资项行表**:结果不再扁平列(HrmPayrollResult vs HrPayrollResult 双实体收敛后),每个工资类型一行——本土化项(个税专项扣除/五险一金)天然是行;
5. **本土化算例包**:个税累进(年度综合所得税率表版本化)+ 五险一金(基数上下限×地区费率表)作为引擎验收算例。

**事件与互哺**:`PayrollRunCompleted`(批次级,按人聚合,**敏感字段脱敏后外化**)→ OrgMind 人力成本结构、编制 vs 实际成本。

### 2.6 E-FA AR/AP + 平行账(FI)

**目标**:对标 ACDOCA 三个可移植机制(见 nexterp-vs-s4hana-fi-co.md):①RLDNR 账簿维度作第一主键位(扩展账不复制数据);②PREC_*/SRC_* 前身链;③BSID 式未清项独立落表。

**现状资产**:
- `FiJournalEntryItm` 维度齐备(costCenter/profitCenter/internalOrder/project/businessArea/segment/tax/清账字段/五类辅助核算)——**未清项所需的字段全在**;
- 5 个跨模块自动记账监听器(FiSd*/FiMm*)运转中,但科目硬编码(借 1122/贷 2202)。

**设计要点**:
1. **未清项独立子账簿**(对标 BSID/BSIK):AR/AP 开项表——凭证行引用 + 清账状态 + 到期日,**不复制金额**(引用 FiJournalEntryItm 主键);清账动作更新清账字段;账龄分析直接查子账簿(替代全表扫行项目);
2. **账簿为行级维度字段**(不建独立表):journalEntryItm 加 ledgerId,默认"主账";平行账场景(中国准则/IFRS)按准则插行或双行;
3. **自动记账配置化**(废除科目硬编码):业务事件 → 记账码 → 科目确定规则的配置表,监听器查配置生成凭证——SD Billing/GR/IR/GI 四个监听器全部改造;
4. **双口径收敛规则**:companyCode(String)为唯一口径(财务域),companyId(Long)仅存留于 FiAccountBalance 迁移后废弃;
5. 精度约定:金额 BigDecimal + currencyCode + exchangeRate 三元组已有,沿用。

**事件与互哺**:`OpenItemCleared`(开项级)、`JournalEntryPosted`(已有,补维度)→ OrgMind 应收账龄、回款风险、现金流预测输入。

---

## 3. 前置收敛(引擎的地基)

所有引擎开工前必须完成,否则配置表会复制双轨混乱:

### 3.1 组织主数据三件套(最便宜,最先做)

| 主数据 | 对标 | 关键点 |
|--------|------|--------|
| 公司代码 | T001(BUKRS/WAERS/KTOPL/PERIV) | 币种/科目表/财年变式关联 |
| 利润中心 | CEPC(PRCTR/KOKRS/**DATBI 日期段**/NPRCTR 后继) | **主数据带有效期**的标准范式 |
| 控制范围 | TKA01(KOKRS/WAERS/ERKRS) | CO 所有对象的容器 |

均带有效期段(继承 TimeValidEntity)+ 校验服务 + 组织层级关系。

### 3.2 双轨收敛

- **Fin/Fi 财务轨**:FiJournalEntry 为主轨;FinVoucher 中式凭证头**保留**(凭证字/审批是中国特色);FinAccount 科目树迁入 FiChartOfAccounts 层级;FinAccountingPeriod 统一为唯一期间表(Fi 轨无期间实体,无重复);Fin 轨其余实体只读退役;
- **Hrm/Hr 薪资轨**:HrmPayrollResult(扁平列)与 HrPayrollResult(批次)合并为单轨 + 薪资项行表(为 E-PY 铺路);
- 迁移策略:**只读双写观察** → 校验对平 → 切主轨,不直接删表。

### 3.3 口径与约定

- companyCode(String)为财务/CO 域唯一口径(§2.6 第 4 点);
- 多租户:引擎配置表统一继承 TenantAwareEntity(tenantId 字段式,与现有 TenantContext 一致);
- 引擎配置表的版本化:生效期(validFrom/validTo)统一沿用 TimeValidEntity 范式,配置变更不断历史单据。

---

## 4. 分阶段里程碑

| 阶段 | 内容 | 验收标准 | OrgMind 侧验收 |
|------|------|---------|---------------|
| **M0.5 收敛期** | §3 全部前置项 | 三件套主数据可用且带有效期校验;Fin 轨只读退役(双写观察);companyCode 口径唯一;现有 SD→FI 链路回归通过 | 主数据三件套入 OrgMind 本体;投影不中断 |
| **E1 定价引擎** | §2.1 全部 | 换定价过程仅改配置数据;previewPricing 与下单定价同源;税率零硬编码(全模块 grep 无 0.13);KONV 式快照可复算 | `PricingDetermined` 投影器上线:毛利率指标 |
| **E2 MRP+PP** | §2.2 + §2.3 | 跑 MRP 自动产生采购申请/计划订单;预留占用量落表;生产订单自动展开 BOM;成本滚算与订单成本联动 | `MrpRunCompleted`/`CostEstimateReleased` 投影:缺料风险、单位成本趋势 |
| **E3 FI/CO** | §2.6 + §2.4 | 四个自动记账监听器配置化;未清项账龄可查;CO 行项目流落地;结算循环可执行 | `OpenItemCleared`/`SettlementExecuted` 投影:应收账龄、成本对象盈亏 |
| **E4 薪资引擎** | §2.5(可与 E2/E3 **并行**) | 工资类型估值链可配置;运行目录状态机完整(含修正运行);个税/五险一金算例通过 | `PayrollRunCompleted` 投影:人力成本结构(脱敏) |

**依赖逻辑**:
- M0.5 是所有引擎的地基(主数据校验 + 口径唯一);
- **E1 定序第一**:与库存/成本零耦合(最独立),且要为 E3 的开票记账提供定价金额源;同时承担"四件套模板"范式的建立(配置表+执行器+快照+事件),后续引擎照此复制;
- E2 的成本滚算产出是 E3 CO 结算的输入(生产成本待结算对象);
- E4 无引擎间依赖(仅依赖 M0.5 的组织主数据与薪资轨收敛),可与 E2/E3 并行。

---

## 5. 超越维度落实

### 5.1 配置驱动:命题式验收

每引擎的配置驱动性用统一命题验收:**"客户要改规则 → 不改一行 Java、不改前端,仅配置数据(生效后新单据按新规则)即生效"**:

| 引擎 | 命题用例 |
|------|---------|
| E-P | 新增"客户等级折扣"定价规则:建条件类型 + 存取序列 + 过程步骤,不改代码 |
| E-M | 调整某物料从再订货点到周期批量:改 MmMaterialPlant 参数 + 批量策略配置 |
| E-B | 新增替代组件与废品率:改 BOM 行数据 |
| E-S | 新建一个分摊循环(3 接收方按作业量):纯配置 |
| E-PY | 新增"餐补"工资类型(固定额+计入个税基数):纯配置 |
| E-FA | 调整"发货过账"的科目确定规则:改自动记账配置 |

### 5.2 中国本土化清单

| 项 | 落点 | 状态 |
|----|------|------|
| 个税累进税率表(年度综合所得)+ 专项扣除 | E-PY 税率配置表,版本化(政策每年变) | PA0224 模型位已有,引擎待建 |
| 五险一金基数上下限 × 地区费率表 | E-PY 社保配置表 | PA0591/0592 已有,引擎待建 |
| 中式凭证(凭证字/摘要/借贷平衡校验) | FinVoucher 头保留,与 FiJournalEntry 关联 | 已有,收敛后保留 |
| 金税四期接口预留 | 开票数据模型留位(发票明细/购方信息/税率号) | E3 附带 |
| 账龄/合并报表本土口径 | E-FA 未清项子账簿 + 多账簿 | E3 交付 |
| 工资表/社保申报格式 | E-PY 产出侧 | E4 交付 |

### 5.3 AI 互哺(ERP ↔ OrgMind 双向)

**正向**(引擎事件 → OrgMind 建模地基):

| 引擎 | 事件 | OrgMind 消费面 |
|------|------|---------------|
| E-P | PricingDetermined | 毛利率/折扣画像投影器、MCP 查询工具 |
| E-M | MrpRunCompleted / RequisitionAutoCreated | 缺料风险指数、库存健康度 |
| E-B | CostEstimateReleased | 单位成本趋势、料工费占比 |
| E-S | SettlementExecuted / AllocationCycleCompleted | 成本对象盈亏、期间费用结构 |
| E-PY | PayrollRunCompleted(脱敏) | 人力成本结构 |
| E-FA | OpenItemCleared / JournalEntryPosted(补维度) | 应收账龄、现金流预测输入 |

**反向**(OrgMind 洞察 → ERP 行动通道):沿 docs/13 的"受控动作目录"设计——OrgMind 检测到缺料风险(来自 E-M 投影)→ 生成"建议补货"建议 → 经审批流(现有 workflow)后调用 ERP 建模动作。M3(行动闭环)阶段启用,本路线图仅保证事件面与动作目录接口预留。

---

## 6. 风险与不做清单

### 6.1 明确不做(写下来就是战略)

- QM/PM/PS/TR 全模块(不建实体、不建包);
- SAP 全套 CVI(客户/供应商 BP 统一)——保留现有 SalCustomer/SupSupplier 双实体;
- HANA 级实时性(MRP 走异步 Run,不承诺秒级);
- SAP 全套输出管理(NAST)与变式配置(VC);
- 1062 表覆盖率目标(六引擎闭环即终点);
- 表达式 DSL(薪资/定价均用结构化配置,拒绝脚本语言内嵌)。

### 6.2 风险与缓解

| 风险 | 缓解 |
|------|------|
| 引擎抽象过度(六引擎做成六套框架) | E1 先立四件套模板,后续引擎强制复用同一结构;ModularityTest 约束依赖方向 |
| 配置复杂度失控(客户配置不出来) | 每引擎配置项设上限(如定价引擎配置表 ≤6 张);提供默认过程(如 RVAA01 对标物)随包预置 |
| 双轨收敛数据迁移风险 | 只读双写观察 → 对平 → 切主轨,不直接删;FinVoucher/中式凭证头不动 |
| Modulith 事件外化仍是 incubating 特性 | 保留 docs/14 方案 B(EVENT_PUBLICATION 表轮询)为降级路径 |
| 薪资敏感事件外化合规 | PayrollRunCompleted 仅批次级聚合数,个人级明细不出引擎包 |
| MRP 增量算与全量算一致性 | E2 先只做全量 Run(异步),增量算列为后续优化 |

---

## 附录

### A. 六引擎 × SAP 表映射速查

| 引擎 | SAP 配置表 | SAP 数据表 | research 位置 |
|------|-----------|-----------|--------------|
| E-P | T685/T682/T682I/T683/T683S | A0xx 条件表/KONH/KONP/KONV | s4hana/sd/tables/ |
| E-M | T438A(MRP 类型)/T439A(批量)/MDIP | MARC/PLAF/RESB/PPH_* | s4hana/mm/tables/ |
| E-B | 估值变式/成本组件结构 | MAST/STKO/STPO/CKIS | s4hana/pp/、fi-co/tables/CKIS.md |
| E-S | TKB1A/TKB5A/COBRA/COBRB | COEP/COSS | ecc/fi-co/tables/ |
| E-PY | T512W/T512Z/T503/T511P | HRPY_RGDIR/HRPY_RT/PA0224 | s4hana/hr/tables/ |
| E-FA | FINSC_LEDGER/T881/T001/CEPC/TKA01 | ACDOCA/BSID/BSIK(视图) | s4hana/fi-co/tables/ACDOCA.md |

### B. 各引擎新增配置表清单(汇总)

- E-P:条件类型定义、存取序列、定价过程步骤、凭证定价快照(4 张,SdCondition 升级复用)
- E-M:批量策略配置(1 张),MmMaterialPlant 复用;新增预留表、需求/供给记录表
- E-B:成本估算头扩展(身份字段),CoCostComponent 复用;新增展开结果表(可选,临时态)
- E-S:分摊循环头/行(2 张),CoSettlementRule 复用;新增 CO 统一行项目表
- E-PY:工资类型估值特征(升级 HrWageType)、个税税率表、社保费率表、运行目录(4 张);薪资项行表
- E-FA:自动记账配置(1 张)、未清项子账簿(1 张);journalEntryItm 加 ledgerId 列

### C. 六引擎事件清单(汇总)

`PricingDetermined` / `MrpRunCompleted` / `RequisitionAutoCreated` / `CostEstimateReleased` / `SettlementExecuted` / `AllocationCycleCompleted` / `PayrollRunCompleted`(脱敏)/ `OpenItemCleared` / `JournalEntryPosted`(补维度)

全部经 `@Externalized` 外化至 RabbitMQ,沿 docs/14 的 ingest→projector 管道进 OrgMind。
