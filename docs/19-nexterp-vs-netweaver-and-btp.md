# NextERP 技术平台与 SAP NetWeaver 和 BTP 的差距

评估日期为 2026 年 12 月 3 日。NextERP 源码基线为 `a655dfe`，独立消费者 OrgMind 的基线为 `66b9d4f`。经典 NetWeaver AS ABAP 用于对照 ERP 内部业务开发和运行机制，SAP Business Technology Platform（BTP）用于对照核心系统以外的应用扩展、集成和运营。本文按二者各自的职责评估 NextERP。

**优先把业务配置做成可交付、可追溯的资产，再把 OrgMind 做成可以独立升级的外部消费者。** NextERP 已有 Spring Modulith、事务、业务引擎、REST 接口和 RabbitMQ 事件路由。相对 SAP，关键差距体现在三种角色能否各自完成工作：核心研发能否升级业务模型，实施顾问能否安全发布客户规则，外部开发者能否依靠稳定接口运营应用。[NextERP 平台依赖](../backend-modulith/pom.xml) · [项目已有的 NetWeaver 隔离机制研究](08-sap-netweaver-isolation.md)

## 与 NetWeaver 对照

| 平台能力 | NextERP 现状 | SAP 的对应机制与交付差距 |
|---|---|---|
| 业务数据字典 | JPA 实体、公共审计字段、租户与有效期基类已经存在，财务提供组织主数据校验。字段含义仍分布在 Java 实体、TypeScript 类型、表单和查询中。 | ABAP Dictionary 集中定义可复用的数据元素、结构及表类型，并可为屏幕字段绑定输入帮助。以“客户等级”为例，NextERP 应能清楚表达由谁维护合法值、哪些页面引用、定价如何使用及旧接口如何兼容。[NextERP 公共实体](../backend-modulith/src/main/java/com/nexterp/shared/data/entity/BaseEntity.java) · [SAP 数据字典](https://help.sap.com/docs/SUPPORT_CONTENT/abaptools/3362709520.html) · [SAP 输入帮助](https://help.sap.com/docs/SAP_NETWEAVER_731_BW_ABAP/ec1c9c8191b74de98feb94001a95dd76/cf21ee2b446011d189700000e8322d00.html?version=7.31.30) |
| 后台作业与业务锁 | Spring 事务、乐观锁和 MRP、薪资运行记录构成执行基础。MRP 按工厂重算前，当前会按整个租户取消开放计划单。 | AS ABAP 区分对话、后台和更新等工作，并提供集中锁服务。NextERP 应统一作业的组织范围、互斥条件和恢复位置，使操作员能判断哪个工厂或期间正在运行、中断后能否重跑。[MRP 编排服务](../backend-modulith/src/main/java/com/nexterp/business/supply/application/service/MrpOrchestrationService.java) · [SAP AS ABAP 运行时](https://help.sap.com/docs/ABAP_PLATFORM/ff18034f08af4d7bb33894c2047c3b71/f9e2350eca7f4a109eb0a7bc63135e27.html?version=1709.011) |
| 客户增强与核心升级 | Spring Modulith 定义模块边界，业务事件解耦部分消费者，定价过程已经配置化。定价匹配所支持的字段仍由执行器枚举。 | NetWeaver 的 BAdI 等增强点明确规定可扩展的位置。NextERP 需要为客户扩展定义输入输出、失败处理和升级兼容规则。“按客户等级折扣”可作为验收场景：实施者能独立交付规则，核心升级后仍能运行。[NextERP 定价执行器](../backend-modulith/src/main/java/com/nexterp/engine/pricing/application/service/PricingEngineService.java) · [SAP 增强点](https://help.sap.com/docs/SAP_NETWEAVER_AS_ABAP_FOR_SOH_740/46a2cfc13d25463b8b9a3d2a3c3ba0d9/3b0a39426f79f83ae10000000a1550b0.html) |
| 配置传输与变更追踪 | 源码由 Git 管理，应用通过容器交付，种子数据可以初始化规则。客户在运行中维护的配置仍需要一条独立的交付路径。 | SAP CTS 将变更组织为带负责人、状态、来源与目标的传输请求。NextERP 的实施顾问应能预览测试环境里的定价变更、带上依赖发布到生产，并查明历史订单使用的规则版本。版本、依赖、生效时间、发布记录和单据引用应能相互追溯。[NextERP 引擎验收目标](16-engine-roadmap.md) · [SAP 传输请求](https://help.sap.com/docs/SAP_NETWEAVER_AS_ABAP_FOR_SOH_740/4a368c163b08418890a406d413933ba7/8736153aab4a0c0ee10000000a114084.html?version=7.40.16) |

**近期最值得投入的是配置版本与传输。** 定价和自动记账已经依赖配置。第一家客户开始维护规则后，其历史版本就会直接影响旧单复算、实施交付和故障排查。用一个定价过程打通发布与追溯，可以立即检验平台能力。

## 与 SAP BTP 对照

OrgMind 是检验外部扩展能力的实际消费者。NextERP 发布业务事件，OrgMind 已实现摄取、事件记录、投影和洞察。当前评价基于两仓源码，跨仓过账、投递、消费与恢复的整条链路尚待联调。[NextERP 事件路由](../backend-modulith/src/main/java/com/nexterp/platform/config/EventExternalizationConfig.java) · [OrgMind 摄取服务](https://github.com/lishouchao/orgmind/blob/66b9d4fb9e34d5f87a6e9bc51d5b135db56393b3/src/main/java/com/orgmind/ingest/IngestService.java)

| 平台能力 | SAP BTP 的参照 | NextERP 的差距与验收方式 |
|---|---|---|
| 独立扩展运行 | BTP 支持通过公开 API 和事件，在 Cloud Foundry、Kyma 等环境开发和部署旁路扩展。 | OrgMind 已拆仓。下一步需要证明独立团队能只凭公开契约完成接入，ERP 升级后仍可运行。当前路由键使用 Java 类型名，重命名类可能改变消费者看到的路由标识。[SAP 旁路扩展](https://help.sap.com/docs/btp/btp-developers-guide/extending-existing-sap-solutions-using-sap-btp) · [NextERP 路由实现](../backend-modulith/src/main/java/com/nexterp/platform/config/EventExternalizationConfig.java) |
| 集成与 API 运营 | SAP Integration Suite 提供 API 生命周期管理、事件集成、预置集成内容及集中监控。 | NextERP 有 REST、OpenAPI 组件和 RabbitMQ。仍需让使用者能发现接口、申请授权、得知版本退役，并在失败后定位和补发。从原单追到目标系统产生的业务结果，才能验收整条集成。[SAP Integration Suite](https://www.sap.com/products/technology-platform/integration-suite.html) · [NextERP 平台依赖](../backend-modulith/pom.xml) |
| 账号、环境与服务治理 | BTP 以全局账号、目录和子账号管理成员、服务授权及资源配额，应用和服务在子账号内运行。 | NextERP 租户机制主要承载 ERP 业务数据。扩展运营还需记录每家客户开通了哪些扩展、允许访问哪些数据、由谁维护及如何停用。业务用户登录与扩展开通需要分别验收。[SAP BTP 账号模型](https://help.sap.com/docs/btp/sap-business-technology-platform/account-model) · [NextERP 租户模块](../backend-modulith/src/main/java/com/nexterp/platform/tenant) |
| 事件含义与分析可信度 | BTP 的事件扩展建立在已发布的 API、事件与应用连接之上。 | NextERP 可以让 OrgMind 的洞察沿业务标识回溯原单。应验证重复、延迟、冲销和重放之后，客户应收与源账仍然一致。收到开票消息和产生正确的应收变化，可以分别观测。[SAP 事件扩展](https://help.sap.com/docs/btp/btp-developers-guide/extending-existing-sap-solutions-using-sap-btp) · [OrgMind 事件记录](https://github.com/lishouchao/orgmind/blob/66b9d4fb9e34d5f87a6e9bc51d5b135db56393b3/src/main/java/com/orgmind/ingest/EventLog.java) |

## 研发顺序与整体验收

1. **先建立可信的交易基线。** 统一凭证行、期间、组织、币种和来源单据口径，核验借贷平衡、幂等和冲销。平台后续发布和消费的业务结果应能回到这套基线。
2. **用定价与 MRP 验证内部平台。** 实施顾问在测试环境发布一版折扣，经审核带入生产，旧单仍按历史版本复算；计划员只重跑 A 厂时，B 厂计划保持有效。
3. **用 OrgMind 验证外部平台。** 选一个事件定义稳定业务名称、模式版本、授权范围和追踪标识。让 OrgMind 独立升级并模拟消费中断，恢复后补齐事件，重复投递不改变最终余额。

整体验收可采用跨期间开票与冲销：由实施人员发布记账规则，财务在 A 公司开票过账并于次月冲销，OrgMind 独立消费、重放并解释这笔交易。按业务标识查回规则版本、两期凭证与下游结果，同时核对 B 公司余额。这个实验能同时验证核心配置的安全交付和外部扩展对 ERP 数据的长期依赖。
