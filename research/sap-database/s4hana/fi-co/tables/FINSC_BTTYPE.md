# FINSC_BTTYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_BTTYPE.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BTTYPE` | Business Transaction Category | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BTTYPE` | Business Transaction Category | CHAR | 4 | 0 | — | FINS_BTTYPE |
|  | `XPERIODCONTROL` | Indicator: Business Transaction Relevant for Period Control | CHAR | 1 | 0 | — | FINS_XPERIODCONTROL |
|  | `XMULTIPLECUSTOMER` | Indicator: Multiple Customer BTTYPEs is possible | CHAR | 1 | 0 | — | FINS_XMULTIPLECUSTOMER |
|  | `XSETDOCUMENTTYPE` | Indicator: Document Type could be set in Customer BTTYPE | CHAR | 1 | 0 | — | FINS_XSETDOCUMENTTYPE |
|  | `XPERIODBYLEDGER` | Indicator : Period Control by Ledger | CHAR | 1 | 0 | — | FINS_XPERIODBYLEDGER |
|  | `XPERIODBYLEADINGLEDGER` | Indicator: Check Period by Leading/Given Ledger | CHAR | 1 | 0 | — | FINS_XPERIODBYLEADINGLEDGER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
