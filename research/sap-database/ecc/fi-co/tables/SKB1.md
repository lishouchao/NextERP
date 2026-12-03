# SKB1 — SAP S/4HANA 表结构

> SAP table SKB1 has 3 primary key fields: MANDT,BUKRS,SAKNR.

- **字段总数**: 45
- **主键字段**: 3
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `SAKNR` | G/L Account Number | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `SAKNR` | G/L Account Number | CHAR | 10 | 0 | SKA1 | SAKNR |
|  | `BEGRU` | Authorization Group | CHAR | 4 | 0 | — | BRGRU |
|  | `BUSAB` | Accounting Clerk Abbreviation | CHAR | 2 | 0 | T001S | BUSAB |
|  | `DATLZ` | Date of Last Interest Calculation Run | DATS | 8 | 0 | — | DATLZ |
|  | `ERDAT` | Date on which the Record Was Created | DATS | 8 | 0 | — | ERDAT_RF |
|  | `ERNAM` | Name of Person who Created the Object | CHAR | 12 | 0 | — | ERNAM_RF |
|  | `FDGRV` | Planning Group | CHAR | 10 | 0 | T035 | FDGRV |
|  | `FDLEV` | Planning Level | CHAR | 2 | 0 | T036 | FDLEV |
|  | `FIPLS` | Financial Budget Item | NUMC | 3 | 0 | — | FIPLS |
|  | `FSTAG` | Field status group | CHAR | 4 | 0 | T004F | FSTAG |
|  | `HBKID` | Short Key for a House Bank | CHAR | 5 | 0 | T012 | HBKID |
|  | `HKTID` | ID for Account Details | CHAR | 5 | 0 | T012K | HKTID |
|  | `KDFSL` | Key for Exchange Rate Differences in Foreign Currency Accts | CHAR | 4 | 0 | T030S | KDFSL |
|  | `MITKZ` | Account is Reconciliation Account | CHAR | 1 | 0 | — | MITKZ |
|  | `MWSKZ` | Tax Category in Account Master Record | CHAR | 2 | 0 | — | SMWSK |
|  | `STEXT` | G/L Account Additional Text | CHAR | 50 | 0 | — | STEXT_SKB1 |
|  | `VZSKZ` | Interest Indicator | CHAR | 2 | 0 | T056 | VZSKZ |
|  | `WAERS` | Account Currency | CUKY | 5 | 0 | TCURC | WAERS_SKB1 |
|  | `WMETH` | Indicator: Account Managed in External System | CHAR | 2 | 0 | — | WMETH |
|  | `XGKON` | Cash Receipt Account / Cash Disbursement Account | CHAR | 1 | 0 | — | XGKON |
|  | `XINTB` | Indicator: Is Account only Posted to Automatically? | CHAR | 1 | 0 | — | XINTB |
|  | `XKRES` | Indicator: Can Line Items Be Displayed by Account? | CHAR | 1 | 0 | — | XKRES |
|  | `XLOEB` | Indicator: Account Marked for Deletion? | CHAR | 1 | 0 | — | XLOEV |
|  | `XNKON` | Indicator: Supplement for Automatic Postings ? | CHAR | 1 | 0 | — | XNKON |
|  | `XOPVW` | Indicator: Open Item Management? | CHAR | 1 | 0 | — | XOPVW |
|  | `XSPEB` | Indicator: Is Account Blocked for Posting? | CHAR | 1 | 0 | — | XSPEB |
|  | `ZINDT` | Key Date of Last Interest Calculation | DATS | 8 | 0 | — | DZINDT |
|  | `ZINRT` | Interest Calculation Frequency in Months | NUMC | 2 | 0 | — | DZINRT |
|  | `ZUAWA` | Key for sorting according to assignment numbers | CHAR | 3 | 0 | TZUN | DZUAWA |
|  | `ALTKT` | Alternative Account Number in Company Code | CHAR | 10 | 0 | — | ALTKT_SKB1 |
|  | `XMITK` | Indicator: Reconcil.Acct Ready for Input at Time of Posting? | CHAR | 1 | 0 | — | XMITK |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `FIPOS` | Commitment Item | CHAR | 14 | 0 | — | FIPOS |
|  | `XMWNO` | Indicator: Tax code is not a required field | CHAR | 1 | 0 | — | XMWNO |
|  | `XSALH` | Manage Balances in Local Currency Only (Indicator) | CHAR | 1 | 0 | — | XSALH |
|  | `BEWGP` | Valuation Group | CHAR | 10 | 0 | — | BEWGP |
|  | `INFKY` | Inflation Key | CHAR | 8 | 0 | J_1AINFSKS | J_1AIFSKS |
|  | `TOGRU` | Tolerance Group for G/L Accounts | CHAR | 4 | 0 | T043S | TOGRU_S |
|  | `XLGCLR` | Open Item Management by Ledger Group | CHAR | 1 | 0 | — | XLGCLR |
|  | `X_UJ_CLR` | Extended Open Item Management | CHAR | 1 | 0 | — | X_UJ_CLR |
|  | `MCAKEY` | MCA Key | CHAR | 5 | 0 | GLE_MCA_TMCAKEY | GLE_DTE_MCA_MCAKEY |
|  | `COCHANGED` | Controlling area data changed | CHAR | 1 | 0 | — | FINS_SKB1_COCHANGED |
|  | `LAST_CHANGED_TS` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `GLE_MCA_TMCAKEY` | `MCAKEY` |
| `J_1AINFSKS` | `INFKY` |
| `SKA1` | `SAKNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001S` | `BUSAB` |
| `T004F` | `FSTAG` |
| `T012` | `HBKID` |
| `T012K` | `HKTID` |
| `T030S` | `KDFSL` |
| `T035` | `FDGRV` |
| `T036` | `FDLEV` |
| `T043S` | `TOGRU` |
| `T056` | `VZSKZ` |
| `T8JJ` | `RECID` |
| `TCURC` | `WAERS` |
| `TZUN` | `ZUAWA` |
