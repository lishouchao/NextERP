# QMEL — SAP ECC 表结构

- **字段总数**: 131
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `QMNUM` | Notification No | QMNUM | — | CHAR | 12 | 0 |
| `QMART` | Notification Type | QMART | TQ80 | CHAR | 2 | 0 |
| `QMTXT` | Short Text | QMTXT | — | CHAR | 40 | 0 |
| `ARTPR` | Priority Type | ARTPR | T356A | CHAR | 2 | 0 |
| `PRIOK` | Priority | PRIOK | T356 | CHAR | 1 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `MZEIT` | Time of Notification | MZEIT | — | TIMS | 6 | 0 |
| `QMDAT` | Date of Notification | QMDAT | — | DATS | 8 | 0 |
| `QMNAM` | Name of Person Reporting Notification | QMNAM | — | CHAR | 12 | 0 |
| `STRMN` | Required start date | STRMN | — | DATS | 8 | 0 |
| `STRUR` | Required Start Time | STRUR | — | TIMS | 6 | 0 |
| `LTRMN` | Required End Date | LTRMN | — | DATS | 8 | 0 |
| `LTRUR` | Requested End Time | LTRUR | — | TIMS | 6 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `VERID` | Production Version | VERID | MKAL | CHAR | 4 | 0 |
| `RM_MATNR` | Material number of the production version | RM_MATNR | MKAL | CHAR | 18 | 0 |
| `RM_WERKS` | Plant of production version | RM_WERKS | MKAL | CHAR | 4 | 0 |
| `SA_AUFNR` | Run schedule header number | SA_AUFNR | SAFK | CHAR | 12 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `REVLV` | Revision Level | REVLV | — | CHAR | 2 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `PRDHA` | Product hierarchy | PRODH_D | T179 | CHAR | 18 | 0 |
| `KZKRI` | Indicator: Critical part | KZKRI | — | CHAR | 1 | 0 |
| `KZDKZ` | Documentation required indicator | KZDKZ | — | CHAR | 1 | 0 |
| `KUNUM` | Account Number of Customer | QKUNUM | KNA1 | CHAR | 10 | 0 |
| `FEKNZ` | Error Records Exist | FEKNZ | — | CHAR | 1 | 0 |
| `MAKNZ` | Task Records Exist | MAKNZ | — | CHAR | 1 | 0 |
| `OBJNR` | Object Number for Status Management | QMOBJNR | ONR00 | CHAR | 22 | 0 |
| `QMDAB` | Date for Notification Completion | QMDAB | — | DATS | 8 | 0 |
| `QMZAB` | Completion Time of Notification | QMZAB | — | TIMS | 6 | 0 |
| `RBNR` | Catalog Profile | RBNR | T352B | CHAR | 9 | 0 |
| `RBNRI` | Origin of Notifications Catalog Profile | RBNRI | — | CHAR | 1 | 0 |
| `INDTX` | Object Long Text Available | INDLTX | — | CHAR | 1 | 0 |
| `KZMLA` | Primary language indicator for text segment | KZMLA | — | CHAR | 1 | 0 |
| `HERKZ` | Origin of Notification | HERKZ | — | CHAR | 2 | 0 |
| `BEZDT` | Notification Reference Date | BEZDT | — | DATS | 8 | 0 |
| `BEZUR` | Notification Reference Time | BEZUR_D | — | TIMS | 6 | 0 |
| `LIFNUM` | Vendor Account Number | LIFNUM | LFA1 | CHAR | 10 | 0 |
| `BUNAME` | Author of a Q/PM Notification | BUNAME | — | CHAR | 12 | 0 |
| `VBELN` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `BSTNK` | Customer purchase order number | BSTKD | — | CHAR | 35 | 0 |
| `BSTDK` | Customer purchase order date | BSTDK | — | DATS | 8 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `ADRNR` | Addresses: Address Number | CADNR | — | CHAR | 10 | 0 |
| `AEZEIT` | Time of Change | AEZEIT | — | TIMS | 6 | 0 |
| `ERZEIT` | Time, at Which Record Was Added | ERZEIT | — | TIMS | 6 | 0 |
| `MAWERK` | Plant for Material | QMAWERKS | T001W | CHAR | 4 | 0 |
| `QMKAT` | Catalog Type - Coding | QMKAT | TQ15 | CHAR | 1 | 0 |
| `QMGRP` | Code Group - Coding | QMGRP | QPGR | CHAR | 8 | 0 |
| `QMCOD` | Coding | QMCOD | — | CHAR | 4 | 0 |
| `AUSWIRK` | Key for a Scenario | QSCENARIO | TQ81 | CHAR | 4 | 0 |
| `TEILEV` | Usage of Parts | QTEILEV | TQ81V | CHAR | 4 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCH1 | CHAR | 10 | 0 |
| `LGORTCHARG` | Storage Location of Batch | QLGORTCHAR | T001L | CHAR | 4 | 0 |
| `LICHN` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `HERSTELLER` | Number of Manufacturer | QLIFNR | LFA1 | CHAR | 10 | 0 |
| `EMATNR` | Material Number Corresponding to Manufacturer Part Number | EMATN | MARA | CHAR | 18 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `BKGRP` | Purchasing Group | BKGRP | T024 | CHAR | 3 | 0 |
| `LGORTVORG` | Storage Location for Inspection Lot Stock | QLGORTVORG | T001L | CHAR | 4 | 0 |
| `FERTAUFNR` | Order Number (Production Order) | FERTAUFNR | AUFK | CHAR | 12 | 0 |
| `FERTAUFPL` | Plan Number for Operations in Order (Production Order) | FERTAUFPL | — | NUMC | 10 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | QEBELP | EKPO | NUMC | 5 | 0 |
| `MJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `MBLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `MBLPO` | Item in Material Document | QMBLPO | — | NUMC | 4 | 0 |
| `LS_KDAUF` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `LS_KDPOS` | Item number of the SD document | POSNR | VBUP | NUMC | 6 | 0 |
| `LS_VBELN` | Delivery | VBELN_VL | VBUK | CHAR | 10 | 0 |
| `LS_POSNR` | Delivery Item | QPOSNR_VL | VBUP | NUMC | 6 | 0 |
| `CROBJTY` | Object types of the CIM resource | CR_OBJTY | — | CHAR | 2 | 0 |
| `ARBPL` | Object ID of the Work Center | LGWID | CRID | NUMC | 8 | 0 |
| `ARBPLWERK` | Plant for Work Center | QARBPWERKS | T001W | CHAR | 4 | 0 |
| `FEART` | Report Type for Defects Recording | QFEART | TQ86 | CHAR | 8 | 0 |
| `PNLKN` | Current Node Number from Order Counter APLZL | QLFNKN | — | NUMC | 8 | 0 |
| `MGEIG` | Defective Quantity (Internal) | MGEIG | — | QUAN | 13 | 3 |
| `MGFRD` | Defective Quantity (External) | MGFRD | — | QUAN | 13 | 3 |
| `MGEIN` | Unit of Measure | MGEIN | T006 | UNIT | 3 | 0 |
| `BZMNG` | General Reference Quantity | QBZMNG | — | QUAN | 13 | 3 |
| `RKMNG` | Complaint Quantity | RKMNG | — | QUAN | 13 | 3 |
| `RGMNG` | Return Delivery Quantity | RGMNG | — | QUAN | 13 | 3 |
| `RKDAT` | Date of Return Delivery | RKDAT | — | DATS | 8 | 0 |
| `COAUFNR` | Order Number (QM Order) | COAUFNR | AUFK | CHAR | 12 | 0 |
| `QWRNUM` | Reference Notification Number | QWRNUM | QMEL | CHAR | 12 | 0 |
| `REFNUM` | External Reference Number | QMEXTNR | — | CHAR | 20 | 0 |
| `KDMAT` | Material Number Used by Customer | MATNR_KU | — | CHAR | 35 | 0 |
| `IDNLF` | Material Number Used by Vendor | IDNLF | — | CHAR | 35 | 0 |
| `SERIALNR` | Serial Number | GERNR | — | CHAR | 18 | 0 |
| `KZLOESCH` | Delete Data Record | KZLOESCH | — | CHAR | 1 | 0 |
| `PRODDAT` | Production Date | QPRODDAT | — | DATS | 8 | 0 |
| `DEVICEID` | Additional Device Data | DEVICEID | — | CHAR | 40 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVKBZ | CHAR | 4 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVBVK | CHAR | 3 | 0 |
| `AUTKZ` | Data Record Created with Function 'Create with Copy Model' | QAUTKZ | — | CHAR | 1 | 0 |
| `BEDID` | ID of the capacity requirements record | BEDID | — | NUMC | 12 | 0 |
| `BEDZL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `PROFIL_TYP` | Object Type | OTYPE | — | CHAR | 2 | 0 |
| `PROFIL_ID` | Object ID | OBJEKTID | — | NUMC | 8 | 0 |
| `HANDLE` | Globally unique identifier (linked to time segment, etc) | TSEGGUID | — | CHAR | 22 | 0 |
| `TSEGFL` | Time segment exists | TSEGEXISTS | — | CHAR | 1 | 0 |
| `TSEGTP` | Template | TSEGTEMPLA | TTSEGTPLH | CHAR | 10 | 0 |
| `TZONSO` | Time Zone for Notification | TZONSO | TTZZ | CHAR | 6 | 0 |
| `TZONID` | Origin of Time Zone in Notification | TZONSMID | — | CHAR | 1 | 0 |
| `FUNKTION` | Keys for Function in Action Box | QNFUNKTION | — | CHAR | 4 | 0 |
| `PSP_NR` | WBS Element | PS_POSNR | — | NUMC | 8 | 0 |
| `ESTIMATED_COSTS` | Estimated Costs for a Claim | PS_COSTS | — | CURR | 13 | 2 |
| `CLAIMED_COSTS` | Costs Claimed | COSTS_CLAIM | — | CURR | 13 | 2 |
| `RESULT_COSTS` | Costs Accepted | COSTS_RESULT | — | CURR | 13 | 2 |
| `CHANCE` | Chance of Completing a Claim | PS_CHANCE | — | NUMC | 2 | 0 |
| `OPPONENT` | Partner Type | PS_OPPONENT | — | CHAR | 2 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `KALVAR` | Costing Variant for Postprocessing with Unit Costing | CK_KALVAR | — | CHAR | 4 | 0 |
| `OBJNR_REAL` | Object number of real CO account assignment | J_OBJNR_REAL | ONR00 | CHAR | 22 | 0 |
| `OBJNR_STAT` | Auxiliary account assignment 1 | OBJNR_N1 | ONR00 | CHAR | 22 | 0 |
| `PHASE` | Notification Processing Phase | QM_PHASE | — | CHAR | 1 | 0 |
| `LOGSYSTEM` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `SHN_OBJTY` | Object types of the CIM resource | CR_OBJTY | — | CHAR | 2 | 0 |
| `SHN_OBJID` | Object ID of the resource | CR_OBJID | — | NUMC | 8 | 0 |
| `SHN_FUNCT_LOC` | Functional Location | TPLNR | — | CHAR | 30 | 0 |
| `SHN_EQUIPMENT` | Equipment Number | EQUNR | — | CHAR | 18 | 0 |
| `SHN_ORIGIN` | Origin or Use of Shift Note or Report | COCF_SRN_ORIGIN | — | NUMC | 2 | 0 |
| `UII` | Unique Item Identifier | UII_CHAR72 | — | CHAR | 72 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `AUFNR`, `FERTAUFNR`, `COAUFNR` |
| `MKAL` | `VERID`, `RM_MATNR`, `RM_WERKS` |
| `ONR00` | `OBJNR`, `OBJNR_REAL`, `OBJNR_STAT` |
| `VBUK` | `VBELN`, `LS_KDAUF`, `LS_VBELN` |
| `LFA1` | `LIFNUM`, `HERSTELLER` |
| `MARA` | `MATNR`, `EMATNR` |
| `T001L` | `LGORTCHARG`, `LGORTVORG` |
| `T001W` | `MAWERK`, `ARBPLWERK` |
| `VBUP` | `LS_KDPOS`, `LS_POSNR` |
| `CRID` | `ARBPL` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `KNA1` | `KUNUM` |
| `MCH1` | `CHARG` |
| `QALS` | `PRUEFLOS` |
| `QMEL` | `QWRNUM` |
| `QPGR` | `QMGRP` |
| `SAFK` | `SA_AUFNR` |
| `T000` | `MANDT` |
| `T006` | `MGEIN` |
| `T023` | `MATKL` |
| `T024` | `BKGRP` |
| `T024E` | `EKORG` |
| `T179` | `PRDHA` |
| `T352B` | `RBNR` |
| `T356` | `PRIOK` |
| `T356A` | `ARTPR` |
| `TCURC` | `WAERS` |
| `TQ15` | `QMKAT` |
| `TQ80` | `QMART` |
| `TQ81` | `AUSWIRK` |
| `TQ81V` | `TEILEV` |
| `TQ86` | `FEART` |
| `TSPA` | `SPART` |
| `TTSEGTPLH` | `TSEGTP` |
| `TTZZ` | `TZONSO` |
| `TVBVK` | `VKGRP` |
| `TVKBZ` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVTW` | `VTWEG` |
