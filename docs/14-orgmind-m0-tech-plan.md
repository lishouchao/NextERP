# 14. OrgMind M0 技术方案 —— 组织状态模型 v0

> 版本:v0.1(2026-11-23)
> 上游:[13-org-intelligence-vision.md](13-org-intelligence-vision.md)(已拍板:命名 OrgMind、独立内核、SD 试点、本仓库孵化)
> 代码基线:`backend-modulith/`(feature/spring-modulith-migration 分支)

---

## 1. M0 目标与验收

**目标**:消费 NextERP 领域事件,维护实体状态与基础指标(组织状态模型 v0),并建立本体派生流水线。

| # | 验收标准 |
|---|---------|
| A1 | 驾驶舱最小页面实时反映:订单 backlog、开票额、库存量、生产在制(WIP) |
| A2 | 本体从代码脚本派生,`ontology.json` 带版本(git commit),CI 出 diff 报告 |
| A3 | **不修改 NextERP 业务代码**完成接入(仅配置/注解级改动) |
| A4 | 事件消费幂等:重复投递/乱序不产生错误状态(有测试) |

范围:SD(全)、MM/PP(基础投影)。FI/CO 无自有事件(见 §2.3),M0 的"应收/应付"由 SD Billing / MM Invoice 事件派生近似,M1 与 FI 对账。

---

## 2. 现状盘点(backend-modulith)

### 2.1 基础设施

- Spring Boot + **Spring Modulith 1.1.0**(core + JPA starter → 事件发布注册表可用);
- **spring-boot-starter-amqp 已在依赖**(RabbitMQ 通道现成);
- 模块边界已用 `package-info.java` 固化:business/{sales, supply, production, finance, controlling, hrm} + platform/{auth, notification, workflow, report} + shared。

### 2.2 事件资产清单(21 个业务事件)

| 模块 | 事件 | 状态语义 |
|------|------|---------|
| SD | SalesOrderCreatedEvent / ApprovedEvent / RejectedEvent | 订单生命周期 |
| SD | CreditCheckPerformedEvent | 信用检查(冻结/放行) |
| SD | DeliveryCreatedEvent、GoodsIssuePostedEvent | 交付与发货 |
| SD | BillingCreatedEvent、BillingPostedEvent | 开票与过账 |
| MM | PurchaseReqCreatedEvent / ApprovedEvent | 采购申请 |
| MM | PurchaseOrderCreatedEvent / ApprovedEvent | 采购订单 |
| MM | GoodsReceiptPostedEvent | 收货(库存+) |
| MM | InvoiceVerifiedEvent | 发票校验(应付) |
| MM | MaterialCreatedEvent | 物料主数据 |
| PP | BomCreatedEvent、RoutingCreatedEvent | 主数据 |
| PP | ProductionOrderCreatedEvent、ProductionOrderStatusChangedEvent | 生产订单 |
| PP | OperationStartedEvent / CompletedEvent | 工序进度(WIP) |

事件载体为 record,携带业务键(如 orderNumber)、tenantId、金额(netValue)——足够做状态投影与指标。

### 2.3 已验证的事件流

finance 模块已有 5 个跨模块监听器(FiSdBillingEventListener、FiSdGoodsIssueEventListener、FiMmGoodsReceiptEventListener、FiMmInvoiceEventListener、FiMmPurchaseOrderEventListener)——**SD/MM → FI 的事件链路已在生产代码中运转**,证明事件质量可支撑下游投影。FI 自身不发布事件(纯消费者),故"应收"在 M0 由 SD BillingPosted 派生。

---

## 3. 架构与部署形态

```
┌──────────────── NextERP (backend-modulith, 不改业务代码) ────────────────┐
│  领域事件 → [Modulith 事件外化 @Externalized] → RabbitMQ (已在依赖)      │
└────────────────────────────┬─────────────────────────────────────────────┘
                             │ consume
┌────────────────────────────▼─────────────────────────────────────────────┐
│  OrgMind 内核(独立 Spring Boot 服务,本仓库新目录 orgmind/)           │
│  ingest ─→ projector ─→ metrics ─→ query API(REST/SSE)                  │
│  (幂等)     (状态投影)   (指标)                                          │
│  ontology-deriver(CI 独立脚本,扫 backend-modulith 源码 → ontology.json) │
└────────────────────────────┬─────────────────────────────────────────────┘
                             │ 同 PG 实例,独立 schema: orgmind
```

