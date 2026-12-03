# CDPOS — SAP S/4HANA 表结构

> SAP table CDPOS has 8 primary key fields: MANDANT,OBJECTCLAS,OBJECTID,CHANGENR,TABNAME,TABKEY,FNAME,CHNGIND.

- **字段总数**: 16
- **主键字段**: 8
- **所属模块**: ECC infra
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `OBJECTCLAS` | Object class | CHAR | 15 |
| 3 | `OBJECTID` | Object Value | CHAR | 90 |
| 4 | `CHANGENR` | Change Number of Document | CHAR | 10 |
| 5 | `TABNAME` | Table Name | CHAR | 30 |
| 6 | `TABKEY` | Changed table record key | CHAR | 70 |
| 7 | `FNAME` | Field Name | CHAR | 30 |
| 8 | `CHNGIND` | Type of Change | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJECTCLAS` | Object class | CHAR | 15 | 0 | — | CDOBJECTCL |
| 🔑 | `OBJECTID` | Object Value | CHAR | 90 | 0 | — | CDOBJECTV |
| 🔑 | `CHANGENR` | Change Number of Document | CHAR | 10 | 0 | CDHDR | CDCHANGENR |
| 🔑 | `TABNAME` | Table Name | CHAR | 30 | 0 | — | TABNAME |
| 🔑 | `TABKEY` | Changed table record key | CHAR | 70 | 0 | — | CDTABKEY |
| 🔑 | `FNAME` | Field Name | CHAR | 30 | 0 | — | FIELDNAME |
| 🔑 | `CHNGIND` | Type of Change | CHAR | 1 | 0 | — | CDCHNGIND |
|  | `TEXT_CASE` | Flag: X=Text change | CHAR | 1 | 0 | — | CDXFELD |
|  | `UNIT_OLD` | Change documents, unit referenced | UNIT | 3 | 0 | — | CDUNIT |
|  | `UNIT_NEW` | Change documents, unit referenced | UNIT | 3 | 0 | — | CDUNIT |
|  | `CUKY_OLD` | Change documents, referenced currency | CUKY | 5 | 0 | TCURC | CDCUKY |
|  | `CUKY_NEW` | Change documents, referenced currency | CUKY | 5 | 0 | TCURC | CDCUKY |
|  | `VALUE_NEW` | New contents of changed field | CHAR | 254 | 0 | — | CDFLDVALN |
|  | `VALUE_OLD` | Old contents of changed field | CHAR | 254 | 0 | — | CDFLDVALO |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `CUKY_OLD`, `CUKY_NEW` |
| `CDHDR` | `CHANGENR` |
| `T000` | `MANDANT` |
