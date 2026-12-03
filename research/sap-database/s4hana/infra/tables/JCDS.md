# JCDS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table JCDS.

- **字段总数**: 12
- **主键字段**: 4
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJNR` | Object number | CHAR | 22 |
| 3 | `STAT` | Object status | CHAR | 5 |
| 4 | `CHGNR` | Change number | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJNR` | Object number | CHAR | 22 | 0 | JEST | J_OBJNR |
| 🔑 | `STAT` | Object status | CHAR | 5 | 0 | — | J_STATUS |
| 🔑 | `CHGNR` | Change number | NUMC | 3 | 0 | — | J_CHGNR |
|  | `USNAM` | User name of the person responsible in change document | CHAR | 12 | 0 | — | CDUSERNAME |
|  | `UDATE` | Creation date of the change document | DATS | 8 | 0 | — | CDDATUM |
|  | `UTIME` | Time changed | TIMS | 6 | 0 | — | CDUZEIT |
|  | `TCODE` | Transaction code | CHAR | 4 | 0 | — | OLD_TCODE |
|  | `CDTCODE` | Transaction in which a change was made | CHAR | 20 | 0 | TSTC | CDTCODE |
|  | `INACT` | Indicator: Status Is Inactive | CHAR | 1 | 0 | — | J_INACT |
|  | `CHIND` | Change Indicator | CHAR | 1 | 0 | — | J_CHIND |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `JEST` | `OBJNR` |
| `T000` | `MANDT` |
| `TSTC` | `CDTCODE` |
