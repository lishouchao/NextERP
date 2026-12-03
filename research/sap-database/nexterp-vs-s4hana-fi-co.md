# NextERP vs S/4HANA 财务模块数据库对比研究

> 对比对象:NextERP `backend-modulith` 实际实现 vs S/4HANA FI/CO(参考 `s4hana/fi-co/` 225 张表的研究资料)
> 对比日期:2026-11-23
> 结论先行:NextERP 走的是 **ECC 范式化 + 中国会计本土化** 路线,有意拒绝了 ACDOCA 宽表;两边差距不在"表结构优劣",而在 **覆盖面**(225 vs 26 张表)与 **财务工程能力**(平行账、拆分、子账簿)。

## 1. 总览:规模与定位

| 维度 | S/4HANA FI/CO | NextERP FI/CO |
|------|--------------|---------------|
| 表数量 | 225 张(含配置 T0xx 系列) | FI 13 张 + CO 11 张 = 24 张 |
| 核心交易表 | ACDOCA(492 字段宽表) | fi_journal_entry_hdr/itm(约 50 字段/行项目) |
| 余额策略 | 无聚合表,列存实时聚合 | fi_account_balance 预聚合表 |
| 标识体系 | Client(MANDT) + 自然主键 | tenant_id + 代理主键(Long id) |
| 币种模型 | 单行 7 种平行货币金额 | 单行 2 种(交易币 + 本位币) |
| 分类账 | RLDNR 多分类账入主键 | 单分类账,无 Ledger 概念 |

NextERP 的 24 张表按定位分三类:

- **SAP 风格层**(`Fi*`/`Co*`):映射 SAP T0xx 配置表 + 凭证模型
- **中式本土层**(`Fin*` + 部分 `Fi*` 字段):凭证字、辅助核算、审批流
- **业务集成层**:`department_id`、`material_id` 等 ID 直连其他模块(SAP 用代码弱关联)

⚠️ 注意:两套 FI 模型并存(`Fin*` 旧模型 vs `Fi*` 新模型),字段高度重叠但互不引用,属于迁移中的过渡态,见 §7。

## 2. 凭证模型:ACDOCA vs fi_journal_entry_*

### 2.1 结构对比

```
S/4HANA                          NextERP
─────────────────────────        ─────────────────────────
ACDOCA (单表 492 字段)            fi_journal_entry_hdr (凭证头, ~35 字段)
  FI + CO + AA + ML + CO-PA      fi_journal_entry_itm (行项目, ~50 字段)
  按行项目冗余全部维度              fi_account_balance (预聚合余额)
  ↓ 列存实时聚合
IGLACCTBALANCE (视图)
```

| 能力 | ACDOCA | fi_journal_entry_* |
|------|--------|-------------------|
| CO 行项目 | 同表(RCNTR/RPRCTR/RACTIVITY...) | ✅ 同表内置(cost_center_id、profit_center_id、internal_order)— 相当于自发实现了 ACDOCA 的"FI/CO 合一" |
| 资产 (AA) 行项目 | 同表 | ❌ 无资产模块 |
| 物料分类账 | 同表 | ❌ 估值在 MM 模块 MmMaterialValuation |
| 多分类账 | RLDNR 入主键,可平行账 | ❌ 单账簿 |
| 多货币 | HSL/TSL/KSL/OSL/CSL/GSL/RSL 7 列 | amount + amount_dc 两列 |
| 凭证拆分 Document Splitting | T8G01/T8G02 驱动,按段/利润中心自动拆行 | ❌ 无 |
| 汇率 | 多类型汇率列 | 头表单个 exchange_rate |
| 借贷标识 | DRCRK(S/H) | debit_credit(D/C),注释明确 |

### 2.2 键设计

| | S/4HANA | NextERP |
|--|---------|---------|
| 主键 | 自然键 `MANDT+RLDNR+RBUKRS+GJAHR+BELNR+DOCLN` | 代理键 `id`(Long)+ 唯一约束 `(tenant_id, company_code, fiscal_year, document_number)` |
| 行号 | DOCLN 6 位(支持拆分子行) | line_item Integer(3 位语义) |
| 号码段 | NRIV 全局号码范围对象 | 文档类型上 number_range_code + numbering_strategy + allow_manual_no |

代理键 + 唯一约束的组合意味着:NextERP 靠 DB 约束保证唯一,但号码回收、跨年号码段等 SAP NRIV 能力只有部分(号码段在 fi_document_type 上,不按年分段)。

### 2.3 生命周期:草稿/审批 vs 过账即最终

这是**方向性差异**,S/4HANA 没有,NextERP 加了:

