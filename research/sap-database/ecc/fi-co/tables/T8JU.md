# T8JU — SAP ECC 表结构

- **字段总数**: 33
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `JOA` | Joint Operating Agreement | JV_JOA | — | CHAR | 6 | 0 |
| `CONTRACT` | JV Contract Number | JV_CONTRAC | — | CHAR | 24 | 0 |
| `PAYSET` | Set of Accounts to Which Payroll Burden Clearing Applies | JV_PAYSET | — | CHAR | 24 | 0 |
| `DFPAY` | % Drilling Payroll Burden in U.S. | JV_DFPAY | — | DEC | 5 | 2 |
| `NDPAY` | Non-Drilling % to Apply for U.S. Payroll Burden Clearing | JV_NDPAY | — | DEC | 5 | 2 |
| `XSETCON` | Set of Accounts to Exclude from Construction Overhead Calc. | JV_XSETCON | — | CHAR | 24 | 0 |
| `XSETCAT` | Set of Accounts to Exclude from Catastrophe Overhead Calc. | JV_XSETCAT | — | CHAR | 24 | 0 |
| `CONRULE` | Construction Overhead Rule | JV_CONRULE | T8J8B | CHAR | 6 | 0 |
| `CATRULE` | Catastrophe Overhead Rule | JV_CATRULE | T8J8B | CHAR | 6 | 0 |
| `PER1` | Percent 1 (% Producing U.S., % Regular Canada) (JVA) | JV_PER1 | — | DEC | 5 | 2 |
| `XPER1` | Exclusion Set of Accounts - Percent 1 (JVA) | JV_XPER1 | — | CHAR | 24 | 0 |
| `PER2` | Percent 2 (% Development U.S., % Special Canada) (JVA) | JV_PER2 | — | DEC | 5 | 2 |
| `XPER2` | Exclusion Set of Accounts - Percent 2 (JVA) | JV_XPER2 | — | CHAR | 24 | 0 |
| `EXPRULE` | Exploration Overhead Rule | JV_EXPRULE | T8J8B | CHAR | 6 | 0 |
| `DRLRULE` | Drilling Overhead Rule | JV_DRLRULE | T8J8B | CHAR | 6 | 0 |
| `XSETCAP` | Set of Accounts to Exclude from Capital Overhead Calc. | JV_XSETCAP | — | CHAR | 24 | 0 |
| `OFFCC` | Overhead Offset Cost Centre - JV | JV_OFFCC | CSKS | CHAR | 10 | 0 |
| `JOAPRTH` | Perform Producing Well Threshold Calculation at JOA Level | JV_JOAPRTH | — | CHAR | 1 | 0 |
| `RECDOC` | Recurring Document Number - JV overheads | JV_RECDOC | — | CHAR | 10 | 0 |
| `FLATRATE` | Flat Rate - JV overheads | JV_FLATRAT | — | CURR | 13 | 2 |
| `ESCAL` | Escalatable | JV_ESCAL | — | CHAR | 1 | 0 |
| `ACLASS` | Joint operating agreement class | JV_ACLASS | T8J9F | CHAR | 2 | 0 |
| `CRUSER` | User who Created | JV_CRUSER | — | CHAR | 12 | 0 |
| `CRTIME` | Time Created | JV_CRTIME | — | CHAR | 8 | 0 |
| `CRDATE` | Date Created | JV_CRDATE | — | DATS | 8 | 0 |
| `CHUSER` | User who Last Changed | JV_CHUSER | — | CHAR | 12 | 0 |
| `CHTIME` | Time Last Changed | JV_CHTIME | — | CHAR | 8 | 0 |
| `CHDATE` | Date Last Changed | JV_CHDATE | — | DATS | 8 | 0 |
| `NONCOMP` | Non-compulsory benefits rate for payroll burden clearing | JV_NONCOMP | — | DEC | 5 | 2 |
| `DRILLP` | Calculate Drilling Days using prior period. | JV_DRILLP | — | CHAR | 1 | 0 |
| `ALLWBS` | Calculate all WBS elements for overhead | JV_ALLWBS | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T8J8B` | `CONRULE`, `CATRULE`, `EXPRULE`, `DRLRULE` |
| `CSKS` | `OFFCC` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J9F` | `ACLASS` |
