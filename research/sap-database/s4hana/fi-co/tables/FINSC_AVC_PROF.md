# FINSC_AVC_PROF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_AVC_PROF.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PROFILE` | Budget Availability Control: Profile | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PROFILE` | Budget Availability Control: Profile | CHAR | 6 | 0 | — | FCO_AVC_PROFILE |
|  | `PROFILE_TYPE` | Budget Availability Control: Profile Type | CHAR | 2 | 0 | — | FCO_AVC_PROFILE_TYPE |
|  | `TIME_RANGE` | Budget Availability Control: Time Range | CHAR | 1 | 0 | — | FCO_AVC_TIME_RANGE |
|  | `BUDGET_CURRENCY_TYPE` | Budget Availability Control: Budget Currency Type | CHAR | 2 | 0 | — | FCO_AVC_BUDGET_CURRENCY_TYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
