# IFLOT — SAP S/4HANA 表结构

> SAP table IFLOT has 2 primary key fields: MANDT,TPLNR.

- **字段总数**: 62
- **主键字段**: 2
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `TPLNR` | Functional Location | CHAR | 30 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `TPLNR` | Functional Location | CHAR | 30 | 0 | — | TPLNR |
|  | `MLANG` | Primary language for object texts | LANG | 1 | 0 | T002 | MLANG |
|  | `TPLKZ` | Functional Location Structure Indicator | CHAR | 5 | 0 | T370S | TPLKZ |
|  | `FLTYP` | Functional location category | CHAR | 1 | 0 | T370F | FLTYP |
|  | `TPLMA` | Superior functional location | CHAR | 30 | 0 | IFLOT | TPLMA |
|  | `ERDAT` | Date on which the object was created | DATS | 8 | 0 | — | ICRDT |
|  | `ERNAM` | Name of User Who Created the Object | CHAR | 12 | 0 | — | ICRNA |
|  | `AEDAT` | Date on which the object was last changed | DATS | 8 | 0 | — | IUPDT |
|  | `AENAM` | Name of the user who last changed the object | CHAR | 12 | 0 | — | IUPNA |
|  | `DATAB` | Start-up Date of the Technical Object | DATS | 8 | 0 | — | ILOM_DATAB |
|  | `BEGRU` | Technical Object Authorization Group | CHAR | 4 | 0 | T370B | IAUTG |
|  | `TRPNR` | Reference functional location | CHAR | 30 | 0 | IRLOT | TRPNR |
|  | `PSTAE` | SAP Development reserve: Format CHAR, length 4 | CHAR | 4 | 0 | — | RESERVE_CHAR_004 |
|  | `STNAM` | SAP Development Reserve: Format CHAR, Length 12 | CHAR | 12 | 0 | — | RESERVE_CHAR_012 |
|  | `LVORM` | SAP Development Reserve: Format CHAR, Length 1 | CHAR | 1 | 0 | — | RESERVE_CHAR_001 |
|  | `SUBMT` | Construction type material of the object | CHAR | 40 | 0 | MARA | SUBMT |
|  | `SUBMTI` | Data origin for construction type field | CHAR | 1 | 0 | — | INH_SUBMTI |
|  | `MAPAR` | Manufacturer part number | CHAR | 30 | 0 | — | MAPAR |
|  | `MAPARI` | SAP Development Reserve: Format CHAR, Length 1 | CHAR | 1 | 0 | — | RESERVE_CHAR_001 |
|  | `IEQUI` | Installation of equipment allowed at the functional location | CHAR | 1 | 0 | — | IEQUI |
|  | `IEQUII` | Data origin for equip. inst. allowed field | CHAR | 1 | 0 | — | INH_IEQUII |
|  | `EINZL` | Single equipment installation at functional location | CHAR | 1 | 0 | — | EINZL |
|  | `EINZLI` | Data origin for authorization group field | CHAR | 1 | 0 | — | INH_BEGRUI |
|  | `IWERK` | Maintenance Planning Plant | CHAR | 4 | 0 | T399I | IWERK |
|  | `IWERKI` | Data origin for planning plant field | CHAR | 1 | 0 | — | INH_IWERKI |
|  | `INGRP` | Planner Group for Customer Service and Plant Maintenance | CHAR | 3 | 0 | T024I | INGRP |
|  | `INGRPI` | Data origin for maintenance planner group field | CHAR | 1 | 0 | — | INH_INGRPI |
|  | `PM_OBJTY` | Object Type of CIM Resources for Work Center | CHAR | 2 | 0 | — | PM_OBJTY |
|  | `LGWID` | Object ID of the Work Center | NUMC | 8 | 0 | CRID | LGWID |
|  | `LGWIDI` | Data Origin for the Field 'Work Center' | CHAR | 1 | 0 | — | INH_LGWIDI |
|  | `RBNR` | Catalog Profile | CHAR | 9 | 0 | T352B | RBNR |
|  | `RBNR_I` | Data origin for maintenance catalog field | CHAR | 1 | 0 | — | INH_RBNR_I |
|  | `ILOAN` | Location and account assignment for technical object | CHAR | 12 | 0 | ILOA | ILOAN |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `POSNR` | Position in superior technical object | CHAR | 4 | 0 | — | ILOM_POSNR |
|  | `ISTYP` | Object category for Industry Solutions (IS) | CHAR | 1 | 0 | — | ILOM_ISTYP |
|  | `PREMS` | Premise | CHAR | 10 | 0 | — | ILOM_PREMS |
|  | `EQART` | Type of Technical Object | CHAR | 10 | 0 | T370K | EQART |
|  | `INVNR` | Inventory number | CHAR | 25 | 0 | — | INVNR |
|  | `GROES` | Size/dimension | CHAR | 18 | 0 | — | GROSS |
|  | `BRGEW` | Gross weight | QUAN | 13 | 3 | — | BRGEW |
|  | `GEWEI` | Weight Unit | UNIT | 3 | 0 | T006 | GEWEI |
|  | `ANSWT` | Acquisition Value | CURR | 13 | 2 | — | ANSWT |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `ANSDT` | Acquisition date | DATS | 8 | 0 | — | ANDTI |
|  | `HERST` | Manufacturer of Asset | CHAR | 30 | 0 | — | HERST |
|  | `HERLD` | Country/Region of Manufacture | CHAR | 3 | 0 | T005 | HERLD |
|  | `BAUJJ` | Year of construction | CHAR | 4 | 0 | — | BAUJJ |
|  | `BAUMM` | Month of construction | CHAR | 2 | 0 | — | BAUMM |
|  | `TYPBZ` | Manufacturer model number | CHAR | 20 | 0 | — | TYPBZ |
|  | `EMATN` | Material number corresponding to manufacturer part number | CHAR | 40 | 0 | * | EMATN |
|  | `SERGE` | Manufacturer's Serial Number | CHAR | 30 | 0 | — | SERGE |
|  | `HANDLE` | SAP Development Reserve: Integration of Date Segment (Key) | CHAR | 22 | 0 | — | ITOBTMP_TSEGGUID |
|  | `TSEGTP` | SAP Development Reserve: Integration Date Segment (Tempate) | CHAR | 10 | 0 | * | ITOBTMP_TSEGTEMPLA |
|  | `CHANGEDDATETIME` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TZNTSTMPS |
|  | `ENDOFUSE` | End-of-Use Date of the Technical Object | DATS | 8 | 0 | — | ENDOFUSE_DATE |
|  | `DUMMY_IFLOT_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `FLLB_DUTY` | Logbook Duty | CHAR | 1 | 0 | — | DIACL_DUTY |
|  | `FLLB_HIDE` | Hide Logbook Display | CHAR | 1 | 0 | — | DIACL_HIDE |
|  | `IFLOT_SRTYPE` | Shift Report Type for Object | CHAR | 10 | 0 | * | ILOM_SR_SRTYPE |
|  | `IFLOT_SNTYPE` | Notification Type for Shift Note for Object | CHAR | 2 | 0 | TQ80 | ILOM_SN_SNTYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CRID` | `LGWID` |
| `IFLOT` | `TPLMA` |
| `ILOA` | `ILOAN` |
| `IRLOT` | `TRPNR` |
| `MARA` | `SUBMT` |
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
| `T002` | `MLANG` |
| `T005` | `HERLD` |
| `T006` | `GEWEI` |
| `T024I` | `INGRP` |
| `T352B` | `RBNR` |
| `T370B` | `BEGRU` |
| `T370F` | `FLTYP` |
| `T370K` | `EQART` |
| `T370S` | `TPLKZ` |
| `T399I` | `IWERK` |
| `TCURC` | `WAERS` |
| `TQ80` | `IFLOT_SNTYPE` |
