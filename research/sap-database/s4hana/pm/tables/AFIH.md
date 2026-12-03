# AFIH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table AFIH.

- **字段总数**: 69
- **主键字段**: 2
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AUFNR` | Order Number | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `ARTPR` | Priority Type | CHAR | 2 | 0 | T356A | ARTPR |
|  | `PRIOK` | Priority | CHAR | 1 | 0 | T356 | PRIOK |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | EQUI | EQUNR |
|  | `BAUTL` | Assembly | CHAR | 40 | 0 | MARA | BAUTL |
|  | `ILOAN` | Location and account assignment for technical object | CHAR | 12 | 0 | ILOA | ILOAN |
|  | `ILOAI` | ILOA Individual | CHAR | 1 | 0 | — | ILOAI |
|  | `ANLZU` | System Condition | CHAR | 1 | 0 | T357M | ANLZU |
|  | `IWERK` | Maintenance Planning Plant | CHAR | 4 | 0 | T399I | IWERK |
|  | `INGPR` | Planner Group for Customer Service and Plant Maintenance | CHAR | 3 | 0 | T024I | INGRP |
|  | `APGRP` | Responsible Planner Group or Department | CHAR | 3 | 0 | T024A | VAGRP |
|  | `PM_OBJTY` | Object Type of CIM Resources for Work Center | CHAR | 2 | 0 | — | PM_OBJTY |
|  | `GEWRK` | Object ID of the Work Center | NUMC | 8 | 0 | CRID | LGWID |
|  | `KUNUM` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNUM |
|  | `ANING` | Name of Person Reponsible for System | CHAR | 12 | 0 | — | ANING |
|  | `GAUZT` | Planned downtime in hours | FLTP | 16 | 16 | — | GAUZT |
|  | `GAUEH` | Unit for Breakdown Duration | UNIT | 3 | 0 | T006 | MAUEH |
|  | `ANLBD` | Date until which the system is available | DATS | 8 | 0 | — | ANLBD |
|  | `ANLVD` | Date from which the system is available | DATS | 8 | 0 | — | ANLVD |
|  | `ANLBZ` | Time until which the system is available | TIMS | 6 | 0 | — | ANLBZ |
|  | `ANLVZ` | Time from Which System is Available | TIMS | 6 | 0 | — | ANLVZ |
|  | `INSPK` | Name of Person Responsible for Technical Inspection | CHAR | 12 | 0 | — | INSPK |
|  | `DATAN` | Date of Technical Inspection | DATS | 8 | 0 | — | DATAN |
|  | `WARPL` | Maintenance Plan | CHAR | 12 | 0 | MPLA | WARPL |
|  | `ABNUM` | Maintenance Plan Call Number | INT4 | 10 | 0 | — | ABNUM |
|  | `WAPOS` | Maintenance item | CHAR | 16 | 0 | — | WAPOS |
|  | `LAUFN` | Order number | CHAR | 12 | 0 | AUFK | LAUFN |
|  | `OBKNR` | Object list number | INT8 | 19 | 0 | SER00 | OBJKNR |
|  | `REVNR` | Revision for Plant Maintenance and Customer Service | CHAR | 8 | 0 | T352R | REVNI |
|  | `ADDAT` | PM Order: Reference Date | DATS | 8 | 0 | — | ADDAT |
|  | `ADUHR` | Time of Reference Date | TIMS | 6 | 0 | — | ADUHR |
|  | `IPHAS` | Maintenance Processing Phase | CHAR | 1 | 0 | — | PM_PHASE |
|  | `ILART` | Maintenance activity type | CHAR | 3 | 0 | T353I | ILA |
|  | `QMNUM` | Notification Number | CHAR | 12 | 0 | QMEL | QMNUM |
|  | `HISDA` | PM request: History date | DATS | 8 | 0 | — | HISDA |
|  | `AKKNZ` | Order Category Indicator Plant Maintenance | CHAR | 1 | 0 | — | AKKNZ |
|  | `PLKNZ` | Maintenance order planning indicator | CHAR | 1 | 0 | — | AUF_PLKNZ |
|  | `SERIALNR` | Serial Number | CHAR | 18 | 0 | — | GERNR |
|  | `SERMAT` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `DEVICEID` | Additional Device Data | CHAR | 40 | 0 | — | DEVICEID |
|  | `SCREENTY` | Scenario or Subscreen Category | CHAR | 4 | 0 | TQBT | SCRTP |
|  | `ADPSP` | Reference Element PM/PS | CHAR | 40 | 0 | — | ADDCOMPARE_CORE |
|  | `RSUPG` | Upgrade Order Indicator | CHAR | 1 | 0 | — | RSUPG |
|  | `CHANGEDDATETIME` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TZNTSTMPS |
|  | `MAINTORDPERSONRESPONSIBLE` | Person Responsible ID | CHAR | 12 | 0 | — | EAMS_PERSON_RESPONSIBLE |
|  | `MAINTORDOVRLPROCPHASE` | Process Phase | CHAR | 2 | 0 | — | EAM_OSTAT_PHASE |
|  | `MAINTORDOVRLPROCSUBPHASE` | Process Subphase | CHAR | 4 | 0 | * | EAM_OSTAT_SPHASE |
|  | `DUMMY_AFIH_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `/ISDFPS/OBJNR` | Object number | CHAR | 22 | 0 | * | J_OBJNR |
|  | `/ISDFPS/MEQUI` | Master Equipment | CHAR | 18 | 0 | * | /ISDFPS/MEQUI |
|  | `/ISDFPS/MHIO_ADDATE` | Completion Date for Call Object | DATS | 8 | 0 | — | MHIO_ADDAT |
|  | `/ISDFPS/MHIO_ADTIME` | Completion Time for Call Object | TIMS | 6 | 0 | — | MHIO_ADUHR |
|  | `/ISDFPS/USERMODE` | Scheduling determined by user | CHAR | 1 | 0 | — | USERMOD |
|  | `UII` | Unique Item Identifier | CHAR | 72 | 0 | — | UII_CHAR72 |
|  | `DATAMODELVERSION` | Data Migration State of Maintenance Order | CHAR | 2 | 0 | — | EAM_SDM_VERSION_AFIH |
|  | `SERVICE_DOC_TYPE` | Business Transaction Type | CHAR | 4 | 0 | — | CRMT_PROCESS_TYPE |
|  | `SERVICE_DOC_ID` | Transaction ID | CHAR | 10 | 0 | — | CRMT_OBJECT_ID_DB |
|  | `SERVICE_DOC_ITEM_ID` | Shortened Item Number in Document | NUMC | 6 | 0 | — | CRMS4_NUMBER_INT |
|  | `IS_BILLABLE` | Logical Variable | CHAR | 1 | 0 | — | CRMT_BOOLEAN |
|  | `FLDLOGSDELIVISHELDONSHORE` | Hold On-Shore | CHAR | 1 | 0 | — | FLOG_HOLD |
|  | `MAINTORDPROCMTINTEGSCENARIO` | Procurement Mode for Maintenance Order | CHAR | 1 | 0 | — | MAINTORDPROCMTINTEGSCENARIO |
|  | `ORCOD` | PM/CS Order Code Indicating Rotable Process | CHAR | 1 | 0 | * | ADPM_ORDERCODE |
|  | `PRMAN` | CMC: Priority Manually Changed | CHAR | 1 | 0 | — | ADPM_PRMAN |
|  | `PRVAL` | Priority for PM/CS Orders | NUMC | 2 | 0 | — | ADPM_RTPRIO |
|  | `TWTDE` | CMC: Use Minimum or Standard TWT from PP Matrix | CHAR | 1 | 0 | — | ADPM_TWTFLAG |
|  | `MSTCK` | Single-Character Flag | CHAR | 1 | 0 | — | CHAR1 |
|  | `LACD_DATE` | Final Due Date | DATS | 8 | 0 | — | LACD_DATE |
|  | `OLD_LACD_DATE` | Previous Final Due Date | DATS | 8 | 0 | — | LACD_OLD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `AUFNR`, `LAUFN` |
| `MARA` | `BAUTL`, `SERMAT` |
| `CRID` | `GEWRK` |
| `EQUI` | `EQUNR` |
| `ILOA` | `ILOAN` |
| `KNA1` | `KUNUM` |
| `MPLA` | `WARPL` |
| `QMEL` | `QMNUM` |
| `SER00` | `OBKNR` |
| `T000` | `MANDT` |
| `T006` | `GAUEH` |
| `T024A` | `APGRP` |
| `T024I` | `INGPR` |
| `T352R` | `REVNR` |
| `T353I` | `ILART` |
| `T356` | `PRIOK` |
| `T356A` | `ARTPR` |
| `T357M` | `ANLZU` |
| `T399I` | `IWERK` |
| `TQBT` | `SCREENTY` |
