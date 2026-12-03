# CRHD — SAP ECC 表结构

- **字段总数**: 127
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJTY` | Object types of the CIM resource | CR_OBJTY | — | CHAR | 2 | 0 |
| `OBJID` | Object ID of the resource | CR_OBJID | CRID | NUMC | 8 | 0 |
| `BEGDA` | Start Date | BEGDATUM | — | DATS | 8 | 0 |
| `ENDDA` | End Date | ENDDATUM | — | DATS | 8 | 0 |
| `AEDAT_GRND` | Changed on | AEDTM | — | DATS | 8 | 0 |
| `AENAM_GRND` | User Name | USRNAME | — | CHAR | 12 | 0 |
| `AEDAT_VORA` | Changed on | AEDTM | — | DATS | 8 | 0 |
| `AENAM_VORA` | User Name | USRNAME | — | CHAR | 12 | 0 |
| `AEDAT_TERM` | Changed on | AEDTM | — | DATS | 8 | 0 |
| `AENAM_TERM` | User Name | USRNAME | — | CHAR | 12 | 0 |
| `AEDAT_TECH` | Changed on | AEDTM | — | DATS | 8 | 0 |
| `AENAM_TECH` | User Name | USRNAME | — | CHAR | 12 | 0 |
| `ARBPL` | Work center | ARBPL | — | CHAR | 8 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `VERWE` | Work Center Category | AP_VERWE | TC30 | CHAR | 4 | 0 |
| `LVORM` | Deletion flag for work center | AP_LOEVORM | — | CHAR | 1 | 0 |
| `PAR01` | First work center parameter (for formulas) | AP_PAR01 | TC20 | CHAR | 6 | 0 |
| `PAR02` | Second work center parameter (for formulas) | AP_PAR02 | TC20 | CHAR | 6 | 0 |
| `PAR03` | Third work center parameter (for formulas) | AP_PAR03 | TC20 | CHAR | 6 | 0 |
| `PAR04` | Fourth work center parameter (for formulas) | AP_PAR04 | TC20 | CHAR | 6 | 0 |
| `PAR05` | Fifth work center parameter (for formulas) | AP_PAR05 | TC20 | CHAR | 6 | 0 |
| `PAR06` | Sixth work center parameter (for formulas) | AP_PAR06 | TC20 | CHAR | 6 | 0 |
| `PARU1` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARU2` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARU3` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARU4` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARU5` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARU6` | Parameter unit | AP_PARUNIT | T006 | UNIT | 3 | 0 |
| `PARV1` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PARV2` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PARV3` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PARV4` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PARV5` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PARV6` | Parameter value | AP_PARVAL | — | QUAN | 9 | 3 |
| `PLANV` | Key for task list usage | AP_PLANV | TC23 | CHAR | 3 | 0 |
| `STAND` | Work center location | AP_STAND | T499S | CHAR | 10 | 0 |
| `VERAN` | Person responsible for the work center | AP_VERAN | TC24 | CHAR | 3 | 0 |
| `VGWTS` | Standard value key | VORGSCHL | TC21 | CHAR | 4 | 0 |
| `VGM01` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `VGM02` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `VGM03` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `VGM04` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `VGM05` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `VGM06` | Rule for standard value maintenance | AP_VGW_MES | — | CHAR | 1 | 0 |
| `XDEFA` | Indicator: Work center for default values | AP_DEFAULT | — | CHAR | 1 | 0 |
| `XKOST` | Indicator: Work center is maintained for costing | AP_XKOST | — | CHAR | 1 | 0 |
| `XSPRR` | Indicator: Work center is locked | AP_XSPRR | — | CHAR | 1 | 0 |
| `XTERM` | Indicator: Work center is maintained for scheduling | AP_XTERM | — | CHAR | 1 | 0 |
| `ZGR01` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR02` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR03` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR04` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR05` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR06` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `KTSCH` | Standard text key | KTSCH | T435 | CHAR | 7 | 0 |
| `LOANZ` | Number of Time Tickets | LOHNANZ | — | DEC | 3 | 0 |
| `LOART` | Wage Type | LOHNART | — | CHAR | 4 | 0 |
| `LOGRP` | Wage group | LOHNGRP | T421 | CHAR | 3 | 0 |
| `QUALF` | Suitability | QUALF | T423 | CHAR | 2 | 0 |
| `RASCH` | Setup Type Key | RUEARSCHLU | T428 | CHAR | 2 | 0 |
| `STEUS` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `VGE01` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGE02` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGE03` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGE04` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGE05` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGE06` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `KTSCH_REF` | Indicator: Standard text key is referenced | KTSCH_REF | — | CHAR | 1 | 0 |
| `LOART_REF` | Indicator: Wage type is referenced | LOART_REF | — | CHAR | 1 | 0 |
| `LOANZ_REF` | Indicator: Number of time tickets is referenced | LOANZ_REF | — | CHAR | 1 | 0 |
| `LOGRP_REF` | Indicator: Wage group is referenced | LOGRP_REF | — | CHAR | 1 | 0 |
| `QUALF_REF` | Indicator: Suitability is referenced | QUALF_REF | — | CHAR | 1 | 0 |
| `RASCH_REF` | Indicator: Setup type key is referenced | RASCH_REF | — | CHAR | 1 | 0 |
| `STEUS_REF` | Indicator: Control key is referenced | STEUS_REF | — | CHAR | 1 | 0 |
| `FORT1` | Formula for setup time | AP_FORM_T1 | TC25 | CHAR | 6 | 0 |
| `FORT2` | Formula for the duration of processing time | AP_FORM_T2 | TC25 | CHAR | 6 | 0 |
| `FORT3` | Formula for teardown time | AP_FORM_T3 | TC25 | CHAR | 6 | 0 |
| `KAPID` | Capacity ID | KAPID | KAKO | NUMC | 8 | 0 |
| `ORTGR` | Location group | ORTSGRUPPE | — | CHAR | 4 | 0 |
| `ZEIWN` | Unit for the standard queue time | DZEIWN | T006 | UNIT | 3 | 0 |
| `ZWNOR` | Standard queue time | DZWNOR | — | QUAN | 9 | 3 |
| `ZEIWM` | Unit for the minumum queue time | DZEIWM | T006 | UNIT | 3 | 0 |
| `ZWMIN` | Minimum queue time | DZWMIN | — | QUAN | 9 | 3 |
| `FORMR` | Indicator: same formulas as in capacity | FLGFORMART | — | CHAR | 1 | 0 |
| `MATYP` | Machine type | MATYP | TMATY | CHAR | 10 | 0 |
| `CPLGR` | CAPP planner group | CPLGR | T024C | CHAR | 3 | 0 |
| `SORTB` | Sort string | SORTB | TSRTB | CHAR | 9 | 0 |
| `MTRVP` | Additional time percentage for setup | MTRVP | — | DEC | 3 | 1 |
| `MTMVP` | Additional time percentage for machines | MTMVP | — | DEC | 3 | 1 |
| `MTPVP` | Aditional time percentage for labor | MTPVP | — | DEC | 3 | 1 |
| `RSANZ` | Number of confirmation slips | CR_RS_ANZ | — | NUMC | 3 | 0 |
| `PDEST` | Printer for shop papers | CR_PDEST | TSP03 | CHAR | 4 | 0 |
| `HROID` | Object ID | HROBJID | PLOGI | NUMC | 8 | 0 |
| `FORTN` | Formula for the duration of other types of int. processing | AP_FORM_TN | TC25 | CHAR | 6 | 0 |
| `ZGR01_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `ZGR02_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `ZGR03_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `ZGR04_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `ZGR05_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `ZGR06_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `STEUS_C` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `STEUS_I` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `STEUS_N` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `STEUS_Q` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `RUZUS` | Key: rounding and additional values | RUZUS | TCERS | CHAR | 4 | 0 |
| `RSANZ_REF` | Indicator: Number of confirmation slips is referenced | RSANZ_REF | — | CHAR | 1 | 0 |
| `PRVBE` | Production Supply Area | PRVBE | PVBE | CHAR | 10 | 0 |
| `SUBSYS` | Subsystem Identifier for QM Subsystem Interface | QEIFSUBSYS | QISUB | CHAR | 6 | 0 |
| `BDEGR` | Grouping for Connection to Subsystem | BDEGR | — | CHAR | 3 | 0 |
| `RGEKZ` | Indicator: Backflushing | RGEKZAP | — | CHAR | 1 | 0 |
| `HRTYP` | Object Type | OTYPE | T778O | CHAR | 2 | 0 |
| `SLWID` | Key word ID for user-defined fields | SLWID | TCN00 | CHAR | 7 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `SLWID_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `LIFNR_REF` | Field is referenced | AP_KZREF | — | CHAR | 1 | 0 |
| `VGARB` | Unit of measure of work | VGWRTAR | T006 | UNIT | 3 | 0 |
| `VGDIM` | Dimension of work | VGDIMAR | T006D | CHAR | 6 | 0 |
| `HRPLVAR` | Plan Version | PLVAR | T778P | CHAR | 2 | 0 |
| `VGDAU` | Normal duration/unit | DAUNORE | — | UNIT | 3 | 0 |
| `STOBJ` | Object number | J_OBJNR | — | CHAR | 22 | 0 |
| `RESGR` | Matrix identification | MATRIX_ID | TCYMI | CHAR | 8 | 0 |
| `LGORT_RES` | Storage location storage resource | LGORT_RES | T001L | CHAR | 4 | 0 |
| `MIXMAT` | Indicator: mixing of material allowed | MIXMAT | — | CHAR | 1 | 0 |
| `ISTBED_KZ` | Calculation of actual capacity requirements | CY_ISTBEDKZ | — | CHAR | 1 | 0 |
| `SRTYPE` | Shift Report Type | COCF_SR_SRTYPE | COCF_CU_SRTYPE | CHAR | 10 | 0 |
| `SNTYPE` | Shift Note Type | COCF_SN_SNTYPE | TQ80 | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `PARU1`, `PARU2`, `PARU3`, `PARU4`, `PARU5`, `PARU6` 等 15 个 |
| `TC20` | `PAR01`, `PAR02`, `PAR03`, `PAR04`, `PAR05`, `PAR06` |
| `TC31` | `ZGR01`, `ZGR02`, `ZGR03`, `ZGR04`, `ZGR05`, `ZGR06` |
| `T430` | `STEUS`, `STEUS_C`, `STEUS_I`, `STEUS_N`, `STEUS_Q` |
| `TC25` | `FORT1`, `FORT2`, `FORT3`, `FORTN` |
| `COCF_CU_SRTYPE` | `SRTYPE` |
| `CRID` | `OBJID` |
| `KAKO` | `KAPID` |
| `LFA1` | `LIFNR` |
| `PLOGI` | `HROID` |
| `PVBE` | `PRVBE` |
| `QISUB` | `SUBSYS` |
| `T000` | `MANDT` |
| `T001L` | `LGORT_RES` |
| `T001W` | `WERKS` |
| `T006D` | `VGDIM` |
| `T024C` | `CPLGR` |
| `T421` | `LOGRP` |
| `T423` | `QUALF` |
| `T428` | `RASCH` |
| `T435` | `KTSCH` |
| `T499S` | `STAND` |
| `T778O` | `HRTYP` |
| `T778P` | `HRPLVAR` |
| `TC21` | `VGWTS` |
| `TC23` | `PLANV` |
| `TC24` | `VERAN` |
| `TC30` | `VERWE` |
| `TCERS` | `RUZUS` |
| `TCN00` | `SLWID` |
| `TCYMI` | `RESGR` |
| `TMATY` | `MATYP` |
| `TQ80` | `SNTYPE` |
| `TSP03` | `PDEST` |
| `TSRTB` | `SORTB` |
