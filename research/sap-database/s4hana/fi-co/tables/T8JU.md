# T8JU — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JU.

- **字段总数**: 33
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `JOA` | Joint Operating Agreement | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `JOA` | Joint Operating Agreement | CHAR | 6 | 0 | — | JV_JOA |
|  | `CONTRACT` | JV Contract Number | CHAR | 24 | 0 | — | JV_CONTRAC |
|  | `PAYSET` | Set of Accounts to Which Payroll Burden Clearing Applies | CHAR | 24 | 0 | — | JV_PAYSET |
|  | `DFPAY` | % Drilling Payroll Burden in U.S. | DEC | 5 | 2 | — | JV_DFPAY |
|  | `NDPAY` | Non-Drilling % to Apply for U.S. Payroll Burden Clearing | DEC | 5 | 2 | — | JV_NDPAY |
|  | `XSETCON` | Set of Accounts to Exclude from Construction Overhead Calc. | CHAR | 24 | 0 | — | JV_XSETCON |
|  | `XSETCAT` | Set of Accounts to Exclude from Catastrophe Overhead Calc. | CHAR | 24 | 0 | — | JV_XSETCAT |
|  | `CONRULE` | Construction Overhead Rule | CHAR | 6 | 0 | T8J8B | JV_CONRULE |
|  | `CATRULE` | Catastrophe Overhead Rule | CHAR | 6 | 0 | T8J8B | JV_CATRULE |
|  | `PER1` | Percent 1 (% Producing U.S., % Regular Canada)  (JVA) | DEC | 5 | 2 | — | JV_PER1 |
|  | `XPER1` | Exclusion Set of Accounts - Percent 1 (JVA) | CHAR | 24 | 0 | — | JV_XPER1 |
|  | `PER2` | Percent 2 (% Development U.S., % Special Canada)  (JVA) | DEC | 5 | 2 | — | JV_PER2 |
|  | `XPER2` | Exclusion Set of Accounts - Percent 2 (JVA) | CHAR | 24 | 0 | — | JV_XPER2 |
|  | `EXPRULE` | Exploration Overhead Rule | CHAR | 6 | 0 | T8J8B | JV_EXPRULE |
|  | `DRLRULE` | Drilling Overhead Rule | CHAR | 6 | 0 | T8J8B | JV_DRLRULE |
|  | `XSETCAP` | Set of Accounts to Exclude from Capital Overhead Calc. | CHAR | 24 | 0 | — | JV_XSETCAP |
|  | `OFFCC` | Overhead Offset Cost Centre - JV | CHAR | 10 | 0 | CSKS | JV_OFFCC |
|  | `JOAPRTH` | Perform Producing Well Threshold Calculation at JOA Level | CHAR | 1 | 0 | — | JV_JOAPRTH |
|  | `RECDOC` | Recurring Document Number - JV overheads | CHAR | 10 | 0 | — | JV_RECDOC |
|  | `FLATRATE` | Flat Rate - JV overheads | CURR | 13 | 2 | — | JV_FLATRAT |
|  | `ESCAL` | Escalatable | CHAR | 1 | 0 | — | JV_ESCAL |
|  | `ACLASS` | Joint Operating Agreement Class | CHAR | 2 | 0 | T8J9F | JV_ACLASS |
|  | `CRUSER` | User who Created | CHAR | 12 | 0 | — | JV_CRUSER |
|  | `CRTIME` | Time Created | CHAR | 8 | 0 | — | JV_CRTIME |
|  | `CRDATE` | Date Created | DATS | 8 | 0 | — | JV_CRDATE |
|  | `CHUSER` | User who Last Changed | CHAR | 12 | 0 | — | JV_CHUSER |
|  | `CHTIME` | Time Last Changed | CHAR | 8 | 0 | — | JV_CHTIME |
|  | `CHDATE` | Date Last Changed | DATS | 8 | 0 | — | JV_CHDATE |
|  | `NONCOMP` | Non-compulsory benefits rate for payroll burden clearing | DEC | 5 | 2 | — | JV_NONCOMP |
|  | `DRILLP` | Calculate Drilling Days using prior period. | CHAR | 1 | 0 | — | JV_DRILLP |
|  | `ALLWBS` | Calculate all WBS elements for overhead | CHAR | 1 | 0 | — | JV_ALLWBS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T8J8B` | `CONRULE`, `CATRULE`, `EXPRULE`, `DRLRULE` |
| `CSKS` | `OFFCC` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J9F` | `ACLASS` |
