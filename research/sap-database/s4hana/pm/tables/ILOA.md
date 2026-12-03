# ILOA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table ILOA.

- **字段总数**: 48
- **主键字段**: 2
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ILOAN` | Location and account assignment for technical object | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ILOAN` | Location and account assignment for technical object | CHAR | 12 | 0 | — | ILOAN |
|  | `TPLNR` | Functional Location | CHAR | 30 | 0 | IFLOT | TPLNR |
|  | `ABCKZ` | ABC Indicator for Technical Object | CHAR | 1 | 0 | T370C | ABCKZ |
|  | `ABCKZI` | Data origin for ABC indicator field | CHAR | 1 | 0 | — | INH_ABCKZI |
|  | `EQFNR` | Sort Field | CHAR | 30 | 0 | — | EQFNR |
|  | `EQFNRI` | Data origin for sort field | CHAR | 1 | 0 | — | INH_EQFNRI |
|  | `SWERK` | Maintenance Plant | CHAR | 4 | 0 | T001W | SWERK |
|  | `SWERKI` | Data origin for maintenance plant field | CHAR | 1 | 0 | — | INH_SWERKI |
|  | `STORT` | Location of maintenance object | CHAR | 10 | 0 | T499S | PMLOC |
|  | `STORTI` | Data origin for location field | CHAR | 1 | 0 | — | INH_STORTI |
|  | `MSGRP` | Room | CHAR | 8 | 0 | — | RAUMNR |
|  | `MSGRPI` | Data origin for room number field | CHAR | 1 | 0 | — | INH_MSGRPI |
|  | `BEBER` | Plant Section | CHAR | 3 | 0 | T357 | BEBER |
|  | `BEBERI` | Data origin for plant section field | CHAR | 1 | 0 | — | INH_BEBERI |
|  | `CR_OBJTY` | Object types of the CIM resource | CHAR | 2 | 0 | — | CR_OBJTY |
|  | `PPSID` | Object ID of PP work center | NUMC | 8 | 0 | CRID | PPSID |
|  | `PPSIDI` | Data origin for PP work center field | CHAR | 1 | 0 | — | INH_PPSIDI |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `GSBERI` | Data origin for business area field | CHAR | 1 | 0 | — | INH_GSBERI |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `KOKRSI` | Data origin for controlling area field | CHAR | 1 | 0 | — | INH_KOKRSI |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
|  | `KOSTLI` | Data origin for cost center field | CHAR | 1 | 0 | — | INH_KOSTLI |
|  | `PROID` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | PRPS | PS_PSP_PNR |
|  | `PROIDI` | Data origin for WBS element field | CHAR | 1 | 0 | — | INH_PROIDI |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `BUKRSI` | Data origin for company code field | CHAR | 1 | 0 | — | INH_BUKRSI |
|  | `ANLNR` | Main Asset Number | CHAR | 12 | 0 | ANLH | ANLN1 |
|  | `ANLNRI` | Data origin for asset main no./sub-no. fields | CHAR | 1 | 0 | — | INH_ANLNRI |
|  | `ANLUN` | Asset Subnumber | CHAR | 4 | 0 | ANLA | ANLN2 |
|  | `ANLUNI` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `DAUFN` | Standing order number | CHAR | 12 | 0 | AUFK | DAUFN |
|  | `DAUFNI` | Data origin of standing order number field | CHAR | 1 | 0 | — | INH_DAUFNI |
|  | `AUFNR` | Settlement order | CHAR | 12 | 0 | AUFK | ILOM_ORDST |
|  | `AUFNRI` | Data origin for settlement order field | CHAR | 1 | 0 | — | INH_AUFNRI |
|  | `TPLNRI` | Data origin for functional location field | CHAR | 1 | 0 | — | INH_TPLNRI |
|  | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
|  | `VKORGI` | Data origin for sales organization field | CHAR | 1 | 0 | — | INH_VKORGI |
|  | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVKOV | VTWEG |
|  | `VTWEGI` | Data origin of distribution channel field | CHAR | 1 | 0 | — | INH_VTWEGI |
|  | `SPART` | Division | CHAR | 2 | 0 | TVTA | SPART |
|  | `SPARTI` | Data origin for division field | CHAR | 1 | 0 | — | INH_SPARTI |
|  | `ADRNR` | Address Number | CHAR | 10 | 0 | ADRC | AD_ADDRNUM |
|  | `ADRNRI` | Data origin for address field | CHAR | 1 | 0 | — | INH_ADRNRI |
|  | `OWNER` | Object reference indicator | CHAR | 1 | 0 | — | ILOM_OWNER |
|  | `VKBUR` | Sales office | CHAR | 4 | 0 | TVKBZ | VKBUR |
|  | `VKGRP` | Sales group | CHAR | 3 | 0 | TVBVK | VKGRP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `DAUFN`, `AUFNR` |
| `ADRC` | `ADRNR` |
| `ANLA` | `ANLUN` |
| `ANLH` | `ANLNR` |
| `CRID` | `PPSID` |
| `CSKS` | `KOSTL` |
| `IFLOT` | `TPLNR` |
| `PRPS` | `PROID` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `SWERK` |
| `T357` | `BEBER` |
| `T370C` | `ABCKZ` |
| `T499S` | `STORT` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TVBVK` | `VKGRP` |
| `TVKBZ` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
| `TVTA` | `SPART` |
