# EQUZ — SAP ECC 表结构

- **字段总数**: 46
- **所属模块**: ECC pm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EQUNR` | Equipment Number | EQUNR | EQUI | CHAR | 18 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `EQLFN` | Consecutive numbering of EquipUsagePeriods on same day | EQLFN | — | NUMC | 3 | 0 |
| `EQUZN` | Number of next EquipUsagePeriod on same day | EQNNR | — | NUMC | 3 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `TIMBI` | Equipment usage period time stamp | TIMBI | — | TIMS | 6 | 0 |
| `ESTAI` | SAP Development Reserve: Format CHAR, Length 1 | RESERVE_CHAR_001 | — | CHAR | 1 | 0 |
| `ESTAE` | SAP Development reserve: Format CHAR, length 4 | RESERVE_CHAR_004 | — | CHAR | 4 | 0 |
| `STNAM` | SAP Development Reserve: Format CHAR, Length 12 | RESERVE_CHAR_012 | — | CHAR | 12 | 0 |
| `LVORM` | SAP Development Reserve: Format CHAR, Length 1 | RESERVE_CHAR_001 | — | CHAR | 1 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `IWERK` | Maintenance Planning Plant | IWERK | T399I | CHAR | 4 | 0 |
| `IWERKI` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `SUBMT` | Construction type material of the object | SUBMT | MARA | CHAR | 18 | 0 |
| `MAPAR` | Manufacturer part number | MAPAR | — | CHAR | 30 | 0 |
| `HEQUI` | Superordinate Equipment | HEQUI | EQUI | CHAR | 18 | 0 |
| `HEQNR` | Equipment position at InstallLoc (Superior Equip./FunctLoc) | HEQNR | — | CHAR | 4 | 0 |
| `INGRP` | Planner Group for Customer Service and Plant Maintenance | INGRP | T024I | CHAR | 3 | 0 |
| `INGRPI` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `PM_OBJTY` | Object Type of CIM Resources for Work Center | PM_OBJTY | — | CHAR | 2 | 0 |
| `GEWRK` | Object ID of the Work Center | LGWID | CRID | NUMC | 8 | 0 |
| `GEWRKI` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `TIDNR` | Technical identification number | TIDNR | — | CHAR | 25 | 0 |
| `TIDNRI` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `ILOAN` | Location and account assignment for technical object | ILOAN | ILOA | CHAR | 12 | 0 |
| `KUND1` | Customer number | KUND1 | KNA1 | CHAR | 10 | 0 |
| `KUND2` | End customer number | KUND2 | KNA1 | CHAR | 10 | 0 |
| `KUND3` | Operator | KUND3 | KNA1 | CHAR | 10 | 0 |
| `LIZNR` | Equipment license number | LIZNR | — | CHAR | 20 | 0 |
| `RBNR` | Catalog Profile | RBNR | T352B | CHAR | 9 | 0 |
| `EZDAT` | Date, intended for SAP internal use | EQDAT | — | DATS | 8 | 0 |
| `EZBER` | Technical information, intended for SAP internal use | EQBER | — | CHAR | 30 | 0 |
| `EZNUM` | Numerical field, intended for SAP internal use | EQNUM | — | NUMC | 9 | 0 |
| `RBNR_I` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `IBLNR` | Physical Inventory Document | IBLNR | — | CHAR | 10 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `PVS_FOCUS` | Internal Identification for PVS Objects | PVS_GUID_CCC | — | RAW | 16 | 0 |
| `PPEGUID` | Internal Identification for PVS Objects | PVS_GUID_CCC | — | RAW | 16 | 0 |
| `TECHS` | Parameter Variant/Standard Variant | TECHS | — | CHAR | 12 | 0 |
| `FUNCID` | Function Identifier | CCC_FUNCID | — | CHAR | 40 | 0 |
| `FRCFIT` | Indicator: Forced Installation/Dismantling | CCC_FRCFIT | — | CHAR | 1 | 0 |
| `FRCRMV` | Force Dismantling Flag | CCC_FRCRMV | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUND1`, `KUND2`, `KUND3` |
| `EQUI` | `EQUNR`, `HEQUI` |
| `CRID` | `GEWRK` |
| `ILOA` | `ILOAN` |
| `MARA` | `SUBMT` |
| `T000` | `MANDT` |
| `T024I` | `INGRP` |
| `T352B` | `RBNR` |
| `T399I` | `IWERK` |
