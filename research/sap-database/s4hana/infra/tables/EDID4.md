# EDID4 — SAP S/4HANA 表结构

> SAP table EDID4 has 4 primary key fields: MANDT,DOCNUM,COUNTER,SEGNUM.

- **字段总数**: 10
- **主键字段**: 4
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DOCNUM` | IDoc number | NUMC | 16 |
| 3 | `COUNTER` | Counter in cluster table | NUMC | 3 |
| 4 | `SEGNUM` | Number of SAP segment | NUMC | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `DOCNUM` | IDoc number | NUMC | 16 | 0 | — | EDI_DOCNUM |
| 🔑 | `COUNTER` | Counter in cluster table | NUMC | 3 | 0 | — | EDI_CLUSTC |
| 🔑 | `SEGNUM` | Number of SAP segment | NUMC | 6 | 0 | — | IDOCDSGNUM |
|  | `SEGNAM` | Name of SAP segment | CHAR | 30 | 0 | — | EDI_SEGNAM |
|  | `PSGNUM` | Number of the hierarchically higher SAP segment | NUMC | 6 | 0 | — | EDI_PSGNUM |
|  | `HLEVEL` | Hierarchy level | NUMC | 2 | 0 | — | EDI_HLEVEL |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `DTINT2` | Length field for VARC field | INT2 | 5 | 0 | — | EDI_DTINT2 |
|  | `SDATA` | Application data | LCHR | 1000 | 0 | — | EDI_SDATA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
