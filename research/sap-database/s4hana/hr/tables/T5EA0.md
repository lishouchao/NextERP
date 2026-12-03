# T5EA0 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5EA0.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ESQUE` | Seniority calculation procedure | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ESQUE` | Seniority calculation procedure | CHAR | 8 | 0 | — | PES_AESQU |
|  | `MTDEV` | Seniority: Payment method | CHAR | 2 | 0 | T5EA1 | PES_AMTDV |
|  | `MTVAL` | Seniority: Valuation method | NUMC | 3 | 0 | T5EA3 | PES_AMTVL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5EA1` | `MTDEV` |
| `T5EA3` | `MTVAL` |
