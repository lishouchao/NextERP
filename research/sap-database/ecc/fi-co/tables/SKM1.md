# SKM1 — SAP ECC 表结构

- **字段总数**: 38
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KTOPL` | Chart of Accounts | KTOPL | T004 | CHAR | 4 | 0 |
| `MUSTR` | Number of the sample account | MUSTR | — | CHAR | 10 | 0 |
| `BEGRU` | Authorization Group | BRGRU | — | CHAR | 4 | 0 |
| `BUSAB` | Accounting clerk | BUSAB | — | CHAR | 2 | 0 |
| `DATLZ` | Date of the last interest calculation run | DATLZ | — | DATS | 8 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `FDGRV` | Planning group | FDGRV | T035 | CHAR | 10 | 0 |
| `FDLEV` | Planning level | FDLEV | — | CHAR | 2 | 0 |
| `FIPLS` | Financial Budget Item | FIPLS | — | NUMC | 3 | 0 |
| `FSTAG` | Field status group | FSTAG | — | CHAR | 4 | 0 |
| `HBKID` | Short Key for a House Bank | HBKID | — | CHAR | 5 | 0 |
| `HKTID` | ID for account details | HKTID | — | CHAR | 5 | 0 |
| `KDFSL` | Key for Exchange Rate Differences in Foreign Currency Accts | KDFSL | T030S | CHAR | 4 | 0 |
| `MITKZ` | Account is reconciliation account | MITKZ | — | CHAR | 1 | 0 |
| `MWSKZ` | Tax Category in Account Master Record | SMWSK | — | CHAR | 2 | 0 |
| `STEXT` | G/L account additional text | STEXT_SKB1 | — | CHAR | 50 | 0 |
| `VZSKZ` | Interest calculation indicator | VZSKZ | T056 | CHAR | 2 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `WMETH` | Indicator: account managed in external system | WMETH | — | CHAR | 2 | 0 |
| `XGKON` | Cash receipt account / cash disbursement account | XGKON | — | CHAR | 1 | 0 |
| `XINTB` | Indicator: Is account only posted to automatically? | XINTB | — | CHAR | 1 | 0 |
| `XKRES` | Indicator: Can Line Items Be Displayed by Account? | XKRES | — | CHAR | 1 | 0 |
| `XNKON` | Indicator: Supplement for automatic postings ? | XNKON | — | CHAR | 1 | 0 |
| `XOPVW` | Indicator: Open item management? | XOPVW | — | CHAR | 1 | 0 |
| `ZINDT` | Key date of the last interest calculation | DZINDT | — | DATS | 8 | 0 |
| `ZINRT` | Interest calculation frequency in months | DZINRT | — | NUMC | 2 | 0 |
| `ZUAWA` | Key for sorting according to assignment numbers | DZUAWA | TZUN | CHAR | 3 | 0 |
| `ALTKT` | Alternative account number in company code | ALTKT_SKB1 | — | CHAR | 10 | 0 |
| `XMITK` | Indicator: Reconcil.acct ready for input at time of posting? | XMITK | — | CHAR | 1 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | — | CHAR | 2 | 0 |
| `FIPOS` | Commitment Item | FIPOS | — | CHAR | 14 | 0 |
| `XMWNO` | Indicator: Tax code is not a required field | XMWNO | — | CHAR | 1 | 0 |
| `XSALH` | Indicator: Only Manage Balances in Local Currency | XSALH | — | CHAR | 1 | 0 |
| `BEWGP` | Valuation Group | BEWGP | — | CHAR | 10 | 0 |
| `INFKY` | Inflation Key | J_1AIFSKS | — | CHAR | 8 | 0 |
| `XLGCLR` | Clearing Specific to Ledger Groups | XLGCLR | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T004` | `KTOPL` |
| `T030S` | `KDFSL` |
| `T035` | `FDGRV` |
| `T056` | `VZSKZ` |
| `TCURC` | `WAERS` |
| `TZUN` | `ZUAWA` |
