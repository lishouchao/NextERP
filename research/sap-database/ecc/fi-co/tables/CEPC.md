# CEPC — SAP ECC 表结构

- **字段总数**: 48
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `ERSDA` | Created on | ERFDT | — | DATS | 8 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `MERKMAL` | Field name of CO-PA characteristic | FDMERKMAL | — | CHAR | 30 | 0 |
| `ABTEI` | Department | ABTEIL | — | CHAR | 12 | 0 |
| `VERAK` | Person Responsible for Profit Center | VERAPC | — | CHAR | 20 | 0 |
| `VERAK_USER` | User Responsible for the Profit Center | VERAPC_USER | USR02 | CHAR | 12 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `NPRCTR` | Successor profit center | NPRCTR | — | CHAR | 10 | 0 |
| `LAND1` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `ANRED` | Title | ANRED | — | CHAR | 15 | 0 |
| `NAME1` | Name 1 | NAME1_GP | — | CHAR | 35 | 0 |
| `NAME2` | Name 2 | NAME2_GP | — | CHAR | 35 | 0 |
| `NAME3` | Name 3 | NAME3_GP | — | CHAR | 35 | 0 |
| `NAME4` | Name 4 | NAME4_GP | — | CHAR | 35 | 0 |
| `ORT01` | City | ORT01_GP | — | CHAR | 35 | 0 |
| `ORT02` | District | ORT02_GP | — | CHAR | 35 | 0 |
| `STRAS` | House number and street | STRAS_GP | — | CHAR | 35 | 0 |
| `PFACH` | PO Box | PFACH | — | CHAR | 10 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `PSTL2` | P.O. Box Postal Code | PSTL2 | — | CHAR | 10 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `TELBX` | Telebox number | TELBX | — | CHAR | 15 | 0 |
| `TELF1` | First telephone number | TELF1 | — | CHAR | 16 | 0 |
| `TELF2` | Second telephone number | TELF2 | — | CHAR | 16 | 0 |
| `TELFX` | Fax Number | TELFX | — | CHAR | 31 | 0 |
| `TELTX` | Teletex number | TELTX | — | CHAR | 30 | 0 |
| `TELX1` | Telex number | TELX1 | — | CHAR | 30 | 0 |
| `DATLT` | Data communication line no. | DATLT | — | CHAR | 14 | 0 |
| `DRNAM` | Printer name for profit center | PCDNAM | — | CHAR | 4 | 0 |
| `KHINR` | Profit center area | PHINR | — | CHAR | 12 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |
| `ETYPE` | Equity type | JV_ETYPE | T8JE | CHAR | 3 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `KALSM` | Procedure (Pricing, Output Control, Acct. Det., Costing,...) | KALSM_D | T683 | CHAR | 6 | 0 |
| `LOGSYSTEM` | Logical System | LOGSYSTEM | TBDLS | CHAR | 10 | 0 |
| `LOCK_IND` | Lock indicator | LOCK_IND | — | CHAR | 1 | 0 |
| `PCA_TEMPLATE` | Template for Formula Planning in Profit Centers | PCA_TEMPLATE | COTPL | CHAR | 10 | 0 |
| `SEGMENT` | Segment for Segmental Reporting | FB_SEGMENT | FAGL_SEGM | CHAR | 10 | 0 |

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
