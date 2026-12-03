# T5DR3 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5DR3.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ANLAR` | Investment Type | CHAR | 4 |
| 3 | `VTMOD` | Contract Model | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ANLAR` | Investment Type | CHAR | 4 | 0 | T5DR1 | P01_ANLAR |
| 🔑 | `VTMOD` | Contract Model | CHAR | 4 | 0 | — | P01_VTMOD |
|  | `ERGNZ` | AVmG: Contract Model Can Be Amended Manually | CHAR | 1 | 0 | — | P01_ERGNZ |
|  | `EINERGNZ` | AVmG: Restrict Enhanceability of Contract Model | CHAR | 1 | 0 | — | P01_EINSCH_ERGNZ |
|  | `FP100` | AVmG: Contract Eligible for Subsidies as per Sec. 100 EStG | CHAR | 1 | 0 | — | P01_FP100 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5DR1` | `ANLAR` |