| 概念 | S/4HANA | NextERP |
|------|---------|---------|
| 草稿 | 无(预过账用"暂存凭证" Parking,仍是 ACDOCA 记录) | `doc_status=DRAFT` + `is_posted` |
| 审批 | 无内置(走工作流引擎) | `approval_status` + `approved_by/at` + 文档类型挂 `approval_wf_code` |
| 冲销 | 冲销凭证(新凭证,引用原凭证) | 同:`is_reversed` + `reversed_doc_id` + 冲销文档类型 `reverse_doc_type` ✅ 对齐 |
| 删除 | 凭证不可物理删,只能冲销 | `is_deleted` 软删除 |
| 并发控制 | ABAP 锁对象 | `lock_version` 乐观锁 |
| 审计 | 变更文档 CDHDR/CDPOS + 时间戳 | created/updated_by+at 审计列 |

### 2.4 维度字段的编码风格

NextERP 行项目大量采用 **`xxx_id` + `xxx_code` + `xxx_name` 三联冗余**(cost_center_id/cost_center_code、aux_customer_id/aux_customer_code/aux_customer_name...)。S/4HANA 只存代码(RCNTR CHAR(10)),名称靠 JOIN 文本表。

- 好处:报表免 JOIN,PostgreSQL 行存下读取友好
- 代价:主数据改名时需要刷历史行(易不一致),且 `partner_type` 泛化字段(partner_id + partner_type + partner_code)是弱类型,不如 SAP 的 KUNNR/LIFNR 独立列可加外键约束

## 3. 主数据对比

### 3.1 科目主数据:SKA1/SKB1 两层 vs fi_gl_account 单表

| | S/4HANA | NextERP |
|--|---------|---------|
| 层级 | SKA1(账套层)+ SKB1(公司代码层)两张表 | fi_gl_account 一张表,coa_id 关联账套 |
| 科目组 | KTOKS + T077S 区间校验 | fi_account_group,带 account_range_from/to 区间字段 ✅ 等价 |
| 合并科目 | BILKT 集团科目 | group_account ✅ |
| 未清项管理 | SKB1 MITKZ / GOAJ | open_item_mgmt、line_item_mgmt 布尔 ✅ |
| 现金流量归类 | FAGL_* 现金流量配置表 | cash_flow_type CHAR(2) 内联简化 |
| S/4 新特性 | GLACCOUNT_TYPE/SUBTYPE(1=资产负债表,2=损益...) | account_type CHAR(2) + is_balance_sheet/is_profit_and_loss 双标记(冗余但更直白) |
| 层级树 | 无(SAP 科目是平的) | parent_id + account_level + is_leaf —— **NextERP 有,SAP 没有** ✅ |
| 多语言 | SKAT 独立文本表,任意语言 | account_name + account_name_en 内联两语 |

### 3.2 配置表映射

| S/4HANA | NextERP | 差异说明 |
|---------|---------|---------|
| T001 公司代码 | ❌ **无表** | company_code 只是 varchar(4) 字段散落各表,无主数据、无外键。**最明显的缺口** |
| T004/T004F 账套 | fi_chart_of_accounts | 加 is_group_coa(集团账套)、coa_type ✅ |
| T003 凭证类型 | fi_document_type | 扩展:凭证字 voucher_word(记/收/付/转)、审批流字段 —— 中式扩展 |
| T007A/T007F/T030K 税码 | fi_tax_code | 进/销项科目直接内联(input/output_tax_account_id),SAP 是三张配置表 |
| T052 付款条件 | fi_payment_term | 两段折扣 ✅ 等价;加 apply_scope 应用范围 |
| T009 财政年度变体 | fin_accounting_period | **模型不同**:SAP 是"变体+规则"配置,NextERP 是逐年逐期的实例行(含启闭状态、关闭人),更像中国账期管理 |
| T012/T012K 银行 | ❌ 无 | 无银行主数据 |
| CEPC/CEPCT 利润中心 | ❌ **无表** | profit_center 只是行项目上的 varchar(10),无主数据、无层级、无文本 |
| FAGL_SEGM 段 | ❌ 无 | segment 同上,纯字段 |
| TKA01 控制范围 | ❌ 无表 | controlling_area 是各 CO 表上的 varchar(4) 字段 |
| TKA05/CSKT 成本中心文本 | cost_center_name 内联 | — |

**规律**:凡是"组织级主数据"(公司代码、利润中心、控制范围、段),NextERP 都退化为 varchar 字段;凡是"业务规则配置"(凭证类型、税码、付款条件),NextERP 都建了表且做了单表内联简化。这个取舍对小规模单租户够用,但多公司/多组织场景下 T001/CEPC 缺失会阻塞(无法配置公司级参数、无法校验代码合法性)。

