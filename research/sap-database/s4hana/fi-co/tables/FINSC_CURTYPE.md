# FINSC_CURTYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_CURTYPE.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CURTYPE` | Currency Type | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `CURTYPE` | Currency Type | CHAR | 2 | 0 | — | FINS_CURTYPE |
|  | `VALUTYP` | Valuation View (for Transfer Prices) | NUMC | 1 | 0 | — | FINS_VALUTYP_WO_COGM |
|  | `VALUSUBTYP` | Subtype of Valuation View (for Transfer Prices) | CHAR | 2 | 0 | FINSC_VALUSUBTYP | FINS_VALUSUBTYP |
|  | `LEGAL_CURTYPE` | Plain Currency Type (Without Valuation Aspects) | CHAR | 2 | 0 | — | FINS_PLAIN_CURTYPE |
|  | `EXT_CURTYPE` | External Currency Type and Valuation View | CHAR | 2 | 0 | — | FINS_EXT_CURTYPE |
|  | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 | 0 | — | FINS_LEDGER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FINSC_VALUSUBTYP` | `VALUSUBTYP` |
| `T000` | `MANDT` |