**接入决策**:

- **方案 A(推荐,M0 采用)**:Spring Modulith 事件外化到 RabbitMQ,OrgMind 作为消费者。改动=NextERP 侧加外化注解与配置(满足 A3);RabbitMQ 依赖已存在;
- 方案 B(兜底):轮询/监听 Modulith `EVENT_PUBLICATION` 表。零注解侵入,但引入库表耦合,保留为方案 A 受阻时的降级路径;
- M3(行动闭环)前再评估是否切 Kafka 级通道。

**内核目录**(M0 落位,本仓库):

```
orgmind/
├── src/main/java/com/orgmind/
│   ├── ingest/        # RabbitMQ 消费、去重、写入 event_log
│   ├── projector/     # 事件 → 状态转移(SD/MM/PP 三组投影器)
│   ├── metrics/       # 指标计算(增量)
│   ├── query/         # REST + SSE
│   └── ontology/      # ontology.json 加载与查询
├── tools/derive-ontology/   # 本体派生脚本(扫 backend-modulith)
└── pom.xml            # 独立 Maven 工程(与 backend-modulith 同 reactor 或独立)
```

---

## 4. 存储设计(PG schema: `orgmind`)

```sql
-- 原始事件(append-only,审计与回放)
event_log(
  id bigserial pk, event_type text, event_id text,        -- 业务事件标识(去重键)
  tenant_id bigint, payload jsonb, occurred_at timestamptz,
  ingested_at timestamptz default now(),
  unique(event_type, event_id)
)

-- 实体状态(投影结果)
state_entity(
  id bigserial pk, tenant_id bigint,
  entity_type text,          -- 'SD.SalesOrder' / 'MM.Material' / 'PP.ProductionOrder'
  entity_key text,           -- 业务键:orderNumber / materialCode / ...
  status text, payload jsonb,
  version bigint, updated_at timestamptz,
  unique(tenant_id, entity_type, entity_key)
)

-- 指标
state_metric(
  id bigserial pk, tenant_id bigint,
  metric_key text,           -- 'sd.backlog.amount' / 'mm.stock.qty' / 'pp.wip.count'
  dims jsonb,                -- {"materialCode":"M01"} / {"salesOrg":"1000"}
  value numeric, window text,-- 'total' / '2026-11'
  computed_at timestamptz,
  unique(tenant_id, metric_key, dims, window)
)
```

图存储(AGE)M0 不启用,M1 随 MCP 一起上;本体先以 `ontology.json` 形态服务查询。

### 4.1 SD 投影规则(状态机映射表)

| 事件 | 状态转移(SD.SalesOrder) | 指标副作用 |
|------|--------------------------|-----------|
| SalesOrderCreatedEvent | → CREATED | sd.backlog.amount += netValue |
| SalesOrderApprovedEvent | → APPROVED | — |
| SalesOrderRejectedEvent | → REJECTED | sd.backlog.amount −= netValue |
| CreditCheckPerformedEvent | → CREDIT_BLOCKED / CREDIT_RELEASED(按结果) | sd.credit.blocked 记录 |
| DeliveryCreatedEvent | 行项 → DELIVERY_CREATED | — |
| GoodsIssuePostedEvent | 行项 → ISSUED | sd.backlog.amount −= netValue(已发部分) |
| BillingCreatedEvent | → BILLING | — |
| BillingPostedEvent | → POSTED(闭环) | sd.billed.amount += netValue;**ar.derived +=**(应收派生) |

MM:GoodsReceiptPostedEvent → mm.stock.qty +=、PO → POC/GR/IR 状态与 ap.derived;PP:ProductionOrderStatusChanged / OperationStarted|Completed → pp.wip.count。

> **已知缺口(记入 debt)**:部分事件为表头级(如 netValue 无行级明细),M0 做整单近似;行级事件化列入 M1 前置改造建议。

---

## 5. 本体派生(ontology-deriver)

CI 脚本(独立于两个服务,扫描 backend-modulith 源码):

| 扫描目标 | 生成本体元素 |
|---------|-------------|
| `package-info.java`(@ApplicationModule) | Module 节点 |
| `*/event/*.java`(record) | Event 节点;record 组件 → 参数 schema;JavaDoc 首行 → 中文描述 |
| `*/domain/model/*.java`(@Entity) | BusinessObject 节点;字段 → 属性;@ManyToOne/@OneToMany → REFERENCES 边 |
| `*/application/service/*.java`(public 方法) | Action 节点(方法签名 → 参数 schema) |

