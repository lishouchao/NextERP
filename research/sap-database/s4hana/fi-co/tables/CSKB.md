# CSKB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CSKB.

- **字段总数**: 20
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `KSTAR` | Cost Element | CHAR | 10 |
| 4 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `KSTAR` | Cost Element | CHAR | 10 | 0 | CSKA | KSTAR |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `KATYP` | Cost element category | CHAR | 2 | 0 | — | KATYP |
|  | `ERSDA` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `EIGEN` | Cost element attributes | CHAR | 8 | 0 | — | EIGEN |
|  | `PLAZU` | Indicator for Planning Access | CHAR | 1 | 0 | — | PLAZU |
|  | `PLAOR` | Indicator for the Planning Location | CHAR | 1 | 0 | — | PLAOR |
|  | `PLAUS` | Indicators for Planning User | CHAR | 2 | 0 | — | PLAUS |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `MGEFL` | Indicator for Recording Consumption Quantities | CHAR | 1 | 0 | — | MGEFL |
|  | `MSEHI` | Unit of Measurement | UNIT | 3 | 0 | T006 | MSEHI |
|  | `DEAKT` | Indicator: Cost Element Deactivated | CHAR | 1 | 0 | — | CO_DEAKT |
|  | `LOEVM` | Indicator: Cost Element Is Flagged for Deletion | CHAR | 1 | 0 | — | CO_LOEFL |
|  | `LAST_CHANGED_TS` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `AUFNR` |
| `CSKA` | `KSTAR` |
| `CSKS` | `KOSTL` |
| `T006` | `MSEHI` |
| `T8JJ` | `RECID` |
| `TKA01` | `KOKRS` |
