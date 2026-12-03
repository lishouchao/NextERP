# T51RK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T51RK.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RULNR` | Remittance rule | NUMC | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RULNR` | Remittance rule | NUMC | 5 | 0 | — | RULNR |
|  | `DEPOS` | Transfer interval | CHAR | 1 | 0 | — | DEPOS |
|  | `DEPLT` | Postponement of transfer | NUMC | 3 | 0 | — | DEPLT |
|  | `GRANR` | Number of grace period | NUMC | 3 | 0 | — | GRANR |
|  | `GRATY` | Type of grace period | CHAR | 1 | 0 | — | GRATY |
|  | `LAND1` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
|  | `ZLSCH` | Payment Method | CHAR | 1 | 0 | T042Z | DZLSCH |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `LAND1` |
| `T042Z` | `ZLSCH` |
