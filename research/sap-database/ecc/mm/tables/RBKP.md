# RBKP — SAP ECC 表结构

- **字段总数**: 143
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BELNR` | Document Number of an Invoice Document | RE_BELNR | — | CHAR | 10 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `BLART` | Document Type | BLART | T003 | CHAR | 2 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `USNAM` | User name | USNAM | — | CHAR | 12 | 0 |
| `TCODE` | Transaction Code | TCODE | TSTC | CHAR | 20 | 0 |
| `CPUDT` | Day On Which Accounting Document Was Entered | CPUDT | — | DATS | 8 | 0 |
| `CPUTM` | Time of Entry | CPUTM | — | TIMS | 6 | 0 |
| `VGART` | Transaction Type in AG08 (Internal Document Type) | M8VGA | — | CHAR | 2 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `LIFNR` | Different Invoicing Party | LIFRE | LFA1 | CHAR | 10 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `KURSF` | Exchange rate | KURSF | — | DEC | 9 | 5 |
| `RMWWR` | Gross invoice amount in document currency | RMWWR | — | CURR | 13 | 2 |
| `BEZNK` | Unplanned delivery costs | BEZNK | — | CURR | 13 | 2 |
| `WMWST1` | Tax Amount in Document Currency with +/- Sign | FWSTEV | — | CURR | 13 | 2 |
| `MWSKZ1` | Tax code | MWSKZ_MRM1 | TMRM007A | CHAR | 2 | 0 |
| `WMWST2` | Obsolete: tax amount in document currency - do NOT use! | FWSTEV_OLD | — | CURR | 13 | 2 |
| `MWSKZ2` | Obsolete: sales tax code | MWSKZ_MRMO | T007A | CHAR | 2 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `ZBD1T` | Cash discount days 1 | DZBD1T | — | DEC | 3 | 0 |
| `ZBD1P` | Cash Discount Percentage 1 | DZBD1P | — | DEC | 5 | 3 |
| `ZBD2T` | Cash discount days 2 | DZBD2T | — | DEC | 3 | 0 |
| `ZBD2P` | Cash Discount Percentage 2 | DZBD2P | — | DEC | 5 | 3 |
| `ZBD3T` | Net Payment Terms Period | DZBD3T | — | DEC | 3 | 0 |
| `WSKTO` | Cash discount amount in document currency | WSKTO | — | CURR | 13 | 2 |
| `XRECH` | Indicator: post invoice | XRECH | — | CHAR | 1 | 0 |
| `BKTXT` | Document Header Text | BKTXT | — | CHAR | 25 | 0 |
| `SAPRL` | SAP Release | SAPRL | — | CHAR | 4 | 0 |
| `LOGSYS` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `XMWST` | Calculate tax automatically | XMWST | — | CHAR | 1 | 0 |
| `STBLG` | Reversal document number | RE_STBLG | — | CHAR | 10 | 0 |
| `STJAH` | Fiscal year of reversal document | RE_STJAH | — | NUMC | 4 | 0 |
| `MWSKZ_BNK` | Tax Code | MWSKZ_MRM | T007A | CHAR | 2 | 0 |
| `TXJCD_BNK` | Tax Jurisdiction | TXJCD | — | CHAR | 15 | 0 |
| `IVTYP` | Origin of a Logistics Invoice Verification Document | IVTYP | — | CHAR | 1 | 0 |
| `XRBTX` | Indicator: more than one tax code | XRBTX | — | CHAR | 1 | 0 |
| `REPART` | Indicator: Invoice Verification Type | REPART | — | CHAR | 1 | 0 |
| `RBSTAT` | Invoice document status | RBSTAT | — | CHAR | 1 | 0 |
| `KNUMVE` | Document condition - own conditions | KNUMVE | — | CHAR | 10 | 0 |
| `KNUMVL` | Document condition - vendor error | KNUMVL | — | CHAR | 10 | 0 |
| `ARKUEN` | Automatic Invoice Reduction Amount (Net) | ARKUEN | — | CURR | 13 | 2 |
| `ARKUEMW` | Sales Tax Portion of Automatic Invoice Reduction Amount | ARKUEMW | — | CURR | 13 | 2 |
| `MAKZN` | Manually accepted net difference amount | MAKZN | — | CURR | 13 | 2 |
| `MAKZMW` | Tax Amount Accepted Manually | MAKZMW | — | CURR | 13 | 2 |
| `LIEFFN` | Vendor error (exclusive of tax) | LIEFFN | — | CURR | 13 | 2 |
| `LIEFFMW` | Tax in vendor error | LIEFFMW | — | CURR | 13 | 2 |
| `XAUTAKZ` | Indicates automatically accepted invoices | XAUTAKZ | — | CHAR | 1 | 0 |
| `ESRNR` | ISR Subscriber Number | ESRNR | — | CHAR | 11 | 0 |
| `ESRPZ` | ISR Check Digit | ESRPZ | — | CHAR | 2 | 0 |
| `ESRRE` | ISR Reference Number | ESRRE | — | CHAR | 27 | 0 |
| `QSSHB` | Withholding Tax Base Amount | QSSHB | — | CURR | 13 | 2 |
| `QSFBT` | Withholding Tax-Exempt Amount (in Document Currency) | QSFBT | — | CURR | 13 | 2 |
| `QSSKZ` | Withholding Tax Code | QSSKZ | T059Q | CHAR | 2 | 0 |
| `DIEKZ` | Service Indicator (Foreign Payment) | DIEKZ | — | CHAR | 1 | 0 |
| `LANDL` | Supplying Country | LANDL | T005 | CHAR | 3 | 0 |
| `LZBKZ` | State Central Bank Indicator | LZBKZ | T015L | CHAR | 3 | 0 |
| `TXKRS` | Exchange Rate for Taxes | TXKRS_BKPF | — | DEC | 9 | 5 |
| `EMPFB` | Payee/Payer | EMPFB | — | CHAR | 10 | 0 |
| `BVTYP` | Partner Bank Type | BVTYP | — | CHAR | 4 | 0 |
| `HBKID` | Short Key for a House Bank | HBKID | T012 | CHAR | 5 | 0 |
| `ZUONR` | Assignment Number | DZUONR | — | CHAR | 18 | 0 |
| `ZLSPR` | Payment Block Key | DZLSPR | T008 | CHAR | 1 | 0 |
| `ZLSCH` | Payment Method | DZLSCH | T042Z | CHAR | 1 | 0 |
| `ZFBDT` | Baseline Date for Due Date Calculation | DZFBDT | — | DATS | 8 | 0 |
| `KIDNO` | Payment Reference | KIDNO | — | CHAR | 30 | 0 |
| `REBZG` | Invoice Reference: Document Number for Invoice Reference | AWREF_REB | — | CHAR | 10 | 0 |
| `REBZJ` | Fiscal Year of the Relevant Invoice (for Credit Memo) | REBZJ | — | NUMC | 4 | 0 |
| `XINVE` | Indicator: Capital Goods Affected? | XINVE | — | CHAR | 1 | 0 |
| `EGMLD` | Reporting Country for Delivery of Goods within the EU | EGMLD_BSEZ | — | CHAR | 3 | 0 |
| `XEGDR` | Indicator: Triangular deal within the EU ? | XEGDR | — | CHAR | 1 | 0 |
| `VATDATE` | Tax Reporting Date | VATDATE | — | DATS | 8 | 0 |
| `HKONT` | General Ledger Account | HKONT | — | CHAR | 10 | 0 |
| `J_1BNFTYPE` | Nota Fiscal Type | J_1BNFTYPE | J_1BAA | CHAR | 2 | 0 |
| `BRNCH` | Branch Number | J_1ABRNCH | J_1BBRANCH | CHAR | 4 | 0 |
| `ERFPR` | Entry profile: Logistics Invoice Verification | ERFPR | T169H | CHAR | 12 | 0 |
| `SECCO` | Section Code | SECCO | SECCODE | CHAR | 4 | 0 |
| `NAME1` | Name 1 | NAME1_GP | — | CHAR | 35 | 0 |
| `NAME2` | Name 2 | NAME2_GP | — | CHAR | 35 | 0 |
| `NAME3` | Name 3 | NAME3_GP | — | CHAR | 35 | 0 |
| `NAME4` | Name 4 | NAME4_GP | — | CHAR | 35 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01_GP | — | CHAR | 35 | 0 |
| `LAND1` | Country Key | LAND1_GP | — | CHAR | 3 | 0 |
| `STRAS` | House number and street | STRAS_GP | — | CHAR | 35 | 0 |
| `PFACH` | PO Box | PFACH | — | CHAR | 10 | 0 |
| `PSTL2` | P.O. Box Postal Code | PSTL2 | — | CHAR | 10 | 0 |
| `PSKTO` | Account Number of Bank Account At Post Office | PSKTO | — | CHAR | 16 | 0 |
| `BANKN` | Bank account number | BANKN | — | CHAR | 18 | 0 |
| `BANKL` | Bank number | BANKL | — | CHAR | 15 | 0 |
| `BANKS` | Bank country key | BANKS | — | CHAR | 3 | 0 |
| `STCD1` | Tax Number 1 | STCD1 | — | CHAR | 16 | 0 |
| `STCD2` | Tax Number 2 | STCD2 | — | CHAR | 11 | 0 |
| `STKZU` | Liable for VAT | STKZU | — | CHAR | 1 | 0 |
| `STKZA` | Indicator: Business Partner Subject to Equalization Tax? | STKZA | — | CHAR | 1 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | — | CHAR | 3 | 0 |
| `BKONT` | Bank Control Key | BKONT | — | CHAR | 2 | 0 |
| `DTAWS` | Instruction key for data medium exchange | DTAWS | — | CHAR | 2 | 0 |
| `DTAMS` | Indicator for Data Medium Exchange | DTAMS | — | CHAR | 1 | 0 |
| `SPRAS` | Character field of length 1 | CHAR_LG_01 | — | CHAR | 1 | 0 |
| `XCPDK` | Indicator: Is the account a one-time account? | XCPDK | — | CHAR | 1 | 0 |
| `EMPFG` | Payee code | EMPFG | — | CHAR | 16 | 0 |
| `FITYP` | Tax type | J_1AFITP_D | — | CHAR | 2 | 0 |
| `STCDT` | Tax Number Type | J_1ATOID | — | CHAR | 2 | 0 |
| `STKZN` | Natural Person | STKZN | — | CHAR | 1 | 0 |
| `STCD3` | Tax Number 3 | STCD3 | — | CHAR | 18 | 0 |
| `STCD4` | Tax Number 4 | STCD4 | — | CHAR | 18 | 0 |
| `BKREF` | Reference specifications for bank details | BKREF | — | CHAR | 20 | 0 |
| `J_1KFREPRE` | Name of Representative | REPRES | — | CHAR | 10 | 0 |
| `J_1KFTBUS` | Type of Business | GESTYP | — | CHAR | 30 | 0 |
| `J_1KFTIND` | Type of Industry | INDTYP | — | CHAR | 30 | 0 |
| `ANRED` | Title | ANRED | — | CHAR | 15 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `ERNAME` | Entered by external system user | ERNAME | — | CHAR | 12 | 0 |
| `REINDAT` | Invoice Receipt Date | REINDAT | — | DATS | 8 | 0 |
| `UZAWE` | Payment Method Supplement | UZAWE | — | CHAR | 2 | 0 |
| `FDLEV` | Planning level | FDLEV | — | CHAR | 2 | 0 |
| `FDTAG` | Planning date | FDTAG | — | DATS | 8 | 0 |
| `ZBFIX` | Fixed Payment Terms | DZBFIX | — | CHAR | 1 | 0 |
| `FRGKZ` | Indicator: Release Required | DFRGKZ | — | CHAR | 1 | 0 |
| `ERFNAM` | Name of the Processor Who Entered the Object | ERFNAM | — | CHAR | 12 | 0 |
| `BUPLA` | Business Place | BUPLA | — | CHAR | 4 | 0 |
| `FILKD` | Account Number of the Branch | FILKD | — | CHAR | 10 | 0 |
| `GSBER` | Business Area | GSBER | — | CHAR | 4 | 0 |
| `LOTKZ` | Lot Number for Documents | LOTKZ | — | CHAR | 10 | 0 |
| `SGTXT` | Item Text | SGTXT | — | CHAR | 50 | 0 |
| `INV_TRAN` | Transaction in Logistics Invoice Verification | INV_TRAN | — | CHAR | 1 | 0 |
| `PREPAY_STATUS` | Prepayment Status | WRF_PREPAY_STATUS | — | CHAR | 1 | 0 |
| `PREPAY_AWKEY` | Invoice Document Number Created for Prepayment | WRF_PREPAY_AWKEY | — | CHAR | 20 | 0 |
| `ASSIGN_STATUS` | Is the invoice in the assignment test process? | WRF_MRM_ASSIGN_STATUS | — | CHAR | 1 | 0 |
| `ASSIGN_NEXT_DATE` | Date of Next Assignment Test | WRF_MRM_ASSIGN_NEXT_DATE | — | DATS | 8 | 0 |
| `ASSIGN_END_DATE` | End Date of Assignment Test Period | WRF_MRM_ASSIGN_END_DATE | — | DATS | 8 | 0 |
| `COPY_BY_BELNR` | Invoice Document Number of Original Invoice | COPY_BY_BELNR | — | CHAR | 10 | 0 |
| `COPY_BY_YEAR` | Fiscal Year of Original Invoice | COPY_BY_YEAR | — | NUMC | 4 | 0 |
| `COPY_TO_BELNR` | Invoice Document Number of Copied Invoice | COPY_TO_BELNR | — | CHAR | 10 | 0 |
| `COPY_TO_YEAR` | Fiscal Year of Copied Invoice | COPY_TO_YEAR | — | NUMC | 4 | 0 |
| `COPY_USER` | User That Reversed and Copied the Invoice | COPY_USER | — | CHAR | 12 | 0 |
| `KURSX` | Market Data Exchange Rate | GLE_FXR_DTE_RATEX28 | — | DEC | 28 | 14 |
| `WWERT` | Translation Date | WWERT_D | — | DATS | 8 | 0 |
| `XREF3` | Reference key for line item | XREF3 | — | CHAR | 20 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T007A` | `MWSKZ2`, `MWSKZ_BNK` |
| `J_1BAA` | `J_1BNFTYPE` |
| `J_1BBRANCH` | `BRNCH` |
| `LFA1` | `LIFNR` |
| `SECCODE` | `SECCO` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T003` | `BLART` |
| `T005` | `LANDL` |
| `T008` | `ZLSPR` |
| `T012` | `HBKID` |
| `T015L` | `LZBKZ` |
| `T042Z` | `ZLSCH` |
| `T059Q` | `QSSKZ` |
| `T169H` | `ERFPR` |
| `TCURC` | `WAERS` |
| `TMRM007A` | `MWSKZ1` |
| `TSTC` | `TCODE` |
