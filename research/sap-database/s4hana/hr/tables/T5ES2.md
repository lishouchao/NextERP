# T5ES2 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5ES2.

- **字段总数**: 21
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FORBO` | Formula for calculating allowances | CHAR | 4 |
| 3 | `TRAMO` | Sequence Number | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `FORBO` | Formula for calculating allowances | CHAR | 4 | 0 | — | PES_FORBO |
| 🔑 | `TRAMO` | Sequence Number | CHAR | 3 | 0 | — | SEQNO |
|  | `DURTR` | Duration of allowance/reduction | DEC | 3 | 0 | — | PES_DURMO |
|  | `UNITR` | Time unit for duration | NUMC | 1 | 0 | — | PES_UNIMO |
|  | `PBTCC` | Discount in employee cont. for non-industrial risks (%) | DEC | 8 | 4 | — | PES_PBTCC |
|  | `PBECC` | Discount in company contribution to non-industrial risks (%) | DEC | 8 | 4 | — | PES_PBECC |
|  | `PBEIT` | Discount in company cont. for temporary incapacity (%) | DEC | 8 | 4 | — | PES_PBEIT |
|  | `PBEIM` | Discount in company cont. to challenge and death fund (%) | DEC | 8 | 4 | — | PES_PBEIM |
|  | `PBTFG` | Discount in employee contributions to FOGASA fund (%) | DEC | 8 | 4 | — | PES_PBTFG |
|  | `PBEFG` | Discount in company contribution to FOGASA fund (%) | DEC | 8 | 4 | — | PES_PBEFG |
|  | `PBEDE` | Discount in company cont. to unemployment insurance fund | DEC | 8 | 4 | — | PES_PBEDE |
|  | `PBTDE` | Discount in EE cont. to unemployment insurance fund (%) | DEC | 8 | 4 | — | PES_PBTDE |
|  | `PBTFP` | Discount in employee cont. to occupational training fund (%) | DEC | 8 | 4 | — | PES_PBTFP |
|  | `PBEFP` | Discount in company cont. to occupational training fund (%) | DEC | 8 | 4 | — | PES_PBEFP |
|  | `PBTHE` | Discount in employee contributions to overtime fund (%) | DEC | 8 | 4 | — | PES_PBTHE |
|  | `PBEHE` | Discount in company contribution to overtime fund (%) | DEC | 8 | 4 | — | PES_PBEHE |
|  | `PBTHS` | Discount in employee cont. to structural overtime fund (%) | DEC | 8 | 4 | — | PES_PBTHS |
|  | `PBEHS` | Discount in company contributions to structural overtime (%) | DEC | 8 | 4 | — | PES_PBEHS |
|  | `PBTCI` | Discount in employee cont. for non-industrial risks (%) | DEC | 8 | 4 | — | PES_PBTCC |
|  | `PBECI` | Discount in company contribution to non-industrial risks (%) | DEC | 8 | 4 | — | PES_PBECC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
