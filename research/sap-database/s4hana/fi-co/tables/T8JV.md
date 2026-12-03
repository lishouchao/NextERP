# T8JV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JV.

- **字段总数**: 39
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `VNAME` | Joint venture | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `VNAME` | Joint venture | CHAR | 6 | 0 | — | JV_NAME |
|  | `PAYTERMS` | Terms of payment key | CHAR | 4 | 0 | — | DZTERM |
|  | `BMETHOD` | Billing Method | CHAR | 4 | 0 | T8J0C | JV_BMETHOD |
|  | `VTYPE` | Venture Type | CHAR | 1 | 0 | — | JV_VTYPE |
|  | `OPERATOR` | Operator for Non-Operated Venture | CHAR | 10 | 0 | KNA1 | JV_OPERAT |
|  | `TAXCODE` | Tax on sales/purchases code | CHAR | 2 | 0 | T007A | MWSKZ |
|  | `VCLASS` | Venture Class | CHAR | 2 | 0 | T8JT | JV_VCLASS |
|  | `ITD` | Inception to Date | CHAR | 1 | 0 | — | JV_ITD |
|  | `CRUSER` | User who Created | CHAR | 12 | 0 | — | JV_CRUSER |
|  | `CRTIME` | Time Created | CHAR | 8 | 0 | — | JV_CRTIME |
|  | `CRDATE` | Date Created | DATS | 8 | 0 | — | JV_CRDATE |
|  | `CHUSER` | User who Last Changed | CHAR | 12 | 0 | — | JV_CHUSER |
|  | `CHTIME` | Time Last Changed | CHAR | 8 | 0 | — | JV_CHTIME |
|  | `CHDATE` | Date Last Changed | DATS | 8 | 0 | — | JV_CHDATE |
|  | `BFORMAT` | JV Billing Format | CHAR | 4 | 0 | T8J0R | JV_BFORM |
|  | `JOA` | Joint Operating Agreement | CHAR | 6 | 0 | T8JU | JV_JOA |
|  | `VACTIVE` | Block Joint Venture for Cutback and Billing | CHAR | 1 | 0 | — | JV_PROCESS |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `OUTPAYTERM` | Terms of payment key | CHAR | 4 | 0 | — | DZTERM |
|  | `OUTTAXCODE` | Tax on sales/purchases code | CHAR | 2 | 0 | T007A | MWSKZ |
|  | `TXJCD2` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `NBFORMAT` | Joint Venture Non-operated Billing Form | CHAR | 4 | 0 | T8J3A | JV_NBFORM |
|  | `BFREQ` | JV Billing Frequency | NUMC | 1 | 0 | — | JV_BFRQ |
|  | `OVRDF` | % Drilling Payroll Burden in U.S. | DEC | 5 | 2 | — | JV_DFPAY |
|  | `OVRND` | Non-Drilling % to Apply for U.S. Payroll Burden Clearing | DEC | 5 | 2 | — | JV_NDPAY |
|  | `PCOCOSTC` | Cost Centre for posting PCO expense | CHAR | 10 | 0 | CSKS | JV_PCOCC |
|  | `PCOPROJK` | Parent Company Overhead Expense WBS Element | NUMC | 8 | 0 | PRPS | JV_PCOWBS |
|  | `PCOORDNR` | Parent Company Overhead Expense Order | CHAR | 12 | 0 | AUFK | JV_PCOORD |
|  | `KOSTL` | Substitute Cost Centre | CHAR | 10 | 0 | CSKS | JV_VKOSTL |
|  | `FUNDGROUP` | JV Funding group | CHAR | 6 | 0 | T8JM | JV_FUNDGP |
|  | `CHECKFC` | Check Funding Currencies | CHAR | 1 | 0 | — | JV_CHECKFC |
|  | `PROPERTY` | JV Property ID | CHAR | 24 | 0 | — | JV_PROPERT |
|  | `BILLTHRES` | Billing threshold (debit) | CURR | 13 | 2 | — | JV_BILL_THRESH |
|  | `BILLTHRESC` | Billing threshold (credit) | CURR | 13 | 2 | — | JV_BILL_THRESH_C |
|  | `BILLTHRESA` | Billing threshold active | CHAR | 1 | 0 | — | JV_BILL_THRESH_ACTIVE |
|  | `PSCHEM` | Payment term schema | CHAR | 4 | 0 | T8JPTS | JV_PSCHEM |
|  | `IC_GROUP` | JV Interest Calculation Group ID | CHAR | 10 | 0 | JVA_INTC_GRP | JV_INTCALC_GROUP_ID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKS` | `PCOCOSTC`, `KOSTL` |
| `T007A` | `TAXCODE`, `OUTTAXCODE` |
| `TTXJ` | `TXJCD`, `TXJCD2` |
| `AUFK` | `PCOORDNR` |
| `JVA_INTC_GRP` | `IC_GROUP` |
| `KNA1` | `OPERATOR` |
| `PRPS` | `PCOPROJK` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J0C` | `BMETHOD` |
| `T8J0R` | `BFORMAT` |
| `T8J3A` | `NBFORMAT` |
| `T8JM` | `FUNDGROUP` |
| `T8JPTS` | `PSCHEM` |
| `T8JT` | `VCLASS` |
| `T8JU` | `JOA` |
