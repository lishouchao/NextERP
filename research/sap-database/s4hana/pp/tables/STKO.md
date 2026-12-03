# STKO — SAP S/4HANA 表结构

> SAP table STKO has 5 primary key fields: MANDT,STLTY,STLNR,STLAL,STKOZ.

- **字段总数**: 37
- **主键字段**: 5
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STLTY` | BOM category | CHAR | 1 |
| 3 | `STLNR` | Bill of Material | CHAR | 8 |
| 4 | `STLAL` | Alternative BOM | CHAR | 2 |
| 5 | `STKOZ` | Internal counter | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `STLTY` | BOM category | CHAR | 1 | 0 | — | STLTY |
| 🔑 | `STLNR` | Bill of Material | CHAR | 8 | 0 | — | STNUM |
| 🔑 | `STLAL` | Alternative BOM | CHAR | 2 | 0 | — | STALT |
| 🔑 | `STKOZ` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `DATUV` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `TECHV` | Technical status from | CHAR | 12 | 0 | — | TECHV |
|  | `AENNR` | Change Number | CHAR | 12 | 0 | AENR | AENNR |
|  | `LKENZ` | Deletion Indicator | CHAR | 1 | 0 | — | LKENZ |
|  | `LOEKZ` | Deletion flag for BOMs | CHAR | 1 | 0 | — | LOKNZ |
|  | `VGKZL` | Previous header counter | NUMC | 8 | 0 | — | VGKZL |
|  | `ANDAT` | Date Record Created On | DATS | 8 | 0 | — | ANDAT |
|  | `ANNAM` | User who created record | CHAR | 12 | 0 | — | ANNAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `BMEIN` | Base Unit of Measure for BOM | UNIT | 3 | 0 | T006 | BASME |
|  | `BMENG` | Base quantity | QUAN | 13 | 3 | — | BASMN |
|  | `CADKZ` | CAD Indicator | CHAR | 1 | 0 | — | CADKZ |
|  | `LABOR` | Laboratory/design office | CHAR | 3 | 0 | T024L | LABOR |
|  | `LTXSP` | Long Text Language, for Creation of a Change Document | LANG | 1 | 0 | T002 | LTXSP_CP |
|  | `STKTX` | Alternative BOM Text | CHAR | 40 | 0 | — | STKTX |
|  | `STLST` | Bill of Material Status | NUMC | 2 | 0 | T415S | STLST |
|  | `WRKAN` | Plant where BOM or alternative/variant created | CHAR | 4 | 0 | T001W | WRKAN |
|  | `DVDAT` | Date of last date shift | DATS | 8 | 0 | — | DVDAT |
|  | `DVNAM` | Name of the user who carried out the date shift | CHAR | 12 | 0 | — | DVNAM |
|  | `AEHLP` | Date Shift Hierarchy Indicator | NUMC | 2 | 0 | — | CC_AEHLP |
|  | `ALEKZ` | ALE indicator | CHAR | 1 | 0 | — | CS_ALEKZ |
|  | `GUIDX` | Global identification of a BOM header change status | RAW | 16 | 0 | — | CS_GUIDB |
|  | `VALID_TO` | Valid-to date | DATS | 8 | 0 | — | DATUB |
|  | `ECN_TO` | Change Number To | CHAR | 12 | 0 | — | AENRA |
|  | `BOM_VERSN` | BOM Version | CHAR | 4 | 0 | — | CS_VERSN |
|  | `VERSNST` | BOM Version Status | CHAR | 2 | 0 | — | CS_VERSNST |
|  | `VERSNLASTIND` | Indicator: Latest Released BOM Version | CHAR | 1 | 0 | — | CS_VERSNLASTIND |
|  | `LASTCHANGEDATETIME` | UTC Time Stamp in Long Form (YYYYMMDDhhmmssmmmuuun) | DEC | 21 | 7 | — | TIMESTAMPL |
|  | `BOM_AIN_IND` | Relevant for BOM to AIN Handover | CHAR | 1 | 0 | — | CS_AIN_IND |
|  | `BOM_PREV_VERSN` | Predecessor Version of BOM | CHAR | 4 | 0 | — | CS_PREV_VERSN |
|  | `DUMMY_STKO_INCL_EEW_PS` | Data Element for Extensibility of Maintain BOM Header | CHAR | 1 | 0 | — | STKO_INCL_EEW |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AENR` | `AENNR` |
| `T000` | `MANDT` |
| `T001W` | `WRKAN` |
| `T002` | `LTXSP` |
| `T006` | `BMEIN` |
| `T024L` | `LABOR` |
| `T415S` | `STLST` |
