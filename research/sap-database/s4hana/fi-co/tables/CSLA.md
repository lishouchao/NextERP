# CSLA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CSLA.

- **字段总数**: 24
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `LSTAR` | Activity Type | CHAR | 6 |
| 4 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `LSTAR` | Activity Type | CHAR | 6 | 0 | — | LSTAR |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `LEINH` | Activity Unit | UNIT | 3 | 0 | T006 | LEINH |
|  | `LATYP` | Activity Type Category | CHAR | 1 | 0 | — | LATYP |
|  | `LATYPI` | Variant Activity Type Category for Actual Postings | CHAR | 1 | 0 | — | LATYPI |
|  | `ERSDA` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `KSTTY` | Valid Cost Center Categories | CHAR | 8 | 0 | — | KSTTY |
|  | `AUSEH` | Output Unit | UNIT | 3 | 0 | T006 | AUSEH |
|  | `AUSFK` | Output factor | DEC | 5 | 2 | — | AUSFK |
|  | `VKSTA` | Allocation Cost Element | CHAR | 10 | 0 | * | VKSTA |
|  | `LARK1` | Indicator for component relevancy CO | CHAR | 1 | 0 | — | LARK1 |
|  | `LARK2` | Indicator: Component Relevance, HR | CHAR | 1 | 0 | — | LARK2 |
|  | `SPRKZ` | Lock Indicator | CHAR | 1 | 0 | — | SPRKZ |
|  | `HRKFT` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | * | HRKFT |
|  | `FIXVO` | Predistribution of fixed costs for acty type/bus. process | CHAR | 1 | 0 | — | CO_FIXVO |
|  | `TARKZ` | Price Indicator: Calculate Allocation Price | CHAR | 3 | 0 | TKA10 | TARKZ |
|  | `YRATE` | Price Calculation with Period-Based Average Prices | CHAR | 1 | 0 | — | CO_YRATE |
|  | `TARKZ_I` | Indicator: Actual Allocation Price | CHAR | 3 | 0 | TKA10 | CO_TARKZ_I |
|  | `MANIST` | Indicator: Confirm quantity manually in actual | CHAR | 1 | 0 | — | CO_MANIST |
|  | `MANPLAN` | Indicator: Plan quantity manually set. | CHAR | 1 | 0 | — | CO_MANPLAN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `LEINH`, `AUSEH` |
| `TKA10` | `TARKZ`, `TARKZ_I` |
| `TKA01` | `KOKRS` |
