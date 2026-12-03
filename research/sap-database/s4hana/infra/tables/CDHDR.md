# CDHDR — SAP S/4HANA 表结构

> SAP table CDHDR has 4 primary key fields: MANDANT,OBJECTCLAS,OBJECTID,CHANGENR.

- **字段总数**: 15
- **主键字段**: 4
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `OBJECTCLAS` | Object class | CHAR | 15 |
| 3 | `OBJECTID` | Object Value | CHAR | 90 |
| 4 | `CHANGENR` | Change Number of Document | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJECTCLAS` | Object class | CHAR | 15 | 0 | — | CDOBJECTCL |
| 🔑 | `OBJECTID` | Object Value | CHAR | 90 | 0 | — | CDOBJECTV |
| 🔑 | `CHANGENR` | Change Number of Document | CHAR | 10 | 0 | — | CDCHANGENR |
|  | `USERNAME` | User name of the person responsible in change document | CHAR | 12 | 0 | — | CDUSERNAME |
|  | `UDATE` | Creation date of the change document | DATS | 8 | 0 | — | CDDATUM |
|  | `UTIME` | Time changed | TIMS | 6 | 0 | — | CDUZEIT |
|  | `TCODE` | Transaction in which a change was made | CHAR | 20 | 0 | TSTC | CDTCODE |
|  | `PLANCHNGNR` | Planned change number | CHAR | 12 | 0 | — | PLANCHNGNR |
|  | `ACT_CHNGNO` | Change number of the document created by this change | CHAR | 10 | 0 | — | CD_CHNGNO |
|  | `WAS_PLANND` | Flag: Change created from planned changes | CHAR | 1 | 0 | — | CD_PLANNED |
|  | `CHANGE_IND` | Type of Change to Application Object | CHAR | 1 | 0 | — | CDCHNGINDH |
|  | `LANGU` | Language Key | LANG | 1 | 0 | * | LANGU |
|  | `VERSION` | 3-Byte field | CHAR | 3 | 0 | — | CHAR3 |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDANT` |
| `TSTC` | `TCODE` |
