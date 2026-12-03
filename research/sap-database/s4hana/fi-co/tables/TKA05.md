# TKA05 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKA05.

- **字段总数**: 12
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOSAR` | Cost Center Category | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KOSAR` | Cost Center Category | CHAR | 1 | 0 | — | KOSAR |
|  | `BKZKP` | Lock Indicator for Actual Primary Postings | CHAR | 1 | 0 | — | BKZKP |
|  | `BKZKS` | Lock Indicator for Actual Secondary Costs | CHAR | 1 | 0 | — | BKZKS |
|  | `BKZER` | Lock Indicator for Actual Revenue Postings | CHAR | 1 | 0 | — | BKZER |
|  | `BKZOB` | Lock Indicator for Commitment Update | CHAR | 1 | 0 | — | BKZOB |
|  | `PKZKP` | Lock Indicator for Plan Primary Costs | CHAR | 1 | 0 | — | PKZKP |
|  | `PKZKS` | Lock Indicator for Plan Secondary Costs | CHAR | 1 | 0 | — | PKZKS |
|  | `PKZER` | Lock Indicator for Planning Revenues | CHAR | 1 | 0 | — | PKZER |
|  | `VMETH` | Indicator for Allowed Allocation Methods | CHAR | 2 | 0 | — | VMETH |
|  | `MGEFL` | Indicator for Recording Consumption Quantities | CHAR | 1 | 0 | — | MGEFL |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFKB` | `FUNC_AREA` |
