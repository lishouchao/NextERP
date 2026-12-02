# 本体智能(Ontology Intelligence)研究报告

> 研究日期:2026-11-23
> 定位:概念梳理 + 业界格局 + 技术栈 + NextERP 落地路线
> 关联研究:[sap-database/](../sap-database/)(SAP DDIC 表结构研究,是构建 ERP 领域本体的直接素材)
> 后续产品构想:[docs/13-org-intelligence-vision.md](../../docs/13-org-intelligence-vision.md)(**OrgMind** 组织智能平台,以本研究为理论地基;M0 方案见 docs/14)

---

## 1. 什么是本体智能

### 1.1 术语出处与官方定义

"本体智能"作为中文正式术语,出自**中国人工智能产业发展联盟(AIIA)与大数据技术标准推进委员会(CCSA TC601)联合发布的《本体智能研究报告(1.0)》**(2026 年)。报告给出的关键定位:

> **本体智能是大模型与业务系统之间的"语义中间层"。**

它要解决的是大模型进入行业场景的三个现实问题:

1. **事实偏差**(幻觉):通用大模型掌握的是统计层面的"软知识",不掌握企业约定俗成的概念与规则;
2. **业务术语理解出错**:不同系统、不同部门对"客户""订单""成本中心"的口径各异,数据清洗解决不了语义问题;
3. **数据难以打通**:原始数据是业务"流水账",机器读得出内容,读不懂含义。

本体建模做的事情,是把零散记录通过统一概念框架组织起来,让数据从"**可读**"升级为"**可推理、可校验、可溯源**"。

### 1.2 概念谱系:Taxonomy / Ontology / Knowledge Graph

| 维度 | 分类体系 Taxonomy | 本体论 Ontology | 知识图谱 Knowledge Graph |
|------|------------------|-----------------|------------------------|
| 回答的问题 | "X 属于什么类别" | "X 与 Y 是什么关系,受什么规则约束" | "具体实例之间如何连接" |
| 结构 | 树状层级(broader/narrower) | 语义网络(概念+关系+公理+规则) | 属性图(节点+关系+属性) |
| 标准 | SKOS | RDF / OWL / SHACL | 属性图(Neo4j/Cypher)或 RDF |
| 局限 | 无法表达实体间关系语义 | 不含实例数据 | 无本体则缺乏结构与推理依据 |
| 类比 | 骨架 | 神经 | 血肉(实例数据) |

三者协同:**知识图谱为实现载体,分类体系提供层级结构,本体提供语义含义与逻辑规则**。

本体(Ontology)在计算机科学中的经典定义是 Gruber 1993 年的"**概念化的显式规范说明**(an explicit specification of a conceptualization)"。国际主流没有完全对应的"Ontology Intelligence"术语,但同一思潮以不同名字爆发:Palantir 的 Ontology、SAP 的 Knowledge Graph、Neo4j 的 ontology-driven agents,业界甚至把 2026 称为"**the year of ontology**"。

### 1.3 软知识 × 硬知识:神经符号融合

本体智能的核心机制是"**软硬知识分工**":

- **大模型(软知识)**:负责理解问题、规划任务、生成内容;
- **本体(硬知识)**:提供经专家校验、形式化定义的概念、属性、关系与业务规则——**可审计、可追溯、可版本化**。

双向作用:

- **向上**:为 RAG/Agent 提供可信知识底座,约束模型输出、减少幻觉;
- **向下**:对接业务系统,把 AI 生成的意图翻译成系统可执行的操作,打通"说到"与"做到"。

关键工程优势——**知识与模型解耦**:业务规则变化时更新本体即可,无需重新训练大模型;本体支持模块化、版本化管理。

---

## 2. 为什么是现在(2025–2026)

### 2.1 需求侧:Agent 从"能聊"到"能干活"

- Gartner 预测:到 **2026 年 40% 的企业应用**将内置任务级 AI Agent(2025 年不足 5%);
- 到 **2028 年 15% 的日常工作决策**将由 agentic AI 自主完成(2024 年为 0);
- ERP 软件 agentic 能力支出 **2030 年将达 720 亿美元**(五年 CAGR 74.6%)。

### 2.2 供给侧:失败率倒逼语义底座