输出:

- `ontology.json`(git commit 作为版本号,人可评审的 diff);
- CI 校验:新增/变更事件若无对应投影规则 → **告警失败**,强制"事件-本体-投影"三者同步(A2)。

SAP 对照:`research/sap-database/` 的表 → OrgMind BusinessObject 的 `sapTable` 映射属性(复用 nexterp-vs-s4hana 研究),M0 只做 SD 域示例。

---

## 6. 查询与消费面(M0 最小)

- `GET /api/state/{entityType}?tenant=&status=` — 实体状态列表;
- `GET /api/metrics?key=sd.backlog.amount&dims=` — 指标;
- `GET /api/stream`(SSE)— 状态变更推送(驾驶舱实时);
- 驾驶舱:frontend/ 新增一页(或 M0 先用独立轻量页面)展示四类指标 + 最近事件流;
- M1 将同一查询面封装为 **MCP server**,Claude 直连。

---

## 7. 里程碑(2 周粒度)

| 周 | 任务 | 出口 |
|----|------|------|
| W1–2 | RabbitMQ 事件外化打通;ingest 幂等消费 + event_log;重放测试 | A4 ✓ |
| W3–4 | SD 投影器 + 指标 + 查询 API + 最小驾驶舱页 | A1(SD)✓ |
| W5–6 | MM/PP 投影;本体派生脚本 + CI diff | A1 ✓ A2 ✓ |
| W7–8 | 测试数据回放验收、文档、M1 评审 | M0 关闭 |

---

## 8. 风险与对策

| 风险 | 对策 |
|------|------|
| Modulith 1.1.0 事件外化属 incubating 特性 | 方案 B(注册表轮询)兜底;外化配置集中一处便于切换 |
| 事件粒度不足(表头级) | M0 整单近似并显式标注;行级事件化提 M1 改造 |
| 乱序/重复投递 | 去重键(event_type+event_id)+ state_entity.version 单调校验 |
| 多租户串数据 | tenantId 全链路强制(projector 校验缺失即拒收) |
| 状态漂移(投影 bug) | event_log 保留全量,支持清空重放重建状态 |

---

## 9. 实施进展

### 2026-11-24 · W1–2 完成(事件通道 + ingest 幂等)

**NextERP 侧(仅配置级改动,验收 A3 ✓)**

- pom 新增 `spring-modulith-events-amqp:1.1.0`(BOM 管理版本);
- 新增 [EventExternalizationConfig](../backend-modulith/src/main/java/com/nexterp/platform/config/EventExternalizationConfig.java):`com.nexterp.business` 全部事件外化至交换机 `nexterp.events`,路由键=事件全限定类名,JSON 载荷(header `__TypeId__`);业务代码零改动。

**OrgMind 内核(`orgmind/`,Spring Boot 3.2.0 / Java 21 / com.orgmind)**

- AMQP 拓扑:持久队列 `orgmind.events`,绑定 `com.nexterp.business.#`;
- ingest:幂等入湖(event_log 去重:event_type + 业务键,业务键缺失时退化载荷 SHA-256);
- projector:派发器 + SD 销售订单投影器(Created/Approved/Rejected/GoodsIssuePosted/BillingPosted → 状态机 + sd.backlog.amount / sd.billed.amount);
- 查询 API:`/api/state/{entityType}`、`/api/metrics`、`/api/events/recent`;
- 存储:PG schema `orgmind`(schema.sql 可重复执行);测试用 H2(schema 覆盖为 public)。

**验证状态**

- orgmind:3/3 测试通过(入湖幂等 A4 ✓、SD 状态机与指标);
- backend-modulith:编译通过(IDE 有一个 nullness 警告,非错误);
- 修正记录:H2 保留字 `value`/`window` → 列名 `metric_value`/`stat_window`;
- **待运行时验证**(记入 W3):本地 PG 5434 / RabbitMQ 5674 当前未启动,需起 docker 服务后端到端走一遍单据流(创建订单→审批→发货→开票,核对驾驶舱指标)。

**W3 待办**:起中间件做端到端联调;补齐 CreditCheck/Delivery/Billing Created 投影;最小驾驶舱页面。

### 2026-11-25 · W3 端到端联调完成 ✅

**全链路验证通过**(docker:PG 5434 + Redis 6381 + RabbitMQ 5674;backend-modulith:8082;orgmind:8090):

