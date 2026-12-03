# SKA1 — SAP S/4HANA 表结构

> SAP table SKA1 has 3 primary key fields: MANDT,KTOPL,SAKNR.

- **字段总数**: 22
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KTOPL` | Chart of Accounts | CHAR | 4 |
| 3 | `SAKNR` | G/L Account Number | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KTOPL` | Chart of Accounts | CHAR | 4 | 0 | T004 | KTOPL |
| 🔑 | `SAKNR` | G/L Account Number | CHAR | 10 | 0 | — | SAKNR |
|  | `XBILK` | Indicator: Account is a balance sheet account? | CHAR | 1 | 0 | — | XBILK |
|  | `SAKAN` | G/L Account Number, Significant Length | CHAR | 10 | 0 | — | SAKAN |
|  | `BILKT` | Group Account Number | CHAR | 10 | 0 | SKA1 | BILKT |
|  | `ERDAT` | Date on which the Record Was Created | DATS | 8 | 0 | — | ERDAT_RF |
|  | `ERNAM` | Name of Person who Created the Object | CHAR | 12 | 0 | — | ERNAM_RF |
|  | `GVTYP` | P&L statement account type | CHAR | 2 | 0 | — | GVTYP |
|  | `KTOKS` | G/L Account Group | CHAR | 4 | 0 | T077S | KTOKS |
|  | `MUSTR` | Number of the Sample Account | CHAR | 10 | 0 | SKM1 | MUSTR |
|  | `VBUND` | Company ID of Trading Partner | CHAR | 6 | 0 | T880 | RASSC |
|  | `XLOEV` | Indicator: Account Marked for Deletion? | CHAR | 1 | 0 | — | XLOEV |
|  | `XSPEA` | Indicator: Account Is Blocked for Creation ? | CHAR | 1 | 0 | — | XSPEA |
|  | `XSPEB` | Indicator: Is Account Blocked for Posting? | CHAR | 1 | 0 | — | XSPEB |
|  | `XSPEP` | Indicator: Account Blocked for Planning ? | CHAR | 1 | 0 | — | XSPEP |
|  | `MCOD1` | Search Term for Using Matchcode | CHAR | 25 | 0 | — | MCODF |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `GLACCOUNT_TYPE` | Type of a General Ledger Account | CHAR | 1 | 0 | — | GLACCOUNT_TYPE |
|  | `GLACCOUNT_SUBTYPE` | Subtype of a GL Account | CHAR | 1 | 0 | FINS_GLACC_SUBTY | GLACCOUNT_SUBTYPE |
|  | `MAIN_SAKNR` | Bank Reconciliation Account | CHAR | 10 | 0 | SKA1 | FINS_MAIN_SAKNR |
|  | `LAST_CHANGED_TS` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKA1` | `BILKT`, `MAIN_SAKNR` |
| `FINS_GLACC_SUBTY` | `GLACCOUNT_SUBTYPE` |
| `SKM1` | `MUSTR` |
| `T000` | `MANDT` |
| `T004` | `KTOPL` |
| `T077S` | `KTOKS` |
| `T880` | `VBUND` |
| `TFKB` | `FUNC_AREA` |
