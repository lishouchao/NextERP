# BSAD — SAP ECC 表结构

- **字段总数**: 122
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | KNB1 | CHAR | 4 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `UMSKS` | Special G/L Transaction Type | UMSKS | — | CHAR | 1 | 0 |
| `UMSKZ` | Special G/L Indicator | UMSKZ | — | CHAR | 1 | 0 |
| `AUGDT` | Clearing Date | AUGDT | — | DATS | 8 | 0 |
| `AUGBL` | Document Number of the Clearing Document | AUGBL | — | CHAR | 10 | 0 |
| `ZUONR` | Assignment Number | DZUONR | — | CHAR | 18 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `BUZEI` | Number of Line Item Within Accounting Document | BUZEI | — | NUMC | 3 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `CPUDT` | Day On Which Accounting Document Was Entered | CPUDT | — | DATS | 8 | 0 |
| `WAERS` | Currency Key | WAERS | — | CUKY | 5 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `BLART` | Document Type | BLART | — | CHAR | 2 | 0 |
| `MONAT` | Fiscal Period | MONAT | — | NUMC | 2 | 0 |
| `BSCHL` | Posting Key | BSCHL | — | CHAR | 2 | 0 |
| `ZUMSK` | Target Special G/L Indicator | DZUMSK | — | CHAR | 1 | 0 |
| `SHKZG` | Debit/Credit Indicator | SHKZG | — | CHAR | 1 | 0 |
| `GSBER` | Business Area | GSBER | — | CHAR | 4 | 0 |
| `MWSKZ` | Tax on sales/purchases code | MWSKZ | — | CHAR | 2 | 0 |
| `DMBTR` | Amount in Local Currency | DMBTR | — | CURR | 13 | 2 |
| `WRBTR` | Amount in document currency | WRBTR | — | CURR | 13 | 2 |
| `MWSTS` | Tax Amount in Local Currency | MWSTS | — | CURR | 13 | 2 |
| `WMWST` | Tax amount in document currency | WMWST | — | CURR | 13 | 2 |
| `BDIFF` | Valuation Difference | BDIFF | — | CURR | 13 | 2 |
| `BDIF2` | Valuation Difference for the Second Local Currency | BDIF2 | — | CURR | 13 | 2 |
| `SGTXT` | Item Text | SGTXT | — | CHAR | 50 | 0 |
| `PROJN` | Old: Project number : No longer used --> PS_POSNR | PROJN | — | CHAR | 16 | 0 |
| `AUFNR` | Order Number | AUFNR | — | CHAR | 12 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | — | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | — | CHAR | 4 | 0 |
| `SAKNR` | G/L Account Number | SAKNR | — | CHAR | 10 | 0 |
| `HKONT` | General Ledger Account | HKONT | — | CHAR | 10 | 0 |
| `FKONT` | Financial Budget Item | FIPLS | — | NUMC | 3 | 0 |
| `FILKD` | Account Number of the Branch | FILKD | — | CHAR | 10 | 0 |
| `ZFBDT` | Baseline Date for Due Date Calculation | DZFBDT | — | DATS | 8 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `ZBD1T` | Cash discount days 1 | DZBD1T | — | DEC | 3 | 0 |
| `ZBD2T` | Cash discount days 2 | DZBD2T | — | DEC | 3 | 0 |
| `ZBD3T` | Net Payment Terms Period | DZBD3T | — | DEC | 3 | 0 |
| `ZBD1P` | Cash Discount Percentage 1 | DZBD1P | — | DEC | 5 | 3 |
| `ZBD2P` | Cash Discount Percentage 2 | DZBD2P | — | DEC | 5 | 3 |
| `SKFBT` | Amount Eligible for Cash Discount in Document Currency | SKFBT | — | CURR | 13 | 2 |
| `SKNTO` | Cash discount amount in local currency | SKNTO | — | CURR | 13 | 2 |
| `WSKTO` | Cash discount amount in document currency | WSKTO | — | CURR | 13 | 2 |
| `ZLSCH` | Payment Method | DZLSCH | — | CHAR | 1 | 0 |
| `ZLSPR` | Payment Block Key | DZLSPR | — | CHAR | 1 | 0 |
| `ZBFIX` | Fixed Payment Terms | DZBFIX | — | CHAR | 1 | 0 |
| `HBKID` | Short Key for a House Bank | HBKID | — | CHAR | 5 | 0 |
| `BVTYP` | Partner Bank Type | BVTYP | — | CHAR | 4 | 0 |
| `REBZG` | Number of the Invoice the Transaction Belongs to | REBZG | — | CHAR | 10 | 0 |
| `REBZJ` | Fiscal Year of the Relevant Invoice (for Credit Memo) | REBZJ | — | NUMC | 4 | 0 |
| `REBZZ` | Line Item in the Relevant Invoice | REBZZ | — | NUMC | 3 | 0 |
| `SAMNR` | Invoice List Number | SAMNR | — | NUMC | 8 | 0 |
| `ANFBN` | Document Number of the Bill of Exchange Payment Request | ANFBN | — | CHAR | 10 | 0 |
| `ANFBJ` | Fiscal Year of the Bill of Exchange Payment Request Document | ANFBJ | — | NUMC | 4 | 0 |
| `ANFBU` | Company Code in Which Bill of Exch.Payment Request Is Posted | ANFBU | — | CHAR | 4 | 0 |
| `ANFAE` | Bill of Exchange Payment Request Due Date | ANFAE | — | DATS | 8 | 0 |
| `MANSP` | Dunning block | MANSP | — | CHAR | 1 | 0 |
| `MSCHL` | Dunning key | MSCHL | — | CHAR | 1 | 0 |
| `MADAT` | Last dunned on | MADAT | — | DATS | 8 | 0 |
| `MANST` | Dunning level | MAHNS_D | — | NUMC | 1 | 0 |
| `MABER` | Dunning Area | MABER | — | CHAR | 2 | 0 |
| `XNETB` | Indicator: Document posted net ? | XNETB | — | CHAR | 1 | 0 |
| `XANET` | Indicator: Down payment in net procedure ? | XANET | — | CHAR | 1 | 0 |
| `XCPDD` | Indicator: Address and bank data set individually | XCPDD | — | CHAR | 1 | 0 |
| `XINVE` | Indicator: Capital Goods Affected? | XINVE | — | CHAR | 1 | 0 |
| `XZAHL` | Indicator: Is the posting key used in a payment transaction? | XZAHL | — | CHAR | 1 | 0 |
| `MWSK1` | Tax Code for Distribution | MWSKX | — | CHAR | 2 | 0 |
| `DMBT1` | Amount in Local Currency for Tax Distribution | DMBTX | — | CURR | 13 | 2 |
| `WRBT1` | Amount in foreign currency for tax breakdown | WRBTX | — | CURR | 13 | 2 |
| `MWSK2` | Tax Code for Distribution | MWSKX | — | CHAR | 2 | 0 |
| `DMBT2` | Amount in Local Currency for Tax Distribution | DMBTX | — | CURR | 13 | 2 |
| `WRBT2` | Amount in foreign currency for tax breakdown | WRBTX | — | CURR | 13 | 2 |
| `MWSK3` | Tax Code for Distribution | MWSKX | — | CHAR | 2 | 0 |
| `DMBT3` | Amount in Local Currency for Tax Distribution | DMBTX | — | CURR | 13 | 2 |
| `WRBT3` | Amount in foreign currency for tax breakdown | WRBTX | — | CURR | 13 | 2 |
| `BSTAT` | Document Status | BSTAT_D | — | CHAR | 1 | 0 |
| `VBUND` | Company ID of trading partner | RASSC | — | CHAR | 6 | 0 |
| `VBELN` | Billing Document | VBELN_VF | — | CHAR | 10 | 0 |
| `REBZT` | Follow-On Document Type | REBZT | — | CHAR | 1 | 0 |
| `INFAE` | Inverted Date for Net Due Date | INFAE | — | CHAR | 8 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `EGBLD` | Country of Destination for Delivery of Goods | EGBLD | — | CHAR | 3 | 0 |
| `EGLLD` | Supplying Country for Delivery of Goods | EGLLD | — | CHAR | 3 | 0 |
| `RSTGR` | Reason Code for Payments | RSTGR | — | CHAR | 3 | 0 |
| `XNOZA` | Indicator: Account is not counted | XNOZA | — | CHAR | 1 | 0 |
| `VERTT` | Contract Type | RANTYP | — | CHAR | 1 | 0 |
| `VERTN` | Contract Number | RANL | — | CHAR | 13 | 0 |
| `VBEWA` | Flow Type | SBEWART | — | CHAR | 4 | 0 |
| `WVERW` | Bill of exchange usage type | WVERW | — | CHAR | 1 | 0 |
| `PROJK` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | — | NUMC | 8 | 0 |
| `FIPOS` | Commitment Item | FIPOS | — | CHAR | 14 | 0 |
| `NPLNR` | Network Number for Account Assignment | NPLNR | — | CHAR | 12 | 0 |
| `AUFPL` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `APLZL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `XEGDR` | Indicator: Triangular deal within the EU ? | XEGDR | — | CHAR | 1 | 0 |
| `DMBE2` | Amount in Second Local Currency | DMBE2 | — | CURR | 13 | 2 |
| `DMBE3` | Amount in Third Local Currency | DMBE3 | — | CURR | 13 | 2 |
| `DMB21` | Amount in Second Local Currency for Tax Breakdown | DMB2X | — | CURR | 13 | 2 |
| `DMB22` | Amount in Second Local Currency for Tax Breakdown | DMB2X | — | CURR | 13 | 2 |
| `DMB23` | Amount in Second Local Currency for Tax Breakdown | DMB2X | — | CURR | 13 | 2 |
| `DMB31` | Amount in Third Local Currency for Tax Breakdown | DMB3X | — | CURR | 13 | 2 |
| `DMB32` | Amount in Third Local Currency for Tax Breakdown | DMB3X | — | CURR | 13 | 2 |
| `DMB33` | Amount in Third Local Currency for Tax Breakdown | DMB3X | — | CURR | 13 | 2 |
| `BDIF3` | Valuation Difference for the Third Local Currency | BDIF3 | — | CURR | 13 | 2 |
| `XRAGL` | Indicator: Clearing was Reversed | XRAGL | — | CHAR | 1 | 0 |
| `UZAWE` | Payment Method Supplement | UZAWE | T042F | CHAR | 2 | 0 |
| `XSTOV` | Indicator: Document is flagged for reversal | XSTOV | — | CHAR | 1 | 0 |
| `MWST2` | Tax Amount in Second Local Currency | MWST2 | — | CURR | 13 | 2 |
| `MWST3` | Tax Amount in Third Local Currency | MWST3 | — | CURR | 13 | 2 |
| `SKNT2` | Cash Discount Amount in Second Local Currency | SKNT2 | — | CURR | 13 | 2 |
| `SKNT3` | Cash Discount Amount in Third Local Currency | SKNT3 | — | CURR | 13 | 2 |
| `XREF1` | Business partner reference key | XREF1 | — | CHAR | 12 | 0 |
| `XREF2` | Business partner reference key | XREF2 | — | CHAR | 12 | 0 |
| `XARCH` | Indicator: Document already archived ? | XARCH | — | CHAR | 1 | 0 |
| `PSWSL` | Update Currency for General Ledger Transaction Figures | PSWSL | TCURC | CUKY | 5 | 0 |
| `PSWBT` | Amount for Updating in General Ledger | PSWBT | — | CURR | 13 | 2 |
| `LZBKZ` | State Central Bank Indicator | LZBKZ | — | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR` |
| `KNB1` | `BUKRS` |
| `T042F` | `UZAWE` |
| `TCURC` | `PSWSL` |
