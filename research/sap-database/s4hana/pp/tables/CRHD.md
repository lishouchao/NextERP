# CRHD — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRHD.

- **字段总数**: 138
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJTY` | Object types of the CIM resource | CHAR | 2 |
| 3 | `OBJID` | Object ID of the resource | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJTY` | Object types of the CIM resource | CHAR | 2 | 0 | — | CR_OBJTY |
| 🔑 | `OBJID` | Object ID of the resource | NUMC | 8 | 0 | CRID | CR_OBJID |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDATUM |
|  | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDATUM |
|  | `AEDAT_GRND` | Changed on | DATS | 8 | 0 | — | AEDTM |
|  | `AENAM_GRND` | User Name | CHAR | 12 | 0 | — | USRNAME |
|  | `AEDAT_VORA` | Changed on | DATS | 8 | 0 | — | AEDTM |
|  | `AENAM_VORA` | User Name | CHAR | 12 | 0 | — | USRNAME |
|  | `AEDAT_TERM` | Changed on | DATS | 8 | 0 | — | AEDTM |
|  | `AENAM_TERM` | User Name | CHAR | 12 | 0 | — | USRNAME |
|  | `AEDAT_TECH` | Changed on | DATS | 8 | 0 | — | AEDTM |
|  | `AENAM_TECH` | User Name | CHAR | 12 | 0 | — | USRNAME |
|  | `ARBPL` | Work Center | CHAR | 8 | 0 | — | ARBPL |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `VERWE` | Work Center Category | CHAR | 4 | 0 | TC30 | AP_VERWE |
|  | `LVORM` | Deletion flag for work center | CHAR | 1 | 0 | — | AP_LOEVORM |
|  | `PAR01` | First work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR01 |
|  | `PAR02` | Second work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR02 |
|  | `PAR03` | Third work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR03 |
|  | `PAR04` | Fourth work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR04 |
|  | `PAR05` | Fifth work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR05 |
|  | `PAR06` | Sixth work center parameter (for formulas) | CHAR | 6 | 0 | TC20 | AP_PAR06 |
|  | `PARU1` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARU2` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARU3` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARU4` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARU5` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARU6` | Parameter unit | UNIT | 3 | 0 | T006 | AP_PARUNIT |
|  | `PARV1` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PARV2` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PARV3` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PARV4` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PARV5` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PARV6` | Parameter value | QUAN | 9 | 3 | — | AP_PARVAL |
|  | `PLANV` | Key for task list usage | CHAR | 3 | 0 | TC23 | AP_PLANV |
|  | `STAND` | Work center location | CHAR | 10 | 0 | T499S | AP_STAND |
|  | `VERAN` | Person Responsible for the Work Center | CHAR | 3 | 0 | TC24 | AP_VERAN |
|  | `VGWTS` | Standard Value Key | CHAR | 4 | 0 | TC21 | VORGSCHL |
|  | `VGM01` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `VGM02` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `VGM03` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `VGM04` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `VGM05` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `VGM06` | Rule for standard value maintenance | CHAR | 1 | 0 | — | AP_VGW_MES |
|  | `XDEFA` | Indicator: Work center for default values | CHAR | 1 | 0 | — | AP_DEFAULT |
|  | `XKOST` | Indicator: Work center is maintained for costing | CHAR | 1 | 0 | — | AP_XKOST |
|  | `XSPRR` | Indicator: Work center is locked | CHAR | 1 | 0 | — | AP_XSPRR |
|  | `XTERM` | Indicator: Work center is maintained for scheduling | CHAR | 1 | 0 | — | AP_XTERM |
|  | `ZGR01` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR02` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR03` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR04` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR05` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR06` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `KTSCH` | Standard Text Key | CHAR | 7 | 0 | T435 | KTSCH |
|  | `LOANZ` | Number of Time Tickets | DEC | 3 | 0 | — | LOHNANZ |
|  | `LOART` | Wage type | CHAR | 4 | 0 | — | LOHNART |
|  | `LOGRP` | Wage Group | CHAR | 3 | 0 | T421 | LOHNGRP |
|  | `QUALF` | Suitability | CHAR | 2 | 0 | T423 | QUALF |
|  | `RASCH` | Setup Type Key | CHAR | 2 | 0 | T428 | RUEARSCHLU |
|  | `STEUS` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `VGE01` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGE02` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGE03` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGE04` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGE05` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGE06` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `KTSCH_REF` | Indicator: Standard Text ID is Referenced | CHAR | 1 | 0 | — | KTSCH_REF |
|  | `LOART_REF` | Indicator: Wage Type is Referenced | CHAR | 1 | 0 | — | LOART_REF |
|  | `LOANZ_REF` | Indicator: Number of Time Tickets is Referenced | CHAR | 1 | 0 | — | LOANZ_REF |
|  | `LOGRP_REF` | Indicator: Wage Group is Referenced | CHAR | 1 | 0 | — | LOGRP_REF |
|  | `QUALF_REF` | Indicator: Suitability is Referenced | CHAR | 1 | 0 | — | QUALF_REF |
|  | `RASCH_REF` | Indicator: Setup Type Key is Referenced | CHAR | 1 | 0 | — | RASCH_REF |
|  | `STEUS_REF` | Indicator: Control Profile is Referenced | CHAR | 1 | 0 | — | STEUS_REF |
|  | `FORT1` | Formula for setup time | CHAR | 6 | 0 | TC25 | AP_FORM_T1 |
|  | `FORT2` | Formula for the duration of processing time | CHAR | 6 | 0 | TC25 | AP_FORM_T2 |
|  | `FORT3` | Formula for teardown time | CHAR | 6 | 0 | TC25 | AP_FORM_T3 |
|  | `KAPID` | Capacity ID | NUMC | 8 | 0 | KAKO | KAPID |
|  | `ORTGR` | Location Group | CHAR | 4 | 0 | — | ORTSGRUPPE |
|  | `ZEIWN` | Unit for the Standard Queue Time | UNIT | 3 | 0 | T006 | DZEIWN |
|  | `ZWNOR` | Standard Queue Time | QUAN | 9 | 3 | — | DZWNOR |
|  | `ZEIWM` | Unit for the Minimum Queue Time | UNIT | 3 | 0 | T006 | DZEIWM |
|  | `ZWMIN` | Minimum Queue Time | QUAN | 9 | 3 | — | DZWMIN |
|  | `FORMR` | Indicator: same formulas as in capacity | CHAR | 1 | 0 | — | FLGFORMART |
|  | `MATYP` | Machine Type | CHAR | 10 | 0 | TMATY | MATYP |
|  | `CPLGR` | CAPP planner group | CHAR | 3 | 0 | T024C | CPLGR |
|  | `SORTB` | Sort string | CHAR | 9 | 0 | TSRTB | SORTB |
|  | `MTRVP` | Additional time percentage for setup | DEC | 3 | 1 | — | MTRVP |
|  | `MTMVP` | Additional time percentage for machines | DEC | 3 | 1 | — | MTMVP |
|  | `MTPVP` | Aditional time percentage for labor | DEC | 3 | 1 | — | MTPVP |
|  | `RSANZ` | Number of Confirmation Slips | NUMC | 3 | 0 | — | CR_RS_ANZ |
|  | `PDEST` | Printer for shop papers | CHAR | 4 | 0 | TSP03 | CR_PDEST |
|  | `HROID` | Object ID | NUMC | 8 | 0 | PLOGI | HROBJID |
|  | `FORTN` | Formula for the duration of other types of int. processing | CHAR | 6 | 0 | TC25 | AP_FORM_TN |
|  | `ZGR01_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `ZGR02_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `ZGR03_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `ZGR04_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `ZGR05_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `ZGR06_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `STEUS_C` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `STEUS_I` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `STEUS_N` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `STEUS_Q` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `RUZUS` | Key: rounding and additional values | CHAR | 4 | 0 | TCERS | RUZUS |
|  | `RSANZ_REF` | Indicator: Number of Confirmation Slips is Referenced | CHAR | 1 | 0 | — | RSANZ_REF |
|  | `HR` | Work center only resides in HR | CHAR | 1 | 0 | — | AP_KZHR |
|  | `PRVBE` | Production Supply Area | CHAR | 10 | 0 | PVBE | PRVBE |
|  | `SUBSYS` | Subsystem Identifier for QM Subsystem Interface | CHAR | 6 | 0 | QISUB | QEIFSUBSYS |
|  | `BDEGR` | Grouping for Binding to Subsystem | CHAR | 3 | 0 | — | BDEGR |
|  | `RGEKZ` | Indicator: Backflushing | CHAR | 1 | 0 | — | RGEKZAP |
|  | `HRTYP` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
|  | `SLWID` | Key word ID for user-defined fields | CHAR | 7 | 0 | TCN00 | SLWID |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `SLWID_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `LIFNR_REF` | Field is referenced | CHAR | 1 | 0 | — | AP_KZREF |
|  | `VGARB` | Unit of Measure of Work | UNIT | 3 | 0 | T006 | VGWRTAR |
|  | `VGDIM` | Dimension of work | CHAR | 6 | 0 | T006D | VGDIMAR |
|  | `HRPLVAR` | Plan Version | CHAR | 2 | 0 | T778P | PLVAR |
|  | `VGDAU` | Normal duration/unit | UNIT | 3 | 0 | — | DAUNORE |
|  | `STOBJ` | Object number | CHAR | 22 | 0 | — | J_OBJNR |
|  | `RESGR` | Matrix identification | CHAR | 8 | 0 | TCYMI | MATRIX_ID |
|  | `LGORT_RES` | Storage Location Storage Resource | CHAR | 4 | 0 | T001L | LGORT_RES |
|  | `MIXMAT` | Indicator: mixing of material allowed | CHAR | 1 | 0 | — | MIXMAT |
|  | `ISTBED_KZ` | Calculation of actual capacity requirements | CHAR | 1 | 0 | — | CY_ISTBEDKZ |
|  | `LASTCHANGE_DATETIME` | Date and Time of Last Change | DEC | 21 | 7 | — | CR_LASTCHANGE_DATETIME |
|  | `EBELN_EXT` | Purchasing Document Number | CHAR | 10 | 0 | * | EBELN |
|  | `EBELP_EXT` | Item Number of Purchasing Document | NUMC | 5 | 0 | * | EBELP |
|  | `LIFNR_EXT` | Account Number of Supplier | CHAR | 10 | 0 | * | LIFNR |
|  | `EKGRP_EXT` | Purchasing Group | CHAR | 3 | 0 | * | EKGRP |
|  | `EKORG_EXT` | Purchasing organization | CHAR | 4 | 0 | * | EKORG |
|  | `MGHNO_EXT` | Class number | CHAR | 18 | 0 | — | KLASSE_D |
|  | `MATKL_EXT` | Material Group | CHAR | 9 | 0 | * | MATKL |
|  | `PPSKZ` | Indicator for Advanced Planning | CHAR | 1 | 0 | — | PPSKZ |
|  | `SRTYPE` | Shift Report Type | CHAR | 10 | 0 | COCF_CU_SRTYPE | COCF_SR_SRTYPE |
|  | `SNTYPE` | Shift Note Type | CHAR | 2 | 0 | TQ80 | COCF_SN_SNTYPE |
|  | `S_LABOR_TRACK` | Indicates Whether Labor Tracking is Required for Execution | CHAR | 1 | 0 | — | MPE_LABOR_TRACK |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `PARU1`, `PARU2`, `PARU3`, `PARU4`, `PARU5`, `PARU6`, `VGE01`, `VGE02` 等 15 个 |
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