- Gartner 同时预测:**超过 40% 的 agentic AI 项目将在 2027 年底前被取消**——主要原因正是成本失控与"漂移"(agent 理解偏离业务语义);
- 学术实证([arXiv:2604.00555](https://arxiv.org/abs/2604.00555),Foundation AgenticOS 平台):1800 次受控实验、5 个行业、3 个 LLM,结果表明**本体耦合的 Agent 在指标准确性与角色一致性上显著优于无接地 Agent**(p < .001,大效应量),且**LLM 参数化知识越弱的领域,本体增益越大**(本地化领域增益约为英语领域的 2 倍)——即"**本体价值与 LLM 训练数据覆盖度成反比**"。这对 ERP 这种私域语义浓重的领域是直接利好。

### 2.3 该论文给出的可借鉴架构

三层本体框架:

1. **角色本体(Role Ontology)**:agent 扮演的岗位职责、权限边界;
2. **领域本体(Domain Ontology)**:业务概念、实体、关系、规则;
3. **交互本体(Interaction Ontology)**:agent 可用的工具/动作及调用约束。

以及"**非对称耦合**"洞察:现有系统只在**输入侧**约束 agent(上下文组装、工具发现、治理阈值),缺少**输出侧**校验(响应检查、推理验证、合规强制)——输出侧本体校验是下一步的关键方向。

---

## 3. 业界格局

### 3.1 Palantir:Ontology 是"操作系统"而非语义层

[Palantir Foundry 的 Ontology](https://palantir.com/docs/foundry/architecture-center/ontology-system) 是本轮潮流的最大推手。其官方立场:

> The Ontology is designed to represent the complex, interconnected **decisions** of an enterprise, not simply the data.

核心是 **data / logic / action / security 四位一体**:

| 维度 | 内容 | NextERP 对应物 |
|------|------|---------------|
| **Data**(名词) | 对象、属性、链接,统一碎片化数据源 | JPA 实体 + 模块间引用关系 |
| **Action**(动词) | 从简单事务到多步写回的操作 | 应用服务 + Spring Modulith 事件 |
| **Logic** | 业务规则、ML 模型、LLM 函数、编排 | 校验规则、事件监听器、Agent 工作流 |
| **Security** | 行/列级权限、动作级授权,agent 继承人的权限范围 | 模块权限 + 角色体系 |

Palantir 明确强调 Ontology **不是"semantic layer"**:薄语义层只做"名词映射",而 Ontology 把动作、逻辑、安全编织在一起,让 agent 不仅能"读",还能**受控地"写"**。工程上分为 Language(建模)、Engine(高规模读写/订阅/CDC)、Toolchain(OSDK,把本体当应用后端)。

### 3.2 SAP:Business Data Cloud + SAP Knowledge Graph + Joule

[SAP Knowledge Graph](https://www.sap.com/products/artificial-intelligence/knowledge-graph.html) 是 ERP 厂商的官方答案:

- **预置(pre-populated)SAP 业务知识图谱**:开箱即含 SAP 各解决方案的业务含义与关系,并由 SAP 持续 обогатили丰富(客户无需自建本体);
- 为 Joule 与第三方 AI 提供 **grounding**:把用户问题中的词链接到业务语义,避免幻觉;
- 支持**自然语言查询交易数据**与元数据检索,agent 可自主探索"找对数据再干活";
- 与 SAP Business Data Cloud(统一数据产品层)配合,构成"数据 → 语义 → Agent"三层栈。

对 NextERP 的启示:**ERP 领域本体可以"预置"**——SAP 的 DDIC(数据字典)本身就是几十年沉淀的领域本体,这也是本项目 `research/sap-database/` 的价值所在(见 §5)。

### 3.3 图数据库阵营:Neo4j 等

- **Neo4j** 打出完整组合拳:AuraDB(托管图库)、**GraphRAG**(图检索增强)、**Aura Agent**(以知识图谱为底座构建/测试/部署 Agent)、**Agent Memory**(上下文图记忆)、n10s(RDF/SKOS/OWL 互操作);
- **Netflix** 在构建 ontology-driven 知识图谱,给 AI agent 提供对运营环境的共享理解;
- 国内:中创元穹 **OntoHub**(本体智能平台:语义建模、知识实现、规则推理)、OntoFlow(本体构建工具);南京柯基数据在医药/能源车领域做 Ontology+KG+GraphRAG 知识底座。

### 3.4 标准与开放问题

- **W3C 体系**(RDF/OWL/SHACL/SPARQL/SKOS):推理与互操作强,但三元组冗余、工程门槛高;
- **属性图体系**(Neo4j/Cypher):工程灵活、一条 Cypher 可同时查分类/本体/实例,是当前 Agent 落地主流;
- 中文社区共识:本体 ≠ 知识图谱,**不必强制 RDF 化**——需要 W3C 互操作时再用 n10s 桥接;
- 现实课题(AIIA 报告/TalkingData 洞察):**本体建模高度依赖行业专家、成本高**;自动化本体构建工具仍在演进;与现有业务系统、智能体产品的适配方案仍需沉淀。

---

## 4. 技术栈全景

```
┌─────────────────────────────────────────────────────────┐
│                     AI Agent / LLM                       │
│         (Claude / Joule / 自研多Agent工作流)              │
├────────────── MCP (工具/知识暴露协议) ────────────────────┤
│  ↑ 输入侧约束                    ↓ 输出侧校验             │
│  上下文组装/工具发现              响应检查/合规强制         │
├─────────────────────────────────────────────────────────┤
│              语义中间层(本体智能)                         │
│  领域本体(概念/关系/规则) + 交互本体(动作/工具)            │
│  + 角色本体(权限边界)                                     │
├────────────────┬────────────────────────────────────────┤
│   知识图谱       │        向量检索(混合)                   │
│ (属性图/RDF)    │      (embedding, 全文/相似)             │
├────────────────┴────────────────────────────────────────┤
│   业务系统(ERP): 数据 + 动作(事务) + 事件流 + 权限          │
└─────────────────────────────────────────────────────────┘
```

关键组件选型:

1. **表示**:起步用属性图(Neo4j / PostgreSQL+Apache AGE),语义规则用 SHACL 或 JSON Schema 表达;需要跨组织互操作时再导出 OWL;
2. **构建**:"本体即代码"——schema 用文件版本化(git),LLM 辅助抽取 + 专家评审;
3. **检索**:向量 RAG(片段孤立、缺上下文)→ **GraphRAG**(沿关系多跳遍历,可解释);生产上两者混合;
4. **暴露**:**MCP server** 把本体查询(实体定义、字段口径、关系路径)与受控动作暴露给任意 LLM agent;工具本身也可建图为节点(agent-as-graph,改进工具发现);
5. **校验**:输入侧按本体过滤/排序上下文与工具;输出侧用本体规则做响应校验(如字段类型、引用完整性、权限边界)。

---

## 5. 与 NextERP 的结合(重点)

### 5.1 现有资产盘点

| 资产 | 位置 | 本体价值 |
|------|------|---------|
| SAP DDIC 表结构研究 | `research/sap-database/`(ECC + S/4HANA,9 个模块) | **现成的领域本体素材**:每张表的字段、主键、**检查表(天然外键边)**、数据元素(口径定义) |
| Spring Modulith 后端 | `backend-modulith/` | 模块边界 = 领域本体边界;应用服务 = 动作(Action);事件 = 交互(Interaction) |
| 事件监听器多 Agent 工作流 | 近期提交(事件监听器、SD 控制器、PP 模块) | Agent 已经存在,缺的正是语义接地 |
| PostgreSQL 设计指南 | `research/sap-database/nexterp-postgresql-design-guide.md` | 数据层落地方案 |

关键洞察:**BKPF.md 里每张表的"检查表"列(BUKRS→T001、WAERS→TCURC…)就是现成的关系边**——把 `research/sap-database/` 的 Markdown 解析一遍,就能生成一张覆盖 FI/CO/MM/SD/PP/HR/PS/PM/QM 的 ERP 参考知识图谱,这相当于给自己"预置"了一个 SAP Knowledge Graph 的开源平替。

### 5.2 提议:NextERP 领域本体 v0

分层对齐 Palantir 四位一体 + 论文三层本体:

- **领域本体(名词)**:`Module > BusinessObject > Field`,如 `SD.SalesOrder.VBELN`;
  - 实体:SalesOrder、Customer、Material、Vendor、GlAccount、CostCenter、WorkOrder…
  - 关系:`REFERENCES`(检查表)、`BELONGS_TO_MODULE`、`MAPS_TO`(SAP 表 ↔ NextERP 实体,复用 nexterp-vs-s4hana 研究);
- **交互本体(动词)**:应用服务与事件目录,含参数 schema、前置条件、幂等性标注;
- **角色本体(安全)**:模块 × 角色 × 读/写/审批矩阵,agent 权限从人继承。

### 5.3 分阶段路线图

| 阶段 | 内容 | 产出 | 成本 |
|------|------|------|------|
| **P0 静态本体** | 写脚本解析 `research/sap-database/**/*.md`(字段/主键/检查表/数据元素)→ 生成本体 CSV/JSON → 导入 Neo4j(或 PG+AGE) | ERP 参考知识图谱,先服务表结构研究本身(多跳查询:"哪些表引用了 T001?") | 低,纯脚本 |
| **P1 MCP 暴露** | 本体查询封装为 MCP server:查实体定义、字段口径、关系路径 | 开发/研究时 Claude 可直接问"ACDOCA 与 BKPF 什么关系";也是团队 Dogfooding | 低 |
| **P2 Agent 接地** | NL → 本体概念映射 → 生成 SQL/API 调用建议;输出侧按本体校验(字段类型、口径) | 可信的 NL 查询与报表生成;GraphRAG(向量+图混合) | 中 |
| **P3 动作层** | agent 经"受控动作"调用 Modulith 应用服务;写操作走事件 + 人工审批门(Palantir AIP 模式) | 从"读"到"写"的闭环,Agentic ERP 雏形 | 高,需权限设计 |

### 5.4 与 Spring Modulith 的天然契合

- **模块即领域**:Modulith 的模块边界与验证(`ApplicationModule`)强制了本体的领域划分;
- **事件即交互本体**:领域事件(SD 发货 → 触发 PP/CO)就是交互本体中的动作依赖图,事件监听清单可直接机读生成本体;
- **动作即应用服务**:服务接口签名 + 校验注解 = 交互本体的参数 schema 与前置条件;
- 这意味着 **NextERP 的本体可以大部分从代码自动派生**(类似 Palantir 的 Toolchain 思路),而非纯手工建模——规避 AIIA 报告指出的"专家成本高"痛点。

---

## 6. 风险与开放问题

1. **过度建模**:本体建设投入大,应始终从用例出发(先回答"图谱要回答什么业务问题"),避免为大而全建模;
2. **本体漂移**:代码/表结构演进后本体不同步——坚持"本体即代码"+ CI 校验(从代码生成 vs 手工维护部分做 diff);
3. **标准分裂**:W3C 体系 vs 属性图 vs 厂商私有(Palantir OSDK、SAP KG 均封闭),跨平台互操作仍是开放问题;
4. **输出侧校验不成熟**:业界主流仍停留在输入侧约束,输出侧本体校验是研究前沿,落地时先做最简(字段类型/引用/权限三项);
5. **安全继承**:agent 继承用户权限的粒度设计(行/列/动作级)必须在 P3 之前完成,否则写操作不可控。

---

## 7. 参考资料

### 官方/一手

- [Palantir — The Ontology system](https://palantir.com/docs/foundry/architecture-center/ontology-system)
- [SAP Knowledge Graph 产品页](https://www.sap.com/products/artificial-intelligence/knowledge-graph.html)
- [Gartner — 40% of Enterprise Apps Will Feature Task-Specific AI Agents by 2026(2025-08)](https://www.gartner.com/en/newsroom/press-releases/2025-08-26-gartner-predicts-40-percent-of-enterprise-apps-will-feature-task-specific-ai-agents-by-2026-up-from-less-than-5-percent-in-2025)
- [Gartner — Over 40% of Agentic AI Projects Will Be Canceled by End of 2027(2025-06)](https://www.gartner.com/en/newsroom/press-releases/2025-06-25-gartner-predicts-over-40-percent-of-agentic-ai-projects-will-be-canceled-by-end-of-2027)
- [Gartner — Forecast Analysis: Agentic AI in ERP Software, 2026](https://www.gartner.com/documents/7408830)

### 学术

- [Ontology-Constrained Neural Reasoning in Enterprise Agentic Systems(arXiv:2604.00555)](https://arxiv.org/abs/2604.00555)

### 中文社区/产业

- [TalkingData — 本体智能是什么?大模型与业务系统之间,多了个"语义中间层"(解读 AIIA/CCSA《本体智能研究报告(1.0)》)](https://www.talkingdata.com/insights-article.jsp?languagetype=zh_cn&id=29)
- [知乎 — 分类体系、本体论与知识图谱:企业AI知识基座和新一代AI Agent的三大基石](https://zhuanlan.zhihu.com/p/2052333009731315199)
- [中创元穹 OntoHub 本体智能平台](https://www.inforbus.com/OntoHub)

### 延伸阅读(检索发现,未逐篇精读)

- 知乎专栏《本体智能》系列(三)/(十):"企业AI的操作系统"、"从理念到实践"
- Neo4j Aura Agent / GraphRAG / Agent Memory 产品矩阵(见知乎基石文 §7)
- "When Do You Really Need RDF/OWL for Agentic AI?"、"Representing Agentic Tools in Knowledge Graphs"(Agent-as-a-Graph,MCP 基准)
- "Palantir Ontology vs Semantic Layer: Why Agents Need Both"
