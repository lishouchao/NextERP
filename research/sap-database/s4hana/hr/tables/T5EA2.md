# T5EA2 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5EA2.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SIMBL` | Seniority: Payment symbol | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `SIMBL` | Seniority: Payment symbol | CHAR | 2 | 0 | — | PES_ASIMB |
|  | `ANOS` | Length of seniority time period in years | NUMC | 2 | 0 | — | PES_AANOS |
|  | `DIAS` | Length of a seniority time period in days | NUMC | 4 | 0 | — | PES_ADIAS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
