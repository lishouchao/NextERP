# STPO — SAP S/4HANA 表结构

> SAP table STPO has 5 primary key fields: MANDT,STLTY,STLNR,STLKN,STPOZ.

- **字段总数**: 146
- **主键字段**: 5
- **所属模块**: ECC pp
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STLTY` | BOM category | CHAR | 1 |
| 3 | `STLNR` | Bill of Material | CHAR | 8 |
| 4 | `STLKN` | BOM item node number | NUMC | 8 |
| 5 | `STPOZ` | Internal counter | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `STLTY` | BOM category | CHAR | 1 | 0 | — | STLTY |
| 🔑 | `STLNR` | Bill of Material | CHAR | 8 | 0 | — | STNUM |
| 🔑 | `STLKN` | BOM item node number | NUMC | 8 | 0 | — | STLKN |
| 🔑 | `STPOZ` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `DATUV` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `TECHV` | Technical status from | CHAR | 12 | 0 | — | TECHV |
|  | `AENNR` | Change Number | CHAR | 12 | 0 | AENR | AENNR |
|  | `LKENZ` | Deletion Indicator | CHAR | 1 | 0 | — | LKENZ |
|  | `VGKNT` | Predecessor Node | NUMC | 8 | 0 | — | VGKNT |
|  | `VGPZL` | Previous item counter | NUMC | 8 | 0 | — | VGPZL |
|  | `ANDAT` | Date Record Created On | DATS | 8 | 0 | — | ANDAT |
|  | `ANNAM` | User who created record | CHAR | 12 | 0 | — | ANNAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `IDNRK` | BOM component | CHAR | 40 | 0 | — | IDNRK |
|  | `PSWRK` | Issuing Plant | CHAR | 4 | 0 | T001W | PSWRK |
|  | `POSTP` | Item category (bill of material) | CHAR | 1 | 0 | T418 | POSTP |
|  | `POSNR` | BOM Item Number | CHAR | 4 | 0 | — | SPOSN |
|  | `SORTF` | Sort String | CHAR | 10 | 0 | — | SORTP |
|  | `MEINS` | Component Unit of Measure | UNIT | 3 | 0 | T006 | KMPME |
|  | `MENGE` | Component Quantity | QUAN | 13 | 3 | — | KMPMG |
|  | `FMENG` | Fixed Quantity | CHAR | 1 | 0 | — | FMNGE |
|  | `AUSCH` | Component Scrap in Percent | DEC | 5 | 2 | — | KAUSF |
|  | `AVOAU` | Operation Scrap | DEC | 5 | 2 | — | AVOAU |
|  | `NETAU` | Net Scrap Indicator | CHAR | 1 | 0 | — | NETAU |
|  | `SCHGT` | Indicator: bulk material | CHAR | 1 | 0 | — | SCHGT |
|  | `BEIKZ` | Material Provision Indicator | CHAR | 1 | 0 | T417 | BEIKZ |
|  | `ERSKZ` | Indicator: Spare Part | CHAR | 1 | 0 | T413 | ERSKZ |
|  | `RVREL` | Indicator: item relevant to sales | CHAR | 1 | 0 | TVRL | RVREL |
|  | `SANFE` | Indicator: item relevant to production | CHAR | 1 | 0 | — | SANFE |
|  | `SANIN` | Indicator: item relevant to plant maintenance | CHAR | 1 | 0 | — | SANIN |
|  | `SANKA` | Indicator for relevancy to costing | CHAR | 1 | 0 | TCK08 | CS_SANKA |
|  | `SANKO` | Indicator: item relevant to engineering | CHAR | 1 | 0 | — | SANKO |
|  | `SANVS` | Indicator: high-level configuration | CHAR | 1 | 0 | — | SANVS |
|  | `STKKZ` | PM assembly indicator | CHAR | 1 | 0 | — | STKKZ |
|  | `REKRI` | Indicator: BOM is recursive | CHAR | 1 | 0 | — | REKRI |
|  | `REKRS` | Indicator: recursiveness allowed | CHAR | 1 | 0 | — | REKRS |
|  | `CADPO` | CAD Indicator | CHAR | 1 | 0 | — | CADPO |
|  | `NFMAT` | Follow-up material in BOM item - NOT IN USE | CHAR | 40 | 0 | MARA | CS_NFMAT |
|  | `NLFZT` | Lead-time offset | DEC | 3 | 0 | — | NLFZT |
|  | `VERTI` | Distribution key for component consumption | CHAR | 4 | 0 | T437V | SA_VERTI |
|  | `ALPOS` | Indicator: alternative item | CHAR | 1 | 0 | — | ALPOS |
|  | `EWAHR` | Usage Probability in % (Alternative Item) | DEC | 3 | 0 | — | EWAHR |
|  | `EKGRP` | Purchasing Group | CHAR | 3 | 0 | T024 | EKGRP |
|  | `LIFZT` | Delivery time in days | DEC | 3 | 0 | — | LIFZT |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `PREIS` | Price | CURR | 11 | 2 | — | CPREI |
|  | `PEINH` | Price unit | DEC | 5 | 0 | — | PEINH |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `SAKTO` | Cost element | CHAR | 10 | 0 | — | SAKTO |
|  | `ROANZ` | Required Number of Variable-Size Items | QUAN | 13 | 3 | — | ROANZ |
|  | `ROMS1` | Size 1 | QUAN | 13 | 3 | — | ROMS1 |
|  | `ROMS2` | Size 2 | QUAN | 13 | 3 | — | ROMS2 |
|  | `ROMS3` | Size 3 | QUAN | 13 | 3 | — | ROMS3 |
|  | `ROMEI` | Unit of measure for sizes 1 to 3 | UNIT | 3 | 0 | T006 | ROMEI |
|  | `ROMEN` | Variable-Size Item Quantity per Piece (PC) | QUAN | 13 | 3 | — | ROMEN |
|  | `RFORM` | Formula Key for Variable-Size Items | CHAR | 2 | 0 | T418F | RFORM |
|  | `UPSKZ` | Indicator: sub-items exist | CHAR | 1 | 0 | — | UPSKZ |
|  | `VALKZ` | Indicator: item in more than one alternative | CHAR | 1 | 0 | — | VALKZ |
|  | `LTXSP` | Long Text Language, for Creation of a Change Document | LANG | 1 | 0 | T002 | LTXSP_CP |
|  | `POTX1` | BOM Item Text (Line 1) | CHAR | 40 | 0 | — | POTX1 |
|  | `POTX2` | BOM Item Text (Line 2) | CHAR | 40 | 0 | — | POTX2 |
|  | `OBJTY` | Object type (BOM item) | CHAR | 1 | 0 | — | OBJTY |
|  | `MATKL` | Material Group | CHAR | 9 | 0 | T023 | MATKL |
|  | `WEBAZ` | Goods receipt processing time in days | DEC | 3 | 0 | — | WEBAZ |
|  | `DOKAR` | Document Type | CHAR | 3 | 0 | TDWA | DOKAR |
|  | `DOKNR` | Document number | CHAR | 25 | 0 | — | DOKNR |
|  | `DOKVR` | Document Version | CHAR | 2 | 0 | — | DOKVR |
|  | `DOKTL` | Document Part | CHAR | 3 | 0 | — | DOKTL_D |
|  | `CSSTR` | Average material purity in % | DEC | 5 | 2 | — | CSSTR |
|  | `CLASS` | Class number | CHAR | 18 | 0 | — | KLASSE_D |
|  | `KLART` | Class Type | CHAR | 3 | 0 | TCLA | KLASSENART |
|  | `POTPR` | Resulting item category | CHAR | 1 | 0 | T418 | POTPR |
|  | `AWAKZ` | Selection indicator for configurable BOMs | CHAR | 1 | 0 | — | AWAKZ |
|  | `INSKZ` | Instance indicator | CHAR | 1 | 0 | — | INSKZ |
|  | `VCEKZ` | Indicator: not displayed in configuration editor | CHAR | 1 | 0 | — | VCEKZ |
|  | `VSTKZ` | Indicator: not displayed in single-level configuration | CHAR | 1 | 0 | — | VSTKZ |
|  | `VACKZ` | Indicator: not displayed in automatic configuration | CHAR | 1 | 0 | — | VACKZ |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `CLOBK` | Required Component | CHAR | 1 | 0 | — | CLOBK |
|  | `CLMUL` | Multiple Selection Allowed | CHAR | 1 | 0 | — | CLMULT |
|  | `CLALT` | Alternative Display Format | CHAR | 1 | 0 | — | CLALT |
|  | `CVIEW` | Organizational Area | CHAR | 10 | 0 | — | ABTEILUNG |
|  | `KNOBJ` | Number of Object with Assigned Dependencies | NUMC | 18 | 0 | — | KNOBJ |
|  | `LGORT` | Issue Location for Production Order | CHAR | 4 | 0 | T001L | CSLGO |
|  | `KZKUP` | Indicator: co-product | CHAR | 1 | 0 | — | KZKUP |
|  | `INTRM` | Intra Material | CHAR | 40 | 0 | — | INTRM |
|  | `TPEKZ` | Indicator: restrictions exist | CHAR | 1 | 0 | — | TPEKZ |
|  | `STVKN` | Inherited node number of BOM item | NUMC | 8 | 0 | — | STVKN |
|  | `DVDAT` | Date of last date shift | DATS | 8 | 0 | — | DVDAT |
|  | `DVNAM` | Name of the user who carried out the date shift | CHAR | 12 | 0 | — | DVNAM |
|  | `DSPST` | Explosion type | CHAR | 2 | 0 | T414 | CS_DISPO |
|  | `ALPST` | Alternative item: strategy | CHAR | 1 | 0 | — | CS_ALPST |
|  | `ALPRF` | Alternative item: ranking order | NUMC | 2 | 0 | — | CS_ALPRF |
|  | `ALPGR` | Alternative item: group | CHAR | 2 | 0 | — | CS_ALPGR |
|  | `KZNFP` | Indicator: Follow-Up Item | CHAR | 1 | 0 | — | CS_KZNFP |
|  | `NFGRP` | Follow-up group | CHAR | 2 | 0 | — | CS_NFGRP |
|  | `NFEAG` | Discontinuation group | CHAR | 2 | 0 | — | CS_NFEAG |
|  | `KNDVB` | Indicator: manual change to sales order BOM | CHAR | 1 | 0 | — | CS_KNDVB |
|  | `KNDBZ` | Indicator: BOM item changed/selected via obj. dependencies | CHAR | 1 | 0 | — | CS_KNDBZ |
|  | `KSTTY` | BOM category of original sales order BOM item | CHAR | 1 | 0 | — | CS_KSTTY |
|  | `KSTNR` | Bill of material for original sales order BOM item | CHAR | 8 | 0 | — | CS_KSTNR |
|  | `KSTKN` | Node number of original sales order BOM item | NUMC | 8 | 0 | — | CS_KSTKN |
|  | `KSTPZ` | Counter for original sales order BOM item | NUMC | 8 | 0 | — | CS_KSTPZ |
|  | `CLSZU` | Classification number | NUMC | 8 | 0 | — | CS_CLSZU |
|  | `KZCLB` | Indicator: classification as selection condition | CHAR | 1 | 0 | — | CS_KZCLB |
|  | `AEHLP` | Date Shift Hierarchy Indicator | NUMC | 2 | 0 | — | CC_AEHLP |
|  | `PRVBE` | Production Supply Area | CHAR | 10 | 0 | PVBE | PRVBE |
|  | `NLFZV` | Lead-time offset for operation | DEC | 3 | 0 | — | CS_NLFZV |
|  | `NLFMV` | Unit for lead-time offset for operation | UNIT | 3 | 0 | T006 | CS_NLFMV |
|  | `IDPOS` | Item group | CHAR | 20 | 0 | — | CS_IDPOS |
|  | `IDHIS` | History counter | NUMC | 5 | 0 | — | CS_IDHIS |
|  | `IDVAR` | Component Variant | CHAR | 5 | 0 | — | CS_IDVAR |
|  | `ALEKZ` | ALE indicator | CHAR | 1 | 0 | — | CS_ALEKZ |
|  | `ITMID` | External identification of an item | CHAR | 8 | 0 | — | CS_ITMID |
|  | `GUID` | Temporarily not used | CHAR | 22 | 0 | — | CS_CHAR22 |
|  | `ITSOB` | Special Procurement Type for BOM Item | CHAR | 2 | 0 | — | CS_SOBSL |
|  | `RFPNT` | Reference point for BOM transfer | CHAR | 20 | 0 | TCNRFP | CN_RFPNT |
|  | `GUIDX` | Global identification of an item's change status | RAW | 16 | 0 | — | CS_GUID |
|  | `SGT_CMKZ` | Segmentation Maintained for BOM Components | CHAR | 1 | 0 | — | SGT_CMKZ |
|  | `SGT_CATV` | Segmentation Value | CHAR | 40 | 0 | — | SGT_CATV |
|  | `VALID_TO` | Valid-to date | DATS | 8 | 0 | — | DATUB |
|  | `VALID_TO_RKEY` | Valid-to date | DATS | 8 | 0 | — | DATUB |
|  | `ECN_TO` | Change Number To | CHAR | 12 | 0 | — | AENRA |
|  | `ECN_TO_RKEY` | Change Number To | CHAR | 12 | 0 | — | AENRA |
|  | `ABLAD` | Unloading Point | CHAR | 25 | 0 | — | ABLAD |
|  | `WEMPF` | Goods Recipient | CHAR | 12 | 0 | — | WEMPF |
|  | `STVKN_VERSN` | Inherited node number of BOM item | NUMC | 8 | 0 | — | STVKN |
|  | `LASTCHANGEDATETIME` | UTC Time Stamp in Long Form (YYYYMMDDhhmmssmmmuuun) | DEC | 21 | 7 | — | TIMESTAMPL |
|  | `SFWIND` | Indicator: Software component | CHAR | 1 | 0 | — | CS_SFWIND |
|  | `DUMMY_STPO_INCL_EEW_PS` | Data Element for Extensibility of Maintain BOM Item | CHAR | 1 | 0 | — | STPO_INCL_EEW |
|  | `CUFACTOR` | CU: Number of CU Instances | NUMC | 6 | 0 | * | /CUM/CUFACTOR |
|  | `/SAPMP/MET_LRCH` | Length Calculation Method | CHAR | 2 | 0 | — | /SAPMP/MET_LRCH |
|  | `/SAPMP/MAX_FERTL` | Maximum Production Length | QUAN | 13 | 3 | — | /SAPMP/MAX_FERTL |
|  | `/SAPMP/FIX_AS_J` | Fixed Scrap - Any Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_J |
|  | `/SAPMP/FIX_AS_E` | Fixed Scrap - First Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_E |
|  | `/SAPMP/FIX_AS_L` | Fixed Scrap - Last Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_L |
|  | `/SAPMP/ABL_ZAHL` | Number of Run-In Lengths | NUMC | 6 | 0 | — | /SAPMP/ABL_ZAHL |
|  | `/SAPMP/RUND_FAKT` | Rounding Value | QUAN | 13 | 3 | — | /SAPMP/RUND_FAKT |
|  | `FSH_VMKZ` | Deviation Values Maintained for Component at Variant Level | CHAR | 1 | 0 | — | FSH_VMKZ |
|  | `FSH_PGQR` | Quantity Distribution Profile | CHAR | 18 | 0 | — | FSH_QD_PROFILE |
|  | `FSH_PGQRRF` | Reference to Quantity Distribution Profile | CHAR | 1 | 0 | — | FSH_PGQRRF |
|  | `FSH_CRITICAL_COMP` | Critical Component Indicator | CHAR | 1 | 0 | — | FSH_CRITICAL_COMP |
|  | `FSH_CRITICAL_LEVEL` | Crtical Level of a Component in BoM | DEC | 2 | 0 | — | FSH_CRITICAL_LEVEL |
|  | `FUNCID` | Function Identifier | CHAR | 40 | 0 | — | CCC_FUNCID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `ROMEI`, `NLFMV` |
| `T418` | `POSTP`, `POTPR` |
| `AENR` | `AENNR` |
| `LFA1` | `LIFNR` |
| `MARA` | `NFMAT` |
| `PVBE` | `PRVBE` |
| `T000` | `MANDT` |
| `T001L` | `LGORT` |
| `T001W` | `PSWRK` |
| `T002` | `LTXSP` |
| `T023` | `MATKL` |
| `T024` | `EKGRP` |
| `T024E` | `EKORG` |
| `T413` | `ERSKZ` |
| `T414` | `DSPST` |
| `T417` | `BEIKZ` |
| `T418F` | `RFORM` |
| `T437V` | `VERTI` |
| `TCK08` | `SANKA` |
| `TCLA` | `KLART` |
| `TCNRFP` | `RFPNT` |
| `TCURC` | `WAERS` |
| `TDWA` | `DOKAR` |
| `TVRL` | `RVREL` |
