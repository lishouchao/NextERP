# TKO08 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKO08.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `ABKRS` | Processing group | NUMC | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `ABKRS` | Processing group | NUMC | 2 | 0 | — | AUFABKRS |
|  | `AUMLG` | Identifier for Settlement to Cost Center | CHAR | 1 | 0 | — | AUMLG |
|  | `ASACH` | Flag for Settlement to G/L Account | CHAR | 1 | 0 | — | ASACH |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
| `TKA01` | `KOKRS` |
