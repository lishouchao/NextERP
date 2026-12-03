# CSKR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CSKR.

- **字段总数**: 15
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `RESRC` | Resource | CHAR | 10 |
| 4 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `RESRC` | Resource | CHAR | 10 | 0 | — | CO_RESSOURCE |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `RTYPE` | Resource type | CHAR | 1 | 0 | — | TYPE_RESSOURCE |
|  | `REINH` | Resource Unit | UNIT | 3 | 0 | T006 | MEINH_RESSOURCE |
|  | `RKSTA` | Cost Element Under Which the Resource Can be Updated | CHAR | 10 | 0 | CSKB | KSTAR_RESSOURCE |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `EXTNR` | Base Planning Object (External Number) | CHAR | 18 | 0 | CKBS | EXTNR |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `INFNR` | Number of purchasing info record | CHAR | 10 | 0 | EINA | INFNR |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `ERFDT` | Entered On | DATS | 8 | 0 | — | ERFDT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CKBS` | `EXTNR` |
| `CSKB` | `RKSTA` |
| `EINA` | `INFNR` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T006` | `REINH` |
| `T024E` | `EKORG` |
| `TKA01` | `KOKRS` |
