# T8JV — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `VNAME` | Joint Venture | JV_NAME | — | CHAR | 6 | 0 |
| `PAYTERMS` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `BMETHOD` | Billing Method | JV_BMETHOD | T8J0C | CHAR | 4 | 0 |
| `VTYPE` | Venture Type | JV_VTYPE | — | CHAR | 1 | 0 |
| `OPERATOR` | Operator for Non-Operated Venture | JV_OPERAT | KNA1 | CHAR | 10 | 0 |
| `TAXCODE` | Tax on sales/purchases code | MWSKZ | T007A | CHAR | 2 | 0 |
| `VCLASS` | Venture class | JV_VCLASS | T8JT | CHAR | 2 | 0 |
| `ITD` | Inception to Date | JV_ITD | — | CHAR | 1 | 0 |
| `CRUSER` | User who Created | JV_CRUSER | — | CHAR | 12 | 0 |
| `CRTIME` | Time Created | JV_CRTIME | — | CHAR | 8 | 0 |
| `CRDATE` | Date Created | JV_CRDATE | — | DATS | 8 | 0 |
| `CHUSER` | User who Last Changed | JV_CHUSER | — | CHAR | 12 | 0 |
| `CHTIME` | Time Last Changed | JV_CHTIME | — | CHAR | 8 | 0 |
| `CHDATE` | Date Last Changed | JV_CHDATE | — | DATS | 8 | 0 |
| `BFORMAT` | JV Billing Format | JV_BFORM | T8J0R | CHAR | 4 | 0 |
| `JOA` | Joint Operating Agreement | JV_JOA | T8JU | CHAR | 6 | 0 |
| `VACTIVE` | Block Joint Venture for Cutback and Billing | JV_PROCESS | — | CHAR | 1 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `OUTPAYTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `OUTTAXCODE` | Tax on sales/purchases code | MWSKZ | T007A | CHAR | 2 | 0 |
| `TXJCD2` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `NBFORMAT` | Joint Venture Non-billing Form | JV_NBFORM | T8J3A | CHAR | 4 | 0 |
| `BFREQ` | JV Billing Frequency | JV_BFRQ | — | NUMC | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T007A` | `TAXCODE`, `OUTTAXCODE` |
| `TTXJ` | `TXJCD`, `TXJCD2` |
| `KNA1` | `OPERATOR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J0C` | `BMETHOD` |
| `T8J0R` | `BFORMAT` |
| `T8J3A` | `NBFORMAT` |
| `T8JT` | `VCLASS` |
| `T8JU` | `JOA` |
