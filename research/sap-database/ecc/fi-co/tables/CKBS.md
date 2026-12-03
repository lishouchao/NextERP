# CKBS — SAP ECC 表结构

- **字段总数**: 55
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `EXTNR` | Base Planning Object (External Number) | EXTNR | — | CHAR | 18 | 0 |
| `OBJID` | Cost Estimate Number | OBJID | — | CHAR | 10 | 0 |
| `KSTAR` | Cost Element | KSTAR | — | CHAR | 10 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `ESORT` | External Sort Field | ESORT | — | CHAR | 4 | 0 |
| `BTGRP` | Base Planning Object Group | BTGRP | TCK40 | CHAR | 4 | 0 |
| `ERFNM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `ERFDT` | Created on | ERFDT | — | DATS | 8 | 0 |
| `AENDT` | Date of last change | AENDT | — | DATS | 8 | 0 |
| `AENNM` | Last changed by | AENNM | — | CHAR | 12 | 0 |
| `DLFLG` | Deletion Flag for Unit Costing | DLFLG | — | CHAR | 1 | 0 |
| `FRFLG` | Release Flag | FRFLG | — | CHAR | 1 | 0 |
| `VERSA` | Current Costing Version Transferred | VERS_AKT | — | NUMC | 2 | 0 |
| `VERSM` | Highest Costing Version Transferred | VERS_MAX | — | NUMC | 2 | 0 |
| `HWGES` | Total Value of Cost Estimate in Local Currency | HWGES | — | CURR | 15 | 2 |
| `HWAER` | Local Currency | HWAER | TCURC | CUKY | 5 | 0 |
| `LOSGR` | Lot Size | MENGE_KPF | — | QUAN | 15 | 3 |
| `MEEHT` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `PREIS` | Price per Unit of Measure Calculated in Cost Estimate | SPREIS | — | CURR | 15 | 2 |
| `ANRED` | Title | ANRED | — | CHAR | 15 | 0 |
| `NAME1` | Name 1 | NAME1_GP | — | CHAR | 35 | 0 |
| `NAME2` | Name 2 | NAME2_GP | — | CHAR | 35 | 0 |
| `NAME3` | Name 3 | NAME3_GP | — | CHAR | 35 | 0 |
| `NAME4` | Name 4 | NAME4_GP | — | CHAR | 35 | 0 |
| `STRAS` | House number and street | STRAS_GP | — | CHAR | 35 | 0 |
| `PFACH` | PO Box | PFACH | — | CHAR | 10 | 0 |
| `PSTL2` | P.O. Box Postal Code | PSTL2 | — | CHAR | 10 | 0 |
| `LAND1` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01_GP | — | CHAR | 35 | 0 |
| `ORT02` | City | ORT01_GP | — | CHAR | 35 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `INLND` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `ANZZL` | 3-figure data element | KKEK_DEC3 | — | DEC | 3 | 0 |
| `WAREN` | Delivery address ID | WAREN | — | CHAR | 1 | 0 |
| `LINE0` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE1` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE2` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE3` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE4` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE5` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE6` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE7` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE8` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINE9` | Address line | LINES | — | CHAR | 80 | 0 |
| `LINEK` | Address line | LINES | — | CHAR | 80 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `KLVAR` | Costing Variant | CK_KLVAR | TCK03 | CHAR | 4 | 0 |
| `KALSM` | Costing Sheet | AUFKALSM | — | CHAR | 6 | 0 |
| `ZSCHL` | Overhead key | AUFZSCHL | — | CHAR | 6 | 0 |
| `HWGFX` | Fixed Portion of Costing Value in Local Currency | HWFIX | — | CURR | 15 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T005` | `LAND1`, `INLND` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T005S` | `REGIO` |
| `T006` | `MEEHT` |
| `TCK03` | `KLVAR` |
| `TCK40` | `BTGRP` |
| `TCURC` | `HWAER` |
| `TKA01` | `KOKRS` |
