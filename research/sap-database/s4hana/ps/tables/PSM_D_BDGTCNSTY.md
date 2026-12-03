# PSM_D_BDGTCNSTY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PSM_D_BDGTCNSTY.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: PS 项目系统
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `BDGT_CNSMPN_TYPE` | Budget Consumption Type | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BDGT_CNSMPN_TYPE` | Budget Consumption Type | CHAR | 2 | 0 | — | PSM_BDGT_CNSMPN_TYPE |
|  | `BDGT_RELEVANT_FOR_CNSTY` | Generic Budget Relevance For Budget Consumption Type | CHAR | 1 | 0 | — | PSM_BDGT_RELEVANT_FOR_CNSTY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
