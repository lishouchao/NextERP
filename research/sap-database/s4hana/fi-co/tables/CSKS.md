# CSKS — SAP S/4HANA 表结构

> SAP table CSKS has 4 primary key fields: MANDT,KOKRS,KOSTL,DATBI.

- **字段总数**: 84
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `KOSTL` | Cost Center | CHAR | 10 |
| 4 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `KOSTL` | Cost Center | CHAR | 10 | 0 | — | KOSTL |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `BKZKP` | Lock Indicator for Actual Primary Postings | CHAR | 1 | 0 | — | BKZKP |
|  | `PKZKP` | Lock Indicator for Plan Primary Costs | CHAR | 1 | 0 | — | PKZKP |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `KOSAR` | Cost Center Category | CHAR | 1 | 0 | TKA05 | KOSAR |
|  | `VERAK` | Person Responsible | CHAR | 20 | 0 | — | VERAK |
|  | `VERAK_USER` | User Responsible | CHAR | 12 | 0 | USR02 | VERAK_USER |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `KALSM` | Costing Sheet | CHAR | 6 | 0 | T683 | AUFKALSM |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `LOGSYSTEM` | Logical System | CHAR | 10 | 0 | TBDLS | LOGSYSTEM |
|  | `ERSDA` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `BKZKS` | Lock Indicator for Actual Secondary Costs | CHAR | 1 | 0 | — | BKZKS |
|  | `BKZER` | Lock Indicator for Actual Revenue Postings | CHAR | 1 | 0 | — | BKZER |
|  | `BKZOB` | Lock Indicator for Commitment Update | CHAR | 1 | 0 | — | BKZOB |
|  | `PKZKS` | Lock Indicator for Plan Secondary Costs | CHAR | 1 | 0 | — | PKZKS |
|  | `PKZER` | Lock Indicator for Planning Revenues | CHAR | 1 | 0 | — | PKZER |
|  | `VMETH` | Indicator for Allowed Allocation Methods | CHAR | 2 | 0 | — | VMETH |
|  | `MGEFL` | Indicator for Recording Consumption Quantities | CHAR | 1 | 0 | — | MGEFL |
|  | `ABTEI` | Department | CHAR | 12 | 0 | — | ABTEI |
|  | `NKOST` | Subsequent Cost Center | CHAR | 10 | 0 | — | NKOST |
|  | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KOSZSCHL` | CO-CCA Overhead Key | CHAR | 6 | 0 | — | KOSZSCHL |
|  | `LAND1` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
|  | `ANRED` | Title | CHAR | 15 | 0 | — | ANRED |
|  | `NAME1` | Name 1 | CHAR | 35 | 0 | — | NAME1_GP |
|  | `NAME2` | Name 2 | CHAR | 35 | 0 | — | NAME2_GP |
|  | `NAME3` | Name 3 | CHAR | 35 | 0 | — | NAME3_GP |
|  | `NAME4` | Name 4 | CHAR | 35 | 0 | — | NAME4_GP |
|  | `ORT01` | City | CHAR | 35 | 0 | — | ORT01_GP |
|  | `ORT02` | District | CHAR | 35 | 0 | — | ORT02_GP |
|  | `STRAS` | Street and House Number | CHAR | 35 | 0 | — | STRAS_GP |
|  | `PFACH` | PO Box | CHAR | 10 | 0 | — | PFACH |
|  | `PSTLZ` | Postal Code | CHAR | 10 | 0 | — | PSTLZ |
|  | `PSTL2` | P.O. Box Postal Code | CHAR | 10 | 0 | — | PSTL2 |
|  | `REGIO` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |
|  | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `TELBX` | Telebox number | CHAR | 15 | 0 | — | TELBX |
|  | `TELF1` | First telephone number | CHAR | 16 | 0 | — | TELF1 |
|  | `TELF2` | Second telephone number | CHAR | 16 | 0 | — | TELF2 |
|  | `TELFX` | Fax Number | CHAR | 31 | 0 | — | TELFX |
|  | `TELTX` | Teletex number | CHAR | 30 | 0 | — | TELTX |
|  | `TELX1` | Telex number | CHAR | 30 | 0 | — | TELX1 |
|  | `DATLT` | Data communication line no. | CHAR | 14 | 0 | — | DATLT |
|  | `DRNAM` | Printer Destination for CCtr Report | CHAR | 4 | 0 | — | KDNAM |
|  | `KHINR` | Standard Hierarchy Area | CHAR | 12 | 0 | — | KHINR |
|  | `CCKEY` | Cost Collector Key | CHAR | 23 | 0 | — | CCKEY |
|  | `KOMPL` | Completion Flag for the Cost Center Master Record | CHAR | 1 | 0 | — | KSKOM |
|  | `STAKZ` | Indicator. Object Is Statistical | CHAR | 1 | 0 | — | STAKZ |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `FUNKT` | Function of Cost Center | CHAR | 3 | 0 | — | FUNKT_DLK |
|  | `AFUNK` | Alternative Function of Cost Center | CHAR | 3 | 0 | — | AFUNK_DLK |
|  | `CPI_TEMPL` | Template for Activity-Independent Formula Planning | CHAR | 10 | 0 | COTPL | CCA_TEMPL_CPI |
|  | `CPD_TEMPL` | Template for Activity-Dependent Formula Planning | CHAR | 10 | 0 | COTPL | CCA_TEMPL_CPD |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `SCI_TEMPL` | Template: Activity-Independent Allocation to Cost Center | CHAR | 10 | 0 | COTPL | CCA_TEMPL_SCI |
|  | `SCD_TEMPL` | Template: Activity-Dependent Allocation to Cost Center | CHAR | 10 | 0 | COTPL | CCA_TEMPL_SCD |
|  | `SKI_TEMPL` | CCA_TEMPL_SKI | CHAR | 10 | 0 | COTPL | CCA_TEMPL_SKI |
|  | `SKD_TEMPL` | Template: Act. Stat. Key Figure - Cost Center/Activity Type | CHAR | 10 | 0 | COTPL | CCA_TEMPL_SKD |
|  | `EEW_CSKS_PS_DUMMY` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |
|  | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `ETYPE` | Equity type | CHAR | 3 | 0 | T8JG | JV_ETYPE |
|  | `JV_OTYPE` | Joint Venture Object Type | CHAR | 4 | 0 | — | JV_OTYPE |
|  | `JV_JIBCL` | JIB/JIBE Class | CHAR | 3 | 0 | T8J6A | JV_JIBCL |
|  | `JV_JIBSA` | JIB/JIBE Subclass A | CHAR | 5 | 0 | T8J6C | JV_JIBSA |
|  | `BUDGET_CARRYING_COST_CTR` | Budget-Carrying Cost Center | CHAR | 10 | 0 | — | FCO_BUDGET_CARRYING_COST_CTR |
|  | `AVC_PROFILE` | Budget Availability Control: Profile | CHAR | 6 | 0 | * | FCO_AVC_PROFILE |
|  | `AVC_ACTIVE` | Budget Availability Control for Cost Centers is Active | CHAR | 1 | 0 | — | FCO_AVC_FOR_COST_CENTER_ACTIVE |
|  | `FUND` | Fund | CHAR | 10 | 0 | * | BP_GEBER |
|  | `GRANT_ID` | Grant | CHAR | 20 | 0 | — | GM_GRANT_NBR |
|  | `FUND_FIX_ASSIGNED` | Indicator for Fund with Fixed Assignment | CHAR | 1 | 0 | — | PSM_FUND_FIX_ASSIGNED |
|  | `GRANT_FIX_ASSIGNED` | Indicator for Grant with Fixed Assignment | CHAR | 1 | 0 | — | PSM_GRANT_FIX_ASSIGNED |
|  | `FUNC_AREA_FIX_ASSIGNED` | Indicator for Functional Area with Fixed Assignment | CHAR | 1 | 0 | — | PSM_FUNC_AREA_FIX_ASSIGNED |
|  | `FERC_IND` | Regulatory indicator | CHAR | 4 | 0 | FERC_C7 | FE_IND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPL` | `CPI_TEMPL`, `CPD_TEMPL`, `SCI_TEMPL`, `SCD_TEMPL`, `SKI_TEMPL`, `SKD_TEMPL` |
| `FERC_C7` | `FERC_IND` |
| `ONR00` | `OBJNR` |
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T002` | `SPRAS` |
| `T005` | `LAND1` |
| `T005S` | `REGIO` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T683` | `KALSM` |
| `T8J6A` | `JV_JIBCL` |
| `T8J6C` | `JV_JIBSA` |
| `T8JG` | `ETYPE` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TBDLS` | `LOGSYSTEM` |
| `TCURC` | `WAERS` |
| `TFKB` | `FUNC_AREA` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TKA05` | `KOSAR` |
| `TTXJ` | `TXJCD` |
| `USR02` | `VERAK_USER` |
