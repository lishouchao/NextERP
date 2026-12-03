# T8JG — SAP S/4HANA 表结构

> SAP table T8JG has 5 primary key fields: MANDT,BUKRS,VNAME,ETYPE,FDATE.

- **字段总数**: 10
- **主键字段**: 5
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `VNAME` | Joint venture | CHAR | 6 |
| 4 | `ETYPE` | Equity type | CHAR | 3 |
| 5 | `FDATE` | Valid from date (inverted: 99999999 - YYYYMMDD) | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
| 🔑 | `ETYPE` | Equity type | CHAR | 3 | 0 | T8JE | JV_ETYPE |
| 🔑 | `FDATE` | Valid from date (inverted: 99999999 - YYYYMMDD) | NUMC | 8 | 0 | — | FDATE |
|  | `EGRUP` | Equity group | CHAR | 3 | 0 | T8JF | JV_EGROUP |
|  | `EGROUPACT` | Equity Group Active Status | CHAR | 1 | 0 | — | JV_EGPACT |
|  | `BCURR` | JV Default Billing Currency | CHAR | 2 | 0 | — | JV_BCURR |
|  | `FUNDGROUP` | JV Funding group | CHAR | 6 | 0 | T8JM | JV_FUNDGP |
|  | `IC_GROUP` | JV Interest Calculation Group ID | CHAR | 10 | 0 | JVA_INTC_GRP | JV_INTCALC_GROUP_ID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `JVA_INTC_GRP` | `IC_GROUP` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8JE` | `ETYPE` |
| `T8JF` | `EGRUP` |
| `T8JM` | `FUNDGROUP` |
| `T8JV` | `VNAME` |
