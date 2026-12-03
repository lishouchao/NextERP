# MAST — SAP S/4HANA 表结构

> SAP table MAST has 6 primary key fields: MANDT,MATNR,WERKS,STLAN,STLNR,STLAL.

- **字段总数**: 14
- **主键字段**: 6
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `WERKS` | Plant | CHAR | 4 |
| 4 | `STLAN` | BOM Usage | CHAR | 1 |
| 5 | `STLNR` | Bill of Material | CHAR | 8 |
| 6 | `STLAL` | Alternative BOM | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
| 🔑 | `STLAN` | BOM Usage | CHAR | 1 | 0 | T416 | STLAN |
| 🔑 | `STLNR` | Bill of Material | CHAR | 8 | 0 | — | STNUM |
| 🔑 | `STLAL` | Alternative BOM | CHAR | 2 | 0 | — | STALT |
|  | `LOSVN` | From Lot Size | QUAN | 13 | 3 | — | LOSVN |
|  | `LOSBS` | To Lot Size | QUAN | 13 | 3 | — | LOSBS |
|  | `ANDAT` | Date Record Created On | DATS | 8 | 0 | — | ANDAT |
|  | `ANNAM` | User who created record | CHAR | 12 | 0 | — | ANNAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `CSLTY` | Indicator: configured material (material variant) | CHAR | 1 | 0 | — | CSLTY |
|  | `MATERIAL_BOM_KEY` | Material BOM Concatenated Key | CHAR | 90 | 0 | — | CS_MATBOM_KEY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T416` | `STLAN` |