## 4. CO 模块对比

| S/4HANA | NextERP | 差异 |
|---------|---------|------|
| CSKS 成本中心 | co_cost_center | ✅ 等价 + **department_id 关联 HR 模块**(SAP 没有,SAP 走组织管理 OM) |
| SETNODE/TKKH1 标准层级 | co_cost_center_group 自引用树 | ✅ 简化等价 |
| CSKA/KA03 成本要素 | co_cost_element | ⚠️ S/4HANA 已把**初级成本要素并入 GL 科目**(GLACCOUNT_TYPE=3),只有次级要素独立;NextERP 仍全量独立建表,是对齐 ECC 的做法 |
| KLART 作业类型 | co_activity_type | ✅ |
| 作业价格(KLxx/TKA10) | co_activity_price | ✅ 加了 version 字段(计划价格版本),SAP 用价格类型区分 |
| COEP CO 行项目 | ❌ **无 CO 行项目表** | CO 发生额直接写到 fi_journal_entry_itm 的维度字段上 —— 即 NextERP 靠"FI/CO 合一凭证"实现了 ACDOCA 的核心思想,但没有独立的 CO 行项目流(内部订单结转、作业分摊无落表) |
| COSP/COSS 汇总 | ❌ 无汇总表 | co_internal_order.actual_cost / budget_amount 反规范化在单据头上,只能看订单维度,无成本中心年度汇总 |
| 结转规则 COBRB/COBRA | co_settlement_rule | ✅ 简化 |
| 生产成本估算 CKIS/CKHS | co_cost_estimate + co_cost_component | NextERP 加了 material/labor/machine/overhead_cost 五个汇总列(中式成本结构),SAP 是纯行项目 + CKHSS 分级汇总 |
| CO-PA CE1*/CE4* + TKEB | co_pa_dimension + co_profitability_segment | **自主设计**:dimension 表定义特征元数据(相当于 TKEB 特征注册),segment 表是宽的实例行(含 margin1/margin2 分级贡献)。比 SAP 的特征-值拆分简单,但特征是封闭集合,不可配置扩展 |
| 合资企业 T8J* (~20 表) | ❌ 无 | — |
| CO-PC 物料分类账 CKML* | ❌ 无 | MM 侧 MmMaterialValuation 承担部分职能 |

## 5. 完全缺失的领域(S/4HANA 有 → NextERP 无)

按业务影响排序:

| 领域 | S/4HANA 表 | 业务影响 |
|------|-----------|---------|
| **固定资产会计 AA** | ANLA/ANLB/ANLC/ANKA/ANEP/ANLP + FAAV_* | 高。目前资产行项目无处落,折旧无法过账(需新建模块或复用 co_internal_order) |
| **应收/应付子账簿** | BSID/BSIK/BSAD/BSAK(未清项)+ KNC1/LFC1(余额) | 高。目前靠行项目上的 clearing_date/clearing_doc_id + aux_customer_id 承担"未清项"职能,账龄分析、对账单要全表扫 fi_journal_entry_itm |
| **平行分类账** | T881/FINSC_LEDGER + ACDOCA.RLDNR | 中。多准则/集团报告(如同时按中国准则+IFRS)目前不可能 |
| **凭证拆分** | T8G01/T8G02 | 中。按段/利润中心的资产负债表不平衡 |
| **银行会计** | T012/T012K + FEBKO/FEBEP/FEBCL 电子对账单 | 中。银行对账无落表 |
| **业务伙伴 BP** | BUT000/BUT100/CVI_* | 中。设计指南已决定采纳,但 SalCustomer/SupSupplier 仍是两套独立表,未统一 |
| 支付运行/催款 | T042F/T042Z、T047M、FARP_* | 低(手工付款可替代) |
| 信用管理 | UKM_ITEM | 低(SD 侧有 SdCreditMaster 简化版) |
| 法定预扣税 | T059Q/WITH_CTNCOKEY | 低 |
| JV/PS 财务 | T8J*、项目财务 | 低 |

## 6. 技术约定差异速查

