# CSKS — SAP ECC 表结构

- **字段总数**: 27
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `KOSTL` | Cost Center | KOSTL | — | CHAR | 10 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `BKZKP` | Lock Indicator for Actual Primary Postings | BKZKP | — | CHAR | 1 | 0 |
| `PKZKP` | Lock Indicator for Plan Primary Costs | PKZKP | — | CHAR | 1 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `KOSAR` | Cost Center Category | KOSAR | TKA05 | CHAR | 1 | 0 |
| `VERAK` | Person Responsible | VERAK | — | CHAR | 20 | 0 |
| `VERAK_USER` | User Responsible | VERAK_USER | USR02 | CHAR | 12 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `KALSM` | Costing Sheet | AUFKALSM | T683 | CHAR | 6 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `LOGSYSTEM` | Logical System | LOGSYSTEM | TBDLS | CHAR | 10 | 0 |
| `ERSDA` | Created on | ERFDT | — | DATS | 8 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `BKZKS` | Lock Indicator for Actual Secondary Costs | BKZKS | — | CHAR | 1 | 0 |
| `BKZER` | Lock Indicator for Actual Revenue Postings | BKZER | — | CHAR | 1 | 0 |
| `BKZOB` | Lock Indicator for Commitment Update | BKZOB | — | CHAR | 1 | 0 |
| `PKZKS` | Lock Indicator for Plan Secondary Costs | PKZKS | — | CHAR | 1 | 0 |
| `PKZER` | Lock Indicator for Planning Revenues | PKZER | — | CHAR | 1 | 0 |
| `VMETH` | Indicator for Allowed Allocation Methods | VMETH | — | CHAR | 2 | 0 |
| `MGEFL` | Indicator for Recording Consumption Quantities | MGEFL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T683` | `KALSM` |
| `TBDLS` | `LOGSYSTEM` |
| `TCURC` | `WAERS` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TKA05` | `KOSAR` |
| `TTXJ` | `TXJCD` |
| `USR02` | `VERAK_USER` |
