# AFIH — SAP ECC 表结构

- **字段总数**: 45
- **所属模块**: ECC pm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `ARTPR` | Priority Type | ARTPR | T356A | CHAR | 2 | 0 |
| `PRIOK` | Priority | PRIOK | T356 | CHAR | 1 | 0 |
| `EQUNR` | Equipment Number | EQUNR | EQUI | CHAR | 18 | 0 |
| `BAUTL` | Assembly | BAUTL | MARA | CHAR | 18 | 0 |
| `ILOAN` | Location and account assignment for technical object | ILOAN | ILOA | CHAR | 12 | 0 |
| `ILOAI` | ILOA Individual | ILOAI | — | CHAR | 1 | 0 |
| `ANLZU` | Syst.Condition | ANLZU | T357M | CHAR | 1 | 0 |
| `IWERK` | Maintenance Planning Plant | IWERK | T399I | CHAR | 4 | 0 |
| `INGPR` | Planner Group for Customer Service and Plant Maintenance | INGRP | T024I | CHAR | 3 | 0 |
| `APGRP` | Responsible planner group/department | VAGRP | T024A | CHAR | 3 | 0 |
| `PM_OBJTY` | Object Type of CIM Resources for Work Center | PM_OBJTY | — | CHAR | 2 | 0 |
| `GEWRK` | Object ID of the Work Center | LGWID | CRID | NUMC | 8 | 0 |
| `KUNUM` | Customer Number | KUNUM | KNA1 | CHAR | 10 | 0 |
| `ANING` | Name of Person Reponsible for System | ANING | — | CHAR | 12 | 0 |
| `GAUZT` | Planned downtime in hours | GAUZT | — | FLTP | 16 | 16 |
| `GAUEH` | Unit for Breakdown Duration | MAUEH | T006 | UNIT | 3 | 0 |
| `ANLBD` | Date until which the system is available | ANLBD | — | DATS | 8 | 0 |
| `ANLVD` | Date from which the system is available | ANLVD | — | DATS | 8 | 0 |
| `ANLBZ` | Time until which the system is available | ANLBZ | — | TIMS | 6 | 0 |
| `ANLVZ` | Time from Which System is Available | ANLVZ | — | TIMS | 6 | 0 |
| `INSPK` | Name of Person Responsible for Technical Inspection | INSPK | — | CHAR | 12 | 0 |
| `DATAN` | Date of Technical Inspection | DATAN | — | DATS | 8 | 0 |
| `WARPL` | Maintenance Plan | WARPL | MPLA | CHAR | 12 | 0 |
| `ABNUM` | Maintenance Plan Call Number | ABNUM | — | INT4 | 10 | 0 |
| `WAPOS` | Maintenance item | WAPOS | — | CHAR | 16 | 0 |
| `LAUFN` | Order number | LAUFN | AUFK | CHAR | 12 | 0 |
| `OBKNR` | Object list number | OBJKNR | SER00 | INT4 | 10 | 0 |
| `REVNR` | Revision for Plant Maintenance and Customer Service | REVNI | T352R | CHAR | 8 | 0 |
| `ADDAT` | PM Order: Reference Date | ADDAT | — | DATS | 8 | 0 |
| `ADUHR` | Time of Reference Date | ADUHR | — | TIMS | 6 | 0 |
| `IPHAS` | Maintenance Processing Phase | PM_PHASE | — | CHAR | 1 | 0 |
| `ILART` | Maintenance activity type | ILA | T353I | CHAR | 3 | 0 |
| `QMNUM` | Notification No | QMNUM | QMEL | CHAR | 12 | 0 |
| `HISDA` | PM request: History date | HISDA | — | DATS | 8 | 0 |
| `AKKNZ` | Order Category Indicator Plant Maintenance | AKKNZ | — | CHAR | 1 | 0 |
| `PLKNZ` | Maintenance order planning indicator | AUF_PLKNZ | — | CHAR | 1 | 0 |
| `SERIALNR` | Serial Number | GERNR | — | CHAR | 18 | 0 |
| `SERMAT` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `DEVICEID` | Additional Device Data | DEVICEID | — | CHAR | 40 | 0 |
| `SCREENTY` | Scenario or Subscreen Category | SCRTP | TQBT | CHAR | 4 | 0 |
| `ADPSP` | Reference Element PM/PS | ADDCOMPARE_CORE | — | CHAR | 40 | 0 |
| `RSUPG` | Upgrade Order Indicator | RSUPG | — | CHAR | 1 | 0 |
| `UII` | Unique Item Identifier | UII_CHAR72 | — | CHAR | 72 | 0 |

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
