# T8JM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JM.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `FUNDGROUP` | JV Funding group | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `FUNDGROUP` | JV Funding group | CHAR | 6 | 0 | — | JV_FUNDGP |
|  | `TDFORM` | Form name | CHAR | 16 | 0 | — | TDFORM |
|  | `BRFORM` | Layout set name for Branch Letters | CHAR | 16 | 0 | — | JV_TDFORM |
|  | `OUTPUT_TYPE` | Output Type for PDF Display | CHAR | 1 | 0 | — | JV_OUTPUTTYPE |
|  | `VNAME_LEAD` | JV Funding Lead Venture | CHAR | 6 | 0 | T8JV | JV_FUNDING_VNAME_LEAD |
|  | `ETYPE_LEAD` | JV Funding Lead Equity Type | CHAR | 3 | 0 | T8JE | JV_FUNDING_ETYPE_LEAD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8JE` | `ETYPE_LEAD` |
| `T8JV` | `VNAME_LEAD` |