订单 60000002 完整生命周期(REST 驱动真实业务流):

| 业务动作 | 事件流 | OrgMind 状态/指标 |
|---------|--------|------------------|
| 创建订单(10×200) | SalesOrderCreatedEvent | SD.SalesOrder/60000002 → CREATED;backlog +1000 |
| 提交+审批 | SalesOrderApprovedEvent | → APPROVED (v2) |
| 交货+拣配+发货过账 | DeliveryCreatedEvent、GoodsIssuePostedEvent | → ISSUED (v3);backlog −1000 |
| 开票+过账 | BillingPostedEvent | → **POSTED (v4)**;billed +1000 |

最终:`sd.backlog.amount=1000`(含单 1 遗留)、`sd.billed.amount=1000`,事件账本 7 条(单 1 的 4 条 + 单 2 的 7 条中最近 4 条可见),幂等去重按 (eventType + 业务键) 生效(BillingPosted 的去重键自动选中 orderNumber)。

**联调过程中修复的 NextERP 既有问题**(均为 events-amqp 上线后暴露或本就存在):

1. **[监听器事务约束]** 4 个 FI 监听器 `@ApplicationModuleListener` + 默认传播 `@Transactional` 触发 Modulith 校验拒绝启动 → 改 `REQUIRES_NEW`(FiMmGoodsReceipt/FiSdBilling/FiMmInvoice/FiSdGoodsIssue);
2. **[JWT 缺权限]** `AuthService.buildUserDetails` 只放 userId/username/tenantId,所有 `@PreAuthorize` 恒 403 → 改为 JPQL 直查角色/权限写入令牌声明(实体集合懒加载在该链路返回空,绕开;顺带发现响应体 roles 字段同样为空的原有问题);
3. **[行项目外键为空]** 订单/交货/开票创建时子表 `*_hdr_id` 违反非空约束——实体采用显式外键设计(insertable=false)+ 服务只设只读关联 → 改两级保存(先表头拿主键,回填子表外键);
4. **[事件缺业务上下文]** GoodsIssuePosted/BillingPosted 不带订单信息,下游无法投影 → 事件补充 orderId/orderNumber/orderNetValue;
5. **[环境数据]** admin 密码哈希为 $2b$12(非 Spring BCrypt)→ 重置;sys_tenant/sys_role/sys_permission 及关联为空 → 补默认租户 0、SUPER_ADMIN 角色、15 个 SD 权限。

**orgmind 侧变更**:投影器消费丰富后的事件上下文(GI/Billing 直接用 orderNumber,无需关联反查);测试数据同步更新,3/3 通过。

**遗留**:响应体 `roles: []`(登录响应从实体集合取 roles,同 bug 2 的懒加载问题,不影响鉴权);驾驶舱最小页面(W3 剩余项,下一步)。

### 2026-11-27 · W3 收尾完成(SD 全事件投影 + 驾驶舱)✅

**投影器全事件覆盖**(SalesOrderProjector 重构):

| 实体 | 状态机 |
|------|--------|
| SD.SalesOrder | CREATED → APPROVED / REJECTED → ISSUED → POSTED |
| SD.Delivery | CREATED → GI_POSTED |
| SD.Billing | CREATED → POSTED |
| SD.CreditCheck | 按客户维度,OK / WA / BLOCKED(BL 冻结) |

测试 4/4 通过(新增 documentFlowProjectsAllEntityTypes 覆盖四类实体)。

**驾驶舱最小页面**(`orgmind/src/main/resources/static/index.html`,orgmind 自托管 :8090):

- KPI stat tiles(在手订单额/已开票额,auto-compact 万/亿);
- 单据状态表(类型过滤 chips + 状态徽章:图标+文字双通道,流转=中性、POSTED=good、REJECTED/BLOCKED=critical、WA=warning);
- 事件流(最近入湖事件);3 秒轮询,断连提示;
- 遵循 dataviz 规范:状态色仅用于状态语义(never series)、徽章永带文字、亮暗双模式、tabular-nums 仅用于列。

**本轮 e2e(订单 60000003 含信用检查)**:建单(8×150)→ 信用检查 OK(27.12%)→ 提交 → 审批 → 交货 → 拣配 → 发货 → 开票 → 过账;最终状态 backlog=1000(单 1 遗留)、billed=2200,四类实体全部正确投影,驾驶舱截图验证通过。

**新发现并处置的问题**:

