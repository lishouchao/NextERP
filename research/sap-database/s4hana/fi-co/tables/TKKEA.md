# TKKEA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKKEA.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KKART` | Costing Variant (Corresponds to KLVAR) | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KKART` | Costing Variant (Corresponds to KLVAR) | CHAR | 4 | 0 | — | KKART |
|  | `PRVFN` | Pricing Procedure | CHAR | 1 | 0 | — | PRVFN |
|  | `KPROF` | Costing profile | CHAR | 4 | 0 | — | KPROF |
|  | `BZOBJ` | Reference Object | CHAR | 1 | 0 | — | BZOBJ |
|  | `NUMKR` | Number Range | CHAR | 2 | 0 | — | NUMKR |
|  | `VERTG` | Periodic Distribution Indicator | CHAR | 1 | 0 | — | VERTG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
