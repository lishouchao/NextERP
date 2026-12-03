# EQUZ — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table EQUZ.

- **字段总数**: 58
- **主键字段**: 4
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `EQUNR` | Equipment Number | CHAR | 18 |
| 3 | `DATBI` | Valid To Date | DATS | 8 |
| 4 | `EQLFN` | Consecutive numbering of EquipUsagePeriods on same day | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `EQUNR` | Equipment Number | CHAR | 18 | 0 | EQUI | EQUNR |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
| 🔑 | `EQLFN` | Consecutive numbering of EquipUsagePeriods on same day | NUMC | 3 | 0 | — | EQLFN |
|  | `EQUZN` | Number of next EquipUsagePeriod on same day | NUMC | 3 | 0 | — | EQNNR |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `TIMBI` | Equipment usage period time stamp | TIMS | 6 | 0 | — | TIMBI |
|  | `ESTAI` | SAP Development Reserve: Format CHAR, Length 1 | CHAR | 1 | 0 | — | RESERVE_CHAR_001 |
|  | `ESTAE` | SAP Development reserve: Format CHAR, length 4 | CHAR | 4 | 0 | — | RESERVE_CHAR_004 |
|  | `STNAM` | SAP Development Reserve: Format CHAR, Length 12 | CHAR | 12 | 0 | — | RESERVE_CHAR_012 |
|  | `LVORM` | SAP Development Reserve: Format CHAR, Length 1 | CHAR | 1 | 0 | — | RESERVE_CHAR_001 |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `IWERK` | Maintenance Planning Plant | CHAR | 4 | 0 | T399I | IWERK |
|  | `IWERKI` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `SUBMT` | Construction type material of the object | CHAR | 40 | 0 | MARA | SUBMT |
|  | `MAPAR` | Manufacturer part number | CHAR | 30 | 0 | — | MAPAR |
|  | `HEQUI` | Superordinate Equipment | CHAR | 18 | 0 | EQUI | HEQUI |
|  | `HEQNR` | Equipment position at InstallLoc (Superior Equip./FunctLoc) | CHAR | 4 | 0 | — | HEQNR |
|  | `INGRP` | Planner Group for Customer Service and Plant Maintenance | CHAR | 3 | 0 | T024I | INGRP |
|  | `INGRPI` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `PM_OBJTY` | Object Type of CIM Resources for Work Center | CHAR | 2 | 0 | — | PM_OBJTY |
|  | `GEWRK` | Object ID of the Work Center | NUMC | 8 | 0 | CRID | LGWID |
|  | `GEWRKI` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `TIDNR` | Technical identification number | CHAR | 25 | 0 | — | TIDNR |
|  | `TIDNRI` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `ILOAN` | Location and account assignment for technical object | CHAR | 12 | 0 | ILOA | ILOAN |
|  | `KUND1` | Customer number | CHAR | 10 | 0 | KNA1 | KUND1 |
|  | `KUND2` | End customer number | CHAR | 10 | 0 | KNA1 | KUND2 |
|  | `KUND3` | Operator | CHAR | 10 | 0 | KNA1 | KUND3 |
|  | `LIZNR` | Equipment license number | CHAR | 20 | 0 | — | LIZNR |
|  | `RBNR` | Catalog Profile | CHAR | 9 | 0 | T352B | RBNR |
|  | `EZDAT` | Date, intended for SAP internal use | DATS | 8 | 0 | — | EQDAT |
|  | `EZBER` | Technical information, intended for SAP internal use | CHAR | 30 | 0 | — | EQBER |
|  | `EZNUM` | Numerical field, intended for SAP internal use | NUMC | 9 | 0 | — | EQNUM |
|  | `RBNR_I` | Data origin indicator | CHAR | 1 | 0 | — | INHER |
|  | `IBLNR` | Physical Inventory Document | CHAR | 10 | 0 | — | IBLNR |
|  | `BLDAT` | Document Date in Document | DATS | 8 | 0 | — | BLDAT |
|  | `PVS_FOCUS` | Internal Identification for PVS Objects | RAW | 16 | 0 | — | PVS_GUID_CCC |
|  | `PPEGUID` | Internal Identification for PVS Objects | RAW | 16 | 0 | — | PVS_GUID_CCC |
|  | `TECHS` | Parameter Variant/Standard Variant | CHAR | 12 | 0 | — | TECHS |
|  | `FUNCID` | Function Identifier | CHAR | 40 | 0 | — | CCC_FUNCID |
|  | `FRCFIT` | Indicator: Forced Installation/Dismantling | CHAR | 1 | 0 | — | CCC_FRCFIT |
|  | `FRCRMV` | Force Dismantling Flag | CHAR | 1 | 0 | — | CCC_FRCRMV |
|  | `SEGCHANGEDDATETIME` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TZNTSTMPS |
|  | `REF_DESIGNATOR` | Reference Designator | CHAR | 128 | 0 | — | MPE_RTGV_BOM_REF_DESIGNATOR |
|  | `PVS_NODE` | Internal Number of iPPE Node | RAW | 16 | 0 | — | PVS_PNGUID |
|  | `PVS_OTYPE` | iPPE Object Type | CHAR | 1 | 0 | — | PVS_OTYPE |
|  | `PVS_APPLOBJ_TYPE` | Application Object Type for iPPE | CHAR | 4 | 0 | — | PVS_APPLOBJ_TYPE |
|  | `TOP_EQUI` | Equipment Number | CHAR | 18 | 0 | — | EQUNR |
|  | `TOP_EQUI_FLAG` | Checkbox | CHAR | 1 | 0 | — | XFELD |
|  | `J_3GEIGNER` | Owner | CHAR | 12 | 0 | J_3GEIVERS | J_3GEIGNER |
|  | `J_3GVERWAL` | Administrator | CHAR | 12 | 0 | J_3GEIVERS | J_3GVERWAL |
|  | `J_3GPMAUFE` | PM Order Number (Owner) | CHAR | 12 | 0 | AUFK | J_3GPMAUFE |
|  | `J_3GPMAUFV` | PM Order Number (Administrator) | CHAR | 12 | 0 | AUFK | J_3GPMAUFV |
|  | `J_3GPACHT` | Leasing Type | CHAR | 1 | 0 | — | J_3GPACHT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUND1`, `KUND2`, `KUND3` |
| `AUFK` | `J_3GPMAUFE`, `J_3GPMAUFV` |
| `EQUI` | `EQUNR`, `HEQUI` |
| `J_3GEIVERS` | `J_3GEIGNER`, `J_3GVERWAL` |
| `CRID` | `GEWRK` |
| `ILOA` | `ILOAN` |
| `MARA` | `SUBMT` |
| `T000` | `MANDT` |
| `T024I` | `INGRP` |
| `T352B` | `RBNR` |
| `T399I` | `IWERK` |
