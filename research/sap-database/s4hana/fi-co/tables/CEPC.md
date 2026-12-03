# CEPC — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CEPC.

- **字段总数**: 49
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PRCTR` | Profit Center | CHAR | 10 |
| 3 | `DATBI` | Valid To Date | DATS | 8 |
| 4 | `KOKRS` | Controlling Area | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `ERSDA` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `MERKMAL` | Field name of CO-PA characteristic | CHAR | 30 | 0 | — | FDMERKMAL |
|  | `ABTEI` | Department | CHAR | 12 | 0 | — | ABTEIL |
|  | `VERAK` | Person Responsible for Profit Center | CHAR | 20 | 0 | — | VERAPC |
|  | `VERAK_USER` | User Responsible for the Profit Center | CHAR | 12 | 0 | USR02 | VERAPC_USER |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `NPRCTR` | Successor profit center | CHAR | 10 | 0 | — | NPRCTR |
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
|  | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `TELBX` | Telebox number | CHAR | 15 | 0 | — | TELBX |
|  | `TELF1` | First telephone number | CHAR | 16 | 0 | — | TELF1 |
|  | `TELF2` | Second telephone number | CHAR | 16 | 0 | — | TELF2 |
|  | `TELFX` | Fax Number | CHAR | 31 | 0 | — | TELFX |
|  | `TELTX` | Teletex number | CHAR | 30 | 0 | — | TELTX |
|  | `TELX1` | Telex number | CHAR | 30 | 0 | — | TELX1 |
|  | `DATLT` | Data communication line no. | CHAR | 14 | 0 | — | DATLT |
|  | `DRNAM` | Printer name for profit center | CHAR | 4 | 0 | — | PCDNAM |
|  | `KHINR` | Profit center area | CHAR | 12 | 0 | — | PHINR |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `ETYPE` | Equity type | CHAR | 3 | 0 | T8JE | JV_ETYPE |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `REGIO` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |
|  | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KALSM` | Procedure (Pricing, Output Control, Acct. Det., Costing,...) | CHAR | 6 | 0 | T683 | KALSM_D |
|  | `LOGSYSTEM` | Logical System | CHAR | 10 | 0 | TBDLS | LOGSYSTEM |
|  | `LOCK_IND` | Lock indicator | CHAR | 1 | 0 | — | LOCK_IND |
|  | `PCA_TEMPLATE` | Template for Formula Planning in Profit Centers | CHAR | 10 | 0 | COTPL | PCA_TEMPLATE |
|  | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_SEGMENT |
|  | `EEW_CEPC_PS_DUMMY` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPL` | `PCA_TEMPLATE` |
| `FAGL_SEGM` | `SEGMENT` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T002` | `SPRAS` |
| `T005` | `LAND1` |
| `T005S` | `REGIO` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T683` | `KALSM` |
| `T8JE` | `ETYPE` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TBDLS` | `LOGSYSTEM` |
| `TCURC` | `WAERS` |
| `TKA01` | `KOKRS` |
| `TTXJ` | `TXJCD` |
| `USR02` | `VERAK_USER` |