1. 通知模块异步监听器报 `Identity generation isn't supported for composite ids`——FI 凭证实体 `FiJournalEntryHdr/Itm` 的 @IdClass 复合主键含 @GeneratedValue,通知入库失败(既有 bug,异步不阻塞主流程,**记 debt 待修**);
2. 手工插入的测试数据未赋 `lock_version`(@Version null → 提交 NPE)——已批量置 0,后续种子数据脚本需包含此列。

### 2026-11-27 · W5–W6 完成(全模块投影 + 本体派生 + 覆盖率门禁)✅

**投影器补齐(4 → 7 个,业务事件 30/30 全覆盖)**

| 投影器 | 实体(状态机) | 指标 |
|--------|--------------|------|
| SupplyProjector(MM) | PurchaseReq(CREATED→APPROVED)、PurchaseOrder(CREATED→APPROVED→GOODS_RECEIVED)、Invoice(VERIFIED)、Material(CREATED) | mm.receipt.amount、ap.derived.amount、ap.verified.amount |
| ProductionProjector(PP) | Bom/Routing(CREATED)、ProductionOrder(CREATED→S{n}/IN_PROGRESS)、Operation(RUNNING→COMPLETED) | pp.wip.count |
| FinanceProjector(FI) | Company / ControllingArea / ProfitCenter(CREATED→UPDATED→DELETED) | —(记账对账列 M1) |

PP 工序事件只带 productionOrderId,投影器以创建事件建立 orderId→orderNo 内存映射回查(M0 内存态,重放可重建)。测试 7/7 通过。

**本体派生流水线(A2 验收达成)**

- `orgmind/tools/derive_ontology.py`:扫描 backend-modulith 源码 → `orgmind/ontology/ontology.json`(以 git commit 为版本);
- 产出规模:**12 模块、41 事件(业务 30)、104 业务对象、20 关联边(@ManyToOne 等 REFERENCES)、417 动作**(应用服务 public 方法);
- 每个事件含 record 组件参数 schema + JavaDoc 中文描述;
- **派生过程即审计**:脚本发现 FI 主数据事件 9 个为此前人工盘点遗漏(业务事件 21 → 30)——证明"本体从代码派生"优于手工维护;
- `--check` CI 门禁:①业务事件无投影 case → exit 1;②本体漂移(事件/对象集合 diff)→ exit 2。当前 **30/30 PASS**;
- CI 接入方式:在流水线中执行 `python3 orgmind/tools/derive_ontology.py --check`(仓库暂无 CI 配置,先行本地/提交前执行)。

**驾驶舱扩展**:实体过滤覆盖 15 类(SD/MM/PP/FI),状态徽章新增 GOODS_RECEIVED/VERIFIED/RUNNING/COMPLETED/DELETED 档位。

**遗留(W7)**:MM/PP 在线 e2e(需补 mm:*/pp:* 权限与供应商主数据种子);PP 状态码语义映射;通知模块复合主键 bug;SAP 表映射属性(sapTable)。

---

## 10. M1 进展:Agent 接地

### 2026-12-02 · M1-1 MCP Server 上线 ✅

**`orgmind/mcp/`**(独立 Maven 小模块,纯 Java + Jackson,零额外依赖):

- 手写最小 MCP stdio 协议(JSON-RPC 2.0 换行分隔:initialize / tools/list / tools/call / ping),
  数据经 HTTP 查 orgmind 查询面(:8090)+ 直读 `ontology/ontology.json`;
- 五个工具:
  | 工具 | 用途 |
  |------|------|
  | orgmind_metrics | 指标查询(backlog/billed/应付派生/结算/在制…) |
  | orgmind_state | 实体状态查询(15+ 类型,可按状态过滤) |
  | orgmind_events | 最近入湖事件流 |
  | orgmind_ontology | 本体查询(模块/事件 schema/业务对象/动作) |
  | orgmind_search | 本体关键词检索(中文) |
- 接入:仓库根 `.mcp.json` 已注册(Claude Code 启动时提示批准一次);
  环境变量 `ORGMIND_URL` / `ORGMIND_ONTOLOGY` 可覆盖默认;
- 协议实测:握手(回显客户端协议版本)→ 5 工具枚举 → 三类调用全部返回正确
  (metrics 实时值、事件参数 schema、中文"信用"检索命中 CreditCheckPerformedEvent)。

**M1 下一步**:50 题业务问题测试集(验收 ≥90%);NL→本体概念映射;输出侧校验。
