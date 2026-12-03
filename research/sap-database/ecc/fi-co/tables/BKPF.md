# BKPF — SAP ECC 表结构

- **字段总数**: 81
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `BLART` | Document Type | BLART | T003 | CHAR | 2 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `MONAT` | Fiscal Period | MONAT | — | NUMC | 2 | 0 |
| `CPUDT` | Day On Which Accounting Document Was Entered | CPUDT | — | DATS | 8 | 0 |
| `CPUTM` | Time of Entry | CPUTM | — | TIMS | 6 | 0 |
| `AEDAT` | Date of the Last Document Change by Transaction | AEDAT_BKPF | — | DATS | 8 | 0 |
| `UPDDT` | Date of the Last Document Update | UPDDT | — | DATS | 8 | 0 |
| `WWERT` | Translation Date | WWERT_D | — | DATS | 8 | 0 |
| `USNAM` | User name | USNAM | — | CHAR | 12 | 0 |
| `TCODE` | Transaction Code | TCODE | — | CHAR | 20 | 0 |
| `BVORG` | Number of Cross-Company Code Posting Transaction | BVORG | — | CHAR | 16 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `DBBLG` | Recurring Entry Document Number | DBBLG | — | CHAR | 10 | 0 |
| `STBLG` | Reverse Document Number | STBLG | — | CHAR | 10 | 0 |
| `STJAH` | Reverse document fiscal year | STJAH | — | NUMC | 4 | 0 |
| `BKTXT` | Document Header Text | BKTXT | — | CHAR | 25 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `KURSF` | Exchange rate | KURSF | — | DEC | 9 | 5 |
| `KZWRS` | Currency Key for the Group Currency | KZWRS | TCURC | CUKY | 5 | 0 |
| `KZKRS` | Group Currency Exchange Rate | KZKRS | — | DEC | 9 | 5 |
| `BSTAT` | Document Status | BSTAT_D | — | CHAR | 1 | 0 |
| `XNETB` | Indicator: Document posted net ? | XNETB | — | CHAR | 1 | 0 |
| `FRATH` | Unplanned delivery costs | FRATH | — | CURR | 13 | 2 |
| `XRUEB` | Indicator: Document is posted to a previous period | XRUEB | — | CHAR | 1 | 0 |
| `GLVOR` | Business Transaction | GLVOR | — | CHAR | 4 | 0 |
| `GRPID` | Batch Input Session Name | GRPID_BKPF | — | CHAR | 12 | 0 |
| `DOKID` | Document Name in the Archive System | DOKID_BKPF | — | CHAR | 40 | 0 |
| `ARCID` | Extract ID Document Header | EXTID_BKPF | — | CHAR | 10 | 0 |
| `IBLAR` | Internal Document Type for Document Control | IBLAR | — | CHAR | 2 | 0 |
| `AWTYP` | Reference Transaction | AWTYP | — | CHAR | 5 | 0 |
| `AWKEY` | Reference Key | AWKEY | — | CHAR | 20 | 0 |
| `FIKRS` | Financial Management Area | FIKRS | — | CHAR | 4 | 0 |
| `HWAER` | Local Currency | HWAER | — | CUKY | 5 | 0 |
| `HWAE2` | Currency Key of Second Local Currency | HWAE2 | — | CUKY | 5 | 0 |
| `HWAE3` | Currency Key of Third Local Currency | HWAE3 | — | CUKY | 5 | 0 |
| `KURS2` | Exchange Rate for the Second Local Currency | KURS2 | — | DEC | 9 | 5 |
| `KURS3` | Exchange Rate for the Third Local Currency | KURS3 | — | DEC | 9 | 5 |
| `BASW2` | Source Currency for Currency Translation | CURSR | — | CHAR | 1 | 0 |
| `BASW3` | Source Currency for Currency Translation | CURSR | — | CHAR | 1 | 0 |
| `UMRD2` | Translation Date Type for Second Local Currency | UMRD2 | — | CHAR | 1 | 0 |
| `UMRD3` | Translation Date Type for Third Local Currency | UMRD3 | — | CHAR | 1 | 0 |
| `XSTOV` | Indicator: Document is flagged for reversal | XSTOV | — | CHAR | 1 | 0 |
| `STODT` | Planned Date for the Reverse Posting | STODT | — | DATS | 8 | 0 |
| `XMWST` | Calculate tax automatically | XMWST | — | CHAR | 1 | 0 |
| `CURT2` | Currency Type of Second Local Currency | CURT2 | — | CHAR | 2 | 0 |
| `CURT3` | Currency Type of Third Local Currency | CURT3 | — | CHAR | 2 | 0 |
| `KUTY2` | Exchange Rate Type | KURST | TCURV | CHAR | 4 | 0 |
| `KUTY3` | Exchange Rate Type | KURST | TCURV | CHAR | 4 | 0 |
| `XSNET` | G/L account amounts entered exclude tax | XSNET | — | CHAR | 1 | 0 |
| `AUSBK` | Source Company Code | AUSBK | T001 | CHAR | 4 | 0 |
| `XUSVR` | Indicator: US taxes changed at detail level ? | XUSVR_BKPF | — | CHAR | 1 | 0 |
| `DUEFL` | Status of Data Transfer into Subsequent Release | DUEFL_BKPF | — | CHAR | 1 | 0 |
| `AWSYS` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `TXKRS` | Exchange Rate for Taxes | TXKRS_BKPF | — | DEC | 9 | 5 |
| `LOTKZ` | Lot Number for Requests | PSO_LOTKZ | — | CHAR | 10 | 0 |
| `XWVOF` | Indicator: Customer bill of exchange payment before due date | XWVOF | — | CHAR | 1 | 0 |
| `STGRD` | Reason for Reversal | STGRD | T041C | CHAR | 2 | 0 |
| `PPNAM` | Name of User Who Parked this Document | PPNAM | — | CHAR | 12 | 0 |
| `BRNCH` | Branch Number | J_1ABRNCH | J_1BBRANCH | CHAR | 4 | 0 |
| `NUMPG` | Number of pages of invoice | J_1ANOPG | — | NUMC | 3 | 0 |
| `ADISC` | Indicator: entry represents a discount document | J_1ADISC | — | CHAR | 1 | 0 |
| `XREF1_HD` | Reference Key 1 Internal for Document Header | XREF1_HD | — | CHAR | 20 | 0 |
| `XREF2_HD` | Reference Key 2 Internal for Document Header | XREF2_HD | — | CHAR | 20 | 0 |
| `XREVERSAL` | Specifies whether doc. is reversal doc. or reversed doc. | XREVERSAL | — | CHAR | 1 | 0 |
| `REINDAT` | Invoice Receipt Date | REINDAT | — | DATS | 8 | 0 |
| `RLDNR` | Ledger in General Ledger Accounting | FAGL_RLDNR | T882G | CHAR | 2 | 0 |
| `LDGRP` | Ledger Group | FAGL_LDGRP | FAGL_TLDGRP | CHAR | 4 | 0 |
| `PROPMANO` | Real Estate Management Mandate | RE_MANDAT | — | CHAR | 13 | 0 |
| `XBLNR_ALT` | Alternative Reference Number | XBLNR_ALT | — | CHAR | 26 | 0 |
| `VATDATE` | Tax Reporting Date | VATDATE | — | DATS | 8 | 0 |
| `DOCCAT` | Classification of an FI Document | DOCUMENT_CATEGORY | — | CHAR | 6 | 0 |
| `XSPLIT` | FI Document Originates from Split Posting (Indicator) | SPLIT_POSTING | — | CHAR | 1 | 0 |
| `CASH_ALLOC` | Cash-Relevant Document | FAGL_CASH_ALLOC | — | CHAR | 1 | 0 |
| `FOLLOW_ON` | Follow-on document indicator | FAGL_FOLLOW_ON | — | CHAR | 1 | 0 |
| `XREORG` | Doc. Contains Open Item that Was Transferred During Reorg. | FAGL_R_XDOC_REORG | — | CHAR | 1 | 0 |
| `SUBSET` | Defines subset of components for the FI/CO interface | ACC_SUBSET | — | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001` | `BUKRS`, `AUSBK` |
| `TCURC` | `WAERS`, `KZWRS` |
| `TCURV` | `KUTY2`, `KUTY3` |
| `FAGL_TLDGRP` | `LDGRP` |
| `J_1BBRANCH` | `BRNCH` |
| `T000` | `MANDT` |
| `T003` | `BLART` |
| `T041C` | `STGRD` |
| `T882G` | `RLDNR` |
