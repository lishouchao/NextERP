# FINSC_CUSTBTTYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_CUSTBTTYPE.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CBTTYPE` | Business Transaction Type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `CBTTYPE` | Business Transaction Type | CHAR | 4 | 0 | — | FINS_CUSTBTTYPE |
|  | `BTTYPE` | Business Transaction Category | CHAR | 4 | 0 | FINSC_BTTYPE | FINS_BTTYPE |
|  | `XPERIODCONTROL` | Indicator: Business Transaction Relevant for Period Control | CHAR | 1 | 0 | — | FINS_XPERIODCONTROL |
|  | `XREPRESENTATIVE` | Indicator: Representative Business Transaction Type | CHAR | 1 | 0 | — | FINS_XREPRESENTATIVE_BTTYPE |
|  | `CLOSINGSTEP` | Closing step | NUMC | 3 | 0 | FINSC_CLSNGSTEP | FINS_CLOSINGSTEP |
|  | `BLART` | Document Type | CHAR | 2 | 0 | T003 | BLART |
|  | `XPERIODBYLEDGER` | Indicator : Period Control by Ledger | CHAR | 1 | 0 | — | FINS_XPERIODBYLEDGER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FINSC_BTTYPE` | `BTTYPE` |
| `FINSC_CLSNGSTEP` | `CLOSINGSTEP` |
| `T000` | `MANDT` |
| `T003` | `BLART` |
