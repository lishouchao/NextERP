# CATSDB — SAP ECC 表结构

- **字段总数**: 121
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `COUNTER` | Counter for Records in Time Recording | CATSCOUNTE | — | CHAR | 12 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `WORKDATE` | Date | CATSDATE | — | DATS | 8 | 0 |
| `SKOSTL` | Sender Cost Center | SKOSTL | — | CHAR | 10 | 0 |
| `LSTAR` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `SEBELN` | Sending purchase order | SEBELN | — | CHAR | 10 | 0 |
| `SEBELP` | Sending purchase order item | SEBELP | — | NUMC | 5 | 0 |
| `SPRZNR` | Sender Business Process | SPRZNR | — | CHAR | 12 | 0 |
| `LSTNR` | Activity Number | ASNUM | — | CHAR | 18 | 0 |
| `RKOSTL` | Receiver Cost Center | EKOSTL | — | CHAR | 10 | 0 |
| `RPROJ` | Receiver WBS element | EPROJ | — | NUMC | 8 | 0 |
| `RAUFNR` | Receiver Order | EAUFNR | — | CHAR | 12 | 0 |
| `RNPLNR` | Network number | NW_AUFNR | — | CHAR | 12 | 0 |
| `RAUFPL` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `RAPLZL` | General counter for order | CO_APLZL | — | NUMC | 8 | 0 |
| `RKDAUF` | Receiver sales order | EKDAU | — | CHAR | 10 | 0 |
| `RKDPOS` | Item number in receiver sales order | EKDPO | — | NUMC | 6 | 0 |
| `RKSTR` | Receiver cost object | EKSTR | — | CHAR | 12 | 0 |
| `RPRZNR` | Receiver business process | EPRZNR | — | CHAR | 12 | 0 |
| `PAOBJNR` | Profitability Segment Number (CO-PA) | RKEOBJNR | — | NUMC | 10 | 0 |
| `FUND` | Receiver fund | FM_EFONDS | — | CHAR | 10 | 0 |
| `FUNC_AREA` | Receiving Functional Area | EFKTBER | — | CHAR | 16 | 0 |
| `GRANT_NBR` | Receiver Grant | GM_GRANT_RECEIVER | — | CHAR | 20 | 0 |
| `S_FUND` | Sender fund | FM_SFONDS | — | CHAR | 10 | 0 |
| `S_FUNC_AREA` | Sending Functional Area | SFKTBER | — | CHAR | 16 | 0 |
| `S_GRANT_NBR` | Sender Grant | GM_GRANT_SENDER | — | CHAR | 20 | 0 |
| `BUDGET_PD` | FM: Receiver Budget Period | FM_EBUDGET_PERIOD | — | CHAR | 10 | 0 |
| `SBUDGET_PD` | FM: Sender Budget Period | FM_SBUDGET_PERIOD | — | CHAR | 10 | 0 |
| `AWART` | Attendance or Absence Type | AWART | — | CHAR | 4 | 0 |
| `LGART` | Wage Type | LGART | — | CHAR | 4 | 0 |
| `KAPID` | Capacity ID | KAPID | — | NUMC | 8 | 0 |
| `SPLIT` | Split number | CY_SPLIT | — | INT1 | 3 | 0 |
| `REINR` | Trip Number | REINR | — | NUMC | 10 | 0 |
| `WABLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `VERSL` | Overtime Compensation Type | VRSCH | T555R | CHAR | 1 | 0 |
| `WTART` | Tax area work center | HRWRKAR | — | CHAR | 4 | 0 |
| `BWGRL` | Valuation basis | CATSBWGRL | — | CURR | 13 | 2 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `AUFKZ` | Extra Pay Indicator | AUFKN | — | CHAR | 1 | 0 |
| `TRFGR` | Pay Scale Group | TRFGR | — | CHAR | 8 | 0 |
| `TRFST` | Pay Scale Level | TRFST | — | CHAR | 2 | 0 |
| `PRAKN` | Premium Number | PRAKN | — | CHAR | 2 | 0 |
| `PRAKZ` | Premium Indicator | PRAKZ | — | NUMC | 4 | 0 |
| `OTYPE` | Object Type | OTYPE | T778O | CHAR | 2 | 0 |
| `PLANS` | Position | PLANS | — | NUMC | 8 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `MEINH` | Unit of Measure for Display | MEINH | T006 | UNIT | 3 | 0 |
| `TCURR` | Transaction Currency | TWAER | TCURC | CUKY | 5 | 0 |
| `PRICE` | Price in Transaction Currency | CATSPRICE | — | CURR | 11 | 2 |
| `ARBID` | Object ID | OBJEKTID | — | NUMC | 8 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `AUTYP` | Order category | AUFTYP | — | NUMC | 2 | 0 |
| `HRCOSTASG` | Cost Accounting Variants | CATSHRCO | — | CHAR | 1 | 0 |
| `HRKOSTL` | Cost Center | CATSHRKOSTL | — | CHAR | 10 | 0 |
| `HRLSTAR` | Activity Type | CATSHRLSTAR | — | CHAR | 6 | 0 |
| `HRFUND` | Master Fund | CATSHRFUND | — | CHAR | 10 | 0 |
| `HRFUNC_AREA` | Master Functional Area | CATSHRFUNC_AREA | — | CHAR | 16 | 0 |
| `HRGRANT_NBR` | Master Grant | CATSHRGRANT_NBR | — | CHAR | 20 | 0 |
| `BEMOT` | Accounting Indicator | BEMOT | — | CHAR | 2 | 0 |
| `UNIT` | Unit of Measurement | MSEHI | — | UNIT | 3 | 0 |
| `STATKEYFIG` | Statistical key figure | STAGR | — | CHAR | 6 | 0 |
| `TASKTYPE` | Task Type | CATSTASKTYPE | — | CHAR | 4 | 0 |
| `TASKLEVEL` | Task Level | CATSTASKLEVEL | — | CHAR | 8 | 0 |
| `TASKCOMPONENT` | Task component | CATSTASKCOMPONENT | — | CHAR | 8 | 0 |
| `BUKRS` | Company Code | BUKRS | — | CHAR | 4 | 0 |
| `CPR_GUID` | Project GUID | CATS_CPR_GUID | — | CHAR | 32 | 0 |
| `CPR_EXTID` | External Project ID | CATS_CPR_EXTID | — | CHAR | 24 | 0 |
| `CPR_OBJGUID` | Object ID | CATS_CPR_OBJGUID | — | CHAR | 32 | 0 |
| `CPR_OBJGEXTID` | External ID of Project Subobject | CATS_CPR_OBJGEXTID | — | CHAR | 24 | 0 |
| `CPR_OBJTYPE` | cProjects Object Type | CATS_CPR_OBJTYPE | — | CHAR | 3 | 0 |
| `HRBUDGET_PD` | Master Budget Period | CATSHR_BUDGET_PERIOD | — | CHAR | 10 | 0 |
| `ERSDA` | Created on | CATS_ERSDA | — | DATS | 8 | 0 |
| `ERSTM` | Time of Entry | CATS_CPUTM | — | TIMS | 6 | 0 |
| `ERNAM` | User Who Created Data Record | CATS_ERNAM | — | CHAR | 12 | 0 |
| `LAEDA` | Date of Last Change | CATS_LAEDA | — | DATS | 8 | 0 |
| `LAETM` | Time of Last Change | CATS_LAETM | — | TIMS | 6 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `APNAM` | Name of person who approved data | CATSAPNAM | — | CHAR | 12 | 0 |
| `APDAT` | Date of Approval | CATSAPDAT | — | DATS | 8 | 0 |
| `WORKITEMID` | Work item ID | SWW_WIID | — | NUMC | 12 | 0 |
| `LOGSYS` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `STATUS` | Processing status | CATSSTATUS | — | CHAR | 2 | 0 |
| `REFCOUNTER` | Reference Counter for Record to be Changed | CATSREFCOU | — | CHAR | 12 | 0 |
| `REASON` | Reason for rejection | CATSREASON | — | CHAR | 4 | 0 |
| `BELNR` | Document Number | CATSBELNR | — | CHAR | 10 | 0 |
| `EXTSYSTEM` | Logical system of source document | HR_AWSYS | — | CHAR | 10 | 0 |
| `EXTAPPLICATION` | External Application | HR_AWTYP | — | CHAR | 5 | 0 |
| `EXTDOCUMENTNO` | Document number | HR_AWKEY | — | CHAR | 20 | 0 |
| `TASKCOUNTER` | CATS: Task Counter | CATSTASKCOUNTER | — | CHAR | 10 | 0 |
| `CATSHOURS` | Hours | CATSHOURS | — | QUAN | 4 | 2 |
| `BEGUZ` | Start time | CATSBEGUZ | — | TIMS | 6 | 0 |
| `ENDUZ` | End time | CATSENDUZ | — | TIMS | 6 | 0 |
| `VTKEN` | Previous Day Indicator | VTKEN | — | CHAR | 1 | 0 |
| `ALLDF` | Record is for Full Day | ALLDF | — | CHAR | 1 | 0 |
| `OFMNW` | Remaining work | REMNW | — | QUAN | 7 | 1 |
| `PEDD` | Forecast finish date of operation from confirmation | CO_PEDD | — | DATS | 8 | 0 |
| `AUERU` | Partial/Final Confirmation | AUERU_VS | — | CHAR | 1 | 0 |
| `LTXA1` | Short Text | CATSSHORTT | — | CHAR | 40 | 0 |
| `LONGTEXT` | Long Text | CATSLONGTE | — | CHAR | 1 | 0 |
| `ERUZU` | Indicator: Partial confirmation | ERUZU | — | CHAR | 1 | 0 |
| `CATSAMOUNT` | CATS Amount | CATSAMOUNT | — | CURR | 13 | 2 |
| `CATSQUANTITY` | Time Sheet: Number (Unit of Measure) | CATSNUMBER | — | QUAN | 15 | 3 |
| `ZCPR_GUID` | cProjects: Projekt-GUID | ZCPR_GUID | — | CHAR | 32 | 0 |
| `ZCPR_EXTID` | cProjects: Project Number | ZCPR_EXTID | — | CHAR | 24 | 0 |
| `ZCPR_OBJGUID` | cProjects: Object GUID | ZCPR_OBJGUID | — | CHAR | 32 | 0 |
| `ZCPR_OBJGEXTID` | cProjects: Object Name | ZCPR_OBJGEXTID | — | CHAR | 24 | 0 |
| `ZCPR_OBJTYPE` | cProjects: Object Type | ZCPR_OBJTYPE | — | CHAR | 3 | 0 |
| `YYRPM_REL_TYPE` | Relation Type | Y23_RPM_REL_TYPE | — | CHAR | 3 | 0 |
| `YYRPM_PROJ_GUID` | Project GUID (xRPM) | Y23_RPM_PROJ_GUID | — | CHAR | 32 | 0 |
| `YYRPM_PROJ_ID` | Project ID (ext.) | Y23_RPM_PROJ_ID | — | CHAR | 24 | 0 |
| `YYRPM_RES_GUID` | Resource GUID (xRPM) | Y23_RPM_RES_GUID | — | CHAR | 32 | 0 |
| `YYRPM_RES_ID` | Resource ID (ext.) | Y23_RPM_RES_ID | — | CHAR | 24 | 0 |
| `YYRPM_ROLE_GUID` | Role GUID (xRPM) | Y23_RPM_ROLE_GUID | — | CHAR | 32 | 0 |
| `YYRPM_ROLE_ID` | Role ID (ext.) | Y23_RPM_ROLE_ID | — | CHAR | 24 | 0 |
| `YYRPM_TASK_GUID` | Task GUID (xRPM) | Y23_RPM_TASK_GUID | — | CHAR | 32 | 0 |
| `YYRPM_TASK_ID` | Task ID | Y23_RPM_TASK_ID | — | CHAR | 24 | 0 |
| `Z_PRS_OFFSHORE` | Professional Services: Delivery Type | Z_PRS_OFFSHORE | — | CHAR | 1 | 0 |
| `Z_PRS_BILL_FLAG` | Professional Services: Billable/Non-Billable | Z_PRS_BILLABLE_FLAG | — | CHAR | 1 | 0 |
| `Z_PRS_COUNTRY` | Country Key | LAND1 | — | CHAR | 3 | 0 |
| `Z_PRS_CHARGELEVL` | Professional Services: Charge Level | Z_PRS_CHARGELEVEL | — | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `WAERS`, `TCURR` |
| `CSLA` | `LSTAR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T006` | `MEINH` |
| `T555R` | `VERSL` |
| `T778O` | `OTYPE` |
| `TKA01` | `KOKRS` |