| 维度 | S/4HANA | NextERP | 评价 |
|------|---------|---------|------|
| 租户隔离 | MANDT 3 字符,内核强制 | tenant_id 显式列,应用层过滤 | 概念同源;NextERP 风险在"漏加过滤",建议全表强制 unique/索引含 tenant_id |
| 金额精度 | CURR 23,2 | BigDecimal 23,2 | ✅ 完全对齐 |
| 数量精度 | QUAN 23,3 | 23,4 | 微差,无碍 |
| 时间有效性 | BEGDA/ENDDA '99991231' | valid_from/valid_to(CO 主数据有) | ✅ CO 对齐;FI 主数据(科目)无区间有效性,科目停用靠 status |
| 删除策略 | 不可删,冲销/停用标记(XLOEV) | is_deleted 软删 + status | 双轨并存,status 对齐 XLOEV ✅ |
| 文本表 | 独立 xxT 表,SAPScript 多语言 | name/name_en 内联 | NextERP 只支持两语,够用 |
| 反规范化 | 极少(列存 JOIN 快) | 大量(id+code+name 三联) | PostgreSQL 行存下的合理选择 |
| 聚合 | 取消聚合表,实时算 | 保留 fi_account_balance 12 期借/贷 24 列 | 按设计指南刻意保留(GLT0 风格);SAP 的 HSL01..16 是带符号累计余额,NextERP 是期间借+贷分离,语义不同 |

`fi_account_balance` 细节:12 期 × 借/贷 + year_debit/credit + opening/ending_balance,唯一键 (tenant_id, company_id, account_id, fiscal_year, currency_code)。相比 GLT0 少了**货币维度之外的分类账/期间变体**维度,多了 opening/ending(SAP 没有,SAP 期末 = 期初+累计,靠计算)。注意主键用的是 `company_id`(Long)而不是 company_code —— 同一模型里两种公司标识混用(hdr 用 code,balance 用 id),**容易出对不上的查询**。

## 7. 双模型并存问题(过渡态)

```
fin_account / fin_voucher / fin_voucher_entry / fin_accounting_period   ← 旧(中式)
fi_gl_account / fi_journal_entry_hdr / fi_journal_entry_itm / fi_account_balance ... ← 新(SAP式)
```

| | Fin*(旧) | Fi*(新) |
|--|----------|---------|
| 科目 | fin_account(code 50 位长,自带余额列) | fi_gl_account(10 位,余额走 fi_account_balance) |
| 凭证 | fin_voucher + entry(摘要 500 字、审批三段式) | fi_journal_entry_hdr/itm(source_type/source_document 关联业务单据) |
| 账期 | fin_accounting_period(含凭证号段) | fiscal_year + fiscal_period 字段,无独立表 |
| 辅助核算 | aux_customer/dept/employee/project | aux_* 全套 + partner_* + 维度字段 |

新模型明显更完整(汇率、冲销、税、付款条件、清账),但两套共存导致:科目余额可能双源(fin_account 直接冗余 vs fi_account_balance)、账期双源、辅助核算双套。建议明确 Fin* 的退役计划,否则报表口径会分叉。

## 8. 借鉴建议(按优先级)

1. **补组织主数据三件套**:company_code(t001)、profit_center(cepc)、controlling_area(tka01)。这是把 varchar 升级为可校验、可配置主数据的最低成本改造,行项目字段可平滑保留 code。
2. **应收/应付未清项落表**:新建 fi_customer_open_item / fi_supplier_open_item(或统一 fi_open_item),从 fi_journal_entry_itm 抽取 partner 维度行,账龄/对账才可行 —— 这是对齐 ECC BSID/BSIK 而非 ACDOCA 的选择,符合既定设计策略。
3. **单行双币 → 双币金额列对齐**:amount/amount_dc 之外,若需平行记账(如报关税基),预留第三币种列即可,不必上 7 币制。
4. **CO 行项目流**:若要支持费用分摊/作业结转,需要一张 co_posting 行项目表(对齐 COEP),否则 co_internal_order.actual_cost 这类汇总列将无处产生。
5. **明确 Fin* 退役路线**:以 Fi* 为准,写迁移映射文档(fin_voucher → fi_journal_entry_hdr 等)。
6. **凭证号按年分段**:fi_document_type 的号段建议按 fiscal_year 扩一维(对齐 SAP NRIV 的 GJAHR 维度),跨年才不会号枯竭。

## 参考

- `s4hana/fi-co/README.md` — ACDOCA/BP/AA/ML 综述
- `s4hana/fi-co/tables/` — 225 张表逐表结构(ACDOCA 492 字段)
- `migration/ecc-vs-s4hana-comparison.md` — ECC→S/4 迁移对比
- `nexterp-postgresql-design-guide.md` — NextERP 设计策略(拒绝宽表、保留聚合表的依据)
- 实体源码:`backend-modulith/src/main/java/com/nexterp/business/finance/domain/model/`、`.../controlling/domain/model/`
