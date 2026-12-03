# KNB1 — SAP ECC 表结构

- **字段总数**: 78
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `ERDAT` | Date on which the Record Was Created | ERDAT_RF | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM_RF | — | CHAR | 12 | 0 |
| `SPERR` | Posting block for company code | SPERB_B | — | CHAR | 1 | 0 |
| `LOEVM` | Deletion Flag for Master Record (Company Code Level) | LOEVM_B | — | CHAR | 1 | 0 |
| `ZUAWA` | Key for sorting according to assignment numbers | DZUAWA | TZUN | CHAR | 3 | 0 |
| `BUSAB` | Accounting clerk | BUSAB | T001S | CHAR | 2 | 0 |
| `AKONT` | Reconciliation Account in General Ledger | AKONT | SKB1 | CHAR | 10 | 0 |
| `BEGRU` | Authorization Group | BRGRU | — | CHAR | 4 | 0 |
| `KNRZE` | Head office account number (in branch accounts) | KNRZE | KNA1 | CHAR | 10 | 0 |
| `KNRZB` | Account number of an alternative payer | KNRZB | KNA1 | CHAR | 10 | 0 |
| `ZAMIM` | Indicator: Payment notice to customer (with cleared items)? | DZAMIM | — | CHAR | 1 | 0 |
| `ZAMIV` | Indicator: payment notice to sales department? | DZAMIV | — | CHAR | 1 | 0 |
| `ZAMIR` | Indicator: payment notice to legal department? | DZAMIR | — | CHAR | 1 | 0 |
| `ZAMIB` | Indicator: Payment notice to the accounting department ? | DZAMIB | — | CHAR | 1 | 0 |
| `ZAMIO` | Indicator: payment notice to customer (w/o cleared items)? | DZAMIO | — | CHAR | 1 | 0 |
| `ZWELS` | List of the Payment Methods to be Considered | DZWELS | — | CHAR | 10 | 0 |
| `XVERR` | Indicator: Clearing between customer and vendor ? | XVERR_KNB1 | — | CHAR | 1 | 0 |
| `ZAHLS` | Block Key for Payment | DZAHLS | T008 | CHAR | 1 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `WAKON` | Terms of payment key for bill of exchange charges | WAKON | — | CHAR | 4 | 0 |
| `VZSKZ` | Interest calculation indicator | VZSKZ | T056 | CHAR | 2 | 0 |
| `ZINDT` | Key date of the last interest calculation | DZINDT | — | DATS | 8 | 0 |
| `ZINRT` | Interest calculation frequency in months | DZINRT | — | NUMC | 2 | 0 |
| `EIKTO` | Our account number at customer | EIKTO_D | — | CHAR | 12 | 0 |
| `ZSABE` | User at customer | DZSABE_D | — | CHAR | 15 | 0 |
| `KVERM` | Memo | KVERM | — | CHAR | 30 | 0 |
| `FDGRV` | Planning group | FDGRV | T035 | CHAR | 10 | 0 |
| `VRBKZ` | Export credit insurance institution number | VRBKZ | — | CHAR | 2 | 0 |
| `VLIBB` | Amount Insured | VLIBB | — | CURR | 13 | 2 |
| `VRSZL` | Insurance lead months | VRSZL | — | DEC | 3 | 0 |
| `VRSPR` | Deductible percentage rate | VRSPR | — | DEC | 3 | 0 |
| `VRSNR` | Insurance number | VRSNR | — | CHAR | 10 | 0 |
| `VERDT` | Insurance validity date | VERDT | — | DATS | 8 | 0 |
| `PERKZ` | Collective invoice variant | PERKZ_KNB1 | — | CHAR | 1 | 0 |
| `XDEZV` | Indicator: Local processing? | XDEZV | — | CHAR | 1 | 0 |
| `XAUSZ` | Indicator for periodic account statements | XAUSZ | T048K | CHAR | 1 | 0 |
| `WEBTR` | Bill of exchange limit (in local currency) | WEBTR | — | CURR | 13 | 2 |
| `REMIT` | Next payee | REMIT | KNA1 | CHAR | 10 | 0 |
| `DATLZ` | Date of the last interest calculation run | DATLZ | — | DATS | 8 | 0 |
| `XZVER` | Indicator: Record Payment History ? | XZVER | — | CHAR | 1 | 0 |
| `TOGRU` | Tolerance group for the business partner/G/L account | TOGRU | T043G | CHAR | 4 | 0 |
| `KULTG` | Probable time until check is paid | KULTG | — | DEC | 3 | 0 |
| `HBKID` | Short Key for a House Bank | HBKID | T012 | CHAR | 5 | 0 |
| `XPORE` | Indicator: Pay all items separately ? | XPORE | — | CHAR | 1 | 0 |
| `BLNKZ` | Subsidy indicator for determining the reduction rates | BLNKZ | — | CHAR | 2 | 0 |
| `ALTKN` | Previous Master Record Number | ALTKN | — | CHAR | 10 | 0 |
| `ZGRUP` | Key for Payment Grouping | DZGRUP | TZGR | CHAR | 2 | 0 |
| `URLID` | Short Key for Known/Negotiated Leave | URLID | T052A | CHAR | 4 | 0 |
| `MGRUP` | Key for dunning notice grouping | MGRUP | T047R | CHAR | 2 | 0 |
| `LOCKB` | Key of the Lockbox to Which the Customer Is To Pay | LOCKB | T049L | CHAR | 7 | 0 |
| `UZAWE` | Payment Method Supplement | UZAWE | T042F | CHAR | 2 | 0 |
| `EKVBD` | Account Number of Buying Group | EKVBD | KNA1 | CHAR | 10 | 0 |
| `SREGL` | Selection Rule for Payment Advices | SREGL | T053A | CHAR | 3 | 0 |
| `XEDIP` | Indicator: Send Payment Advices by EDI | XEDIP | — | CHAR | 1 | 0 |
| `FRGRP` | Release Approval Group | FRGRP | VBWF08 | CHAR | 4 | 0 |
| `VRSDG` | Reason Code Conversion Version | VRSDG | T053V | CHAR | 3 | 0 |
| `TLFXS` | Accounting clerk's fax number at the customer/vendor | TLFXS | — | CHAR | 31 | 0 |
| `INTAD` | Internet address of partner company clerk | INTAD | — | CHAR | 130 | 0 |
| `XKNZB` | Indicator: Alternative payer using account number | XKNZB | — | CHAR | 1 | 0 |
| `GUZTE` | Payment Terms Key for Credit Memos | GUZTE | — | CHAR | 4 | 0 |
| `GRICD` | Activity Code for Gross Income Tax | J_1AGICD_D | J_1AGICD | CHAR | 2 | 0 |
| `GRIDT` | Distribution Type for Employment Tax | J_1ADTYP_D | J_1ADTYP | CHAR | 2 | 0 |
| `WBRSL` | Value Adjustment Key | WBRSL | T044G | CHAR | 2 | 0 |
| `CONFS` | Status of Change Authorization (Company Code Level) | CONFS_B | — | CHAR | 1 | 0 |
| `UPDAT` | Date on Which the Changes Were Confirmed | UPDAT_RF | — | DATS | 8 | 0 |
| `UPTIM` | Time of Last Change Confirmation | UPTIM_RF | — | TIMS | 6 | 0 |
| `NODEL` | Deletion bock for master record (company code level) | NODEL_B | — | CHAR | 1 | 0 |
| `TLFNS` | Accounting clerk's telephone number at business partner | TLFNS | — | CHAR | 30 | 0 |
| `CESSION_KZ` | Accounts Receivable Pledging Indicator | CESSION_KZ | TCESSION | CHAR | 2 | 0 |
| `AVSND` | Indicator: Send Payment Advice by XML | AVSND | — | CHAR | 1 | 0 |
| `AD_HASH` | E-Mail Address for Avis: Hash Value | ADHASH | — | CHAR | 10 | 0 |
| `QLAND` | Withholding Tax Country Key | QLAND | T005Q | CHAR | 3 | 0 |
| `GMVKZD` | Customer is in execution | GMVKZD | — | CHAR | 1 | 0 |
| `INTERCOCD` | Intercompany code | OIU_INTERCOCD | T001 | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR`, `KNRZE`, `KNRZB`, `REMIT`, `EKVBD` |
| `T001` | `BUKRS`, `INTERCOCD` |
| `J_1ADTYP` | `GRIDT` |
| `J_1AGICD` | `GRICD` |
| `SKB1` | `AKONT` |
| `T000` | `MANDT` |
| `T001S` | `BUSAB` |
| `T005Q` | `QLAND` |
| `T008` | `ZAHLS` |
| `T012` | `HBKID` |
| `T035` | `FDGRV` |
| `T042F` | `UZAWE` |
| `T043G` | `TOGRU` |
| `T044G` | `WBRSL` |
| `T047R` | `MGRUP` |
| `T048K` | `XAUSZ` |
| `T049L` | `LOCKB` |
| `T052A` | `URLID` |
| `T053A` | `SREGL` |
| `T053V` | `VRSDG` |
| `T056` | `VZSKZ` |
| `TCESSION` | `CESSION_KZ` |
| `TZGR` | `ZGRUP` |
| `TZUN` | `ZUAWA` |
| `VBWF08` | `FRGRP` |
