# FINSC_LEDGER — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_LEDGER.

- **字段总数**: 15
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 | 0 | — | FINS_LEDGER |
|  | `LEDGER_TYPE` | Ledger Type | CHAR | 1 | 0 | — | FINS_LEDGER_TYPE |
|  | `EXT_LEDGER_TYPE` | Extension Ledger Type | CHAR | 1 | 0 | — | FINS_EXT_LEDGER_TYPE |
|  | `APPL` | Owner application | CHAR | 2 | 0 | — | GLXAPPL |
|  | `SUBAPPL` | Subapplication | CHAR | 3 | 0 | — | GLXSUBAPPL |
|  | `XLEADING` | Indicator: Leading Ledger | CHAR | 1 | 0 | — | FAGL_FLAG_LEADING |
|  | `CORE` | Underlying Ledger of an Extension Ledger | CHAR | 2 | 0 | — | FINS_CORE_LEDGER |
|  | `VALUTYP` | Valuation View | CHAR | 1 | 0 | — | FINS_VALUTYP_CHAR |
|  | `VALUSUBTYP` | Subtype of Valuation View (for Transfer Prices) | CHAR | 2 | 0 | FINSC_VALUSUBTYP | FINS_VALUSUBTYP |
|  | `MAN_POST_NOT_ALLWD` | Manual Postings Not Allowed To Ledger | CHAR | 1 | 0 | — | FINS_MANUAL_POST_NOT_ALLOWED |
|  | `ACC_PRINCIPLE` | Corporate Accounting Principle | CHAR | 4 | 0 | TACC_PRINCIPLE | ACC_PRINCIPLE_LEDGER |
|  | `FALLBACK_LEDGER` | Fallback Ledger | CHAR | 2 | 0 | — | FINS_FALLBACK_LEDGER |
|  | `TECH_LEDGER` | Technical ledger | CHAR | 2 | 0 | — | FINS_TECHNICAL_LEDGER |
|  | `XCASH_LEDGER` | Cash Ledger Indicator | CHAR | 1 | 0 | — | FAGL_CASH_LEDGER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FINSC_VALUSUBTYP` | `VALUSUBTYP` |
| `TACC_PRINCIPLE` | `ACC_PRINCIPLE` |
