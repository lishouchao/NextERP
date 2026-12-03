# CKHS — SAP S/4HANA 表结构

> SAP table CKHS has 9 primary key fields: MANDT,LEDNR,BZOBJ,KALNR,KALKA,KADKY,TVERS,BWVAR,KKZMA.

- **字段总数**: 83
- **主键字段**: 9
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LEDNR` | Ledger for Controlling Objects | CHAR | 2 |
| 3 | `BZOBJ` | Reference Object | CHAR | 1 |
| 4 | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 |
| 5 | `KALKA` | Costing Type | CHAR | 2 |
| 6 | `KADKY` | Costing Date (Key) | DATS | 8 |
| 7 | `TVERS` | Costing Version | NUMC | 2 |
| 8 | `BWVAR` | Valuation Variant in Costing | CHAR | 3 |
| 9 | `KKZMA` | Costs Entered Manually in Additive or Automatic Cost Est. | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `LEDNR` | Ledger for Controlling Objects | CHAR | 2 | 0 | — | LEDNR |
| 🔑 | `BZOBJ` | Reference Object | CHAR | 1 | 0 | * | CK_OBJ |
| 🔑 | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | — | CK_KALNR |
| 🔑 | `KALKA` | Costing Type | CHAR | 2 | 0 | * | CK_KALKA |
| 🔑 | `KADKY` | Costing Date (Key) | DATS | 8 | 0 | — | CK_KADKY |
| 🔑 | `TVERS` | Costing Version | NUMC | 2 | 0 | — | CK_TVERS |
| 🔑 | `BWVAR` | Valuation Variant in Costing | CHAR | 3 | 0 | * | CK_BWVAR |
| 🔑 | `KKZMA` | Costs Entered Manually in Additive or Automatic Cost Est. | CHAR | 1 | 0 | — | CK_KKZMA |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `FCPMG` | Distribution Key | CHAR | 4 | 0 | T821S | SPRED |
|  | `FROPER` | First Valid Period (from Period) | NUMC | 3 | 0 | — | CK_FROPER |
|  | `DIPER` | Interval Between Planned Periods | NUMC | 3 | 0 | — | CK_DIPER |
|  | `TOPER` | Last Posting Period Allowed | NUMC | 3 | 0 | — | CK_TOPER |
|  | `KKART` | Costing Variant (Corresponds to KLVAR) | CHAR | 4 | 0 | TKKEA | KKART |
|  | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
|  | `ERFDT` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `ERFNM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `AENDT` | Date of last change | DATS | 8 | 0 | — | AENDT |
|  | `AENNM` | Last Changed By | CHAR | 12 | 0 | — | AENNM |
|  | `ABSDT` | Close date | DATS | 8 | 0 | — | ABSDT |
|  | `ABSNM` | User ID of the person who closed the cost estimate | CHAR | 12 | 0 | — | ABSNM |
|  | `KRSDT` | Exchange Rate Date | DATS | 8 | 0 | — | KRSDT |
|  | `STATK` | Header Status | CHAR | 4 | 0 | — | STATK |
|  | `STRNG` | Internal header control | CHAR | 4 | 0 | — | STRNG |
|  | `PSDAT` | Pricing Date | DATS | 8 | 0 | — | PSDAT |
|  | `MENGE` | Lot Size | QUAN | 15 | 3 | — | MENGE_KPF |
|  | `MEEHT` | Valuation Unit of Measure | UNIT | 3 | 0 | T006 | CK_MEINH_BEW |
|  | `HWGES` | Total Value of Cost Estimate in Local Currency | CURR | 15 | 2 | — | HWGES |
|  | `HWGFX` | Fixed Portion of Costing Value in Local Currency | CURR | 15 | 2 | — | HWFIX |
|  | `FWGES` | Total Value for Cost Estimate in Foreign Currency | CURR | 15 | 2 | — | FWGES |
|  | `HWAER` | Local Currency | CUKY | 5 | 0 | TCURC | HWAER |
|  | `FWAER` | Foreign Currency in Header | CUKY | 5 | 0 | TCURC | FWAER |
|  | `UKURS` | Exchange Rate | DEC | 9 | 5 | — | UKURS_D |
|  | `KURST` | Exchange Rate Type | CHAR | 4 | 0 | TCURV | KURST |
|  | `FFACT` | Factor for the "From" Currency Units | DEC | 9 | 0 | — | FFACT |
|  | `TFACT` | Factor for the "To" Currency Units | DEC | 9 | 0 | — | TFACT_D |
|  | `GWRT1` | Total Value of Price Component 1 | CURR | 15 | 2 | — | GWRT1 |
|  | `GWRT2` | Total Value of Price Component 1 | CURR | 15 | 2 | — | GWRT1 |
|  | `GWRT3` | Total Value of Price Component 1 | CURR | 15 | 2 | — | GWRT1 |
|  | `GWRT4` | Total Value of Price Component 1 | CURR | 15 | 2 | — | GWRT1 |
|  | `GWRT5` | Total Value of Price Component 1 | CURR | 15 | 2 | — | GWRT1 |
|  | `STFLG` | Sales Order Cost Estimate Is Marked | CHAR | 1 | 0 | — | STFLG |
|  | `ZTFLG` | Flag for time-based unit costing | CHAR | 1 | 0 | — | DZTFLG |
|  | `FVFLG` | Fixed/Variable Indicator | CHAR | 1 | 0 | — | FVFLG |
|  | `DLFLG` | Deletion Flag for Unit Costing | CHAR | 1 | 0 | — | DLFLG |
|  | `FRFLG` | Release Flag | CHAR | 1 | 0 | — | FRFLG |
|  | `PRVFN` | Pricing Procedure | CHAR | 1 | 0 | — | PRVFN |
|  | `PKANZ` | Number of Price Components | NUMC | 1 | 0 | — | PKANZ |
|  | `PSANZ` | Number of Costing Items | NUMC | 5 | 0 | * | CK_PSANZ |
|  | `KNNZ1` | Cost Estimate Created with Excel | CHAR | 1 | 0 | — | KK_KZEXL |
|  | `KNNZ2` | Indicator - Postprocessing of product cost estimate | CHAR | 1 | 0 | — | KK_KZEZN |
|  | `KNNZ3` | Unit Costing Indicator | CHAR | 1 | 0 | — | KZCHN |
|  | `KNNZ4` | Unit Costing Indicator | CHAR | 1 | 0 | — | KZCHN |
|  | `KNNZ5` | Unit Costing Indicator | CHAR | 1 | 0 | — | KZCHN |
|  | `ME_SUMM1` | Unit of Measure for Quantity Total | UNIT | 3 | 0 | T006 | CK_MESUMM |
|  | `SUMM1_KPF` | Quantities total for item category S | QUAN | 15 | 3 | — | SUMME_MNG |
|  | `SUMM2_KPF` | Capital Spending Total for Item Category S | CURR | 15 | 2 | — | SUMME_INV |
|  | `SUMM3_KPF` | Total of two or more items | CURR | 15 | 2 | — | SUMME_POS |
|  | `EXTNR` | Base Planning Object (External Number) | CHAR | 18 | 0 | CKBS | EXTNR |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | * | KOSTL |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `KSTAR` | Cost Element | CHAR | 10 | 0 | * | KSTAR |
|  | `HRKFT` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | * | HRKFT |
|  | `KALSM` | Costing Sheet | CHAR | 6 | 0 | * | AUFKALSM |
|  | `ZSCHL` | Overhead key | CHAR | 6 | 0 | — | AUFZSCHL |
|  | `TEMPLATE` | Template | CHAR | 10 | 0 | * | ABC_TEMPL |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `TWGES` | Total Value in Item Foreign Currency | CURR | 15 | 2 | — | TWGES |
|  | `TKURST` | Exchange Rate Type for Item Foreign Currency | CHAR | 4 | 0 | TCURV | TKURST |
|  | `TWAER` | Item Foreign Currency | CUKY | 5 | 0 | TCURC | KKTWAER |
|  | `KKBWVAR` | Valuation Variant in Costing | CHAR | 3 | 0 | TCK05 | KK_BWVAR |
|  | `KKSAPRL` | Release the document as it was last saved | CHAR | 4 | 0 | — | KK_SAPRL |
|  | `TKURS` | Exchange Rate for Item Foreign Currency | DEC | 9 | 5 | — | TKURS |
|  | `KZROH` | Material Component | CHAR | 1 | 0 | — | CK_KZROH |
|  | `FILEPATH` | Description | CHAR | 66 | 0 | — | KK_PATH |
|  | `FILENAME` | File or Macro Name for Communication with MS Excel | CHAR | 12 | 0 | — | KKXL_NAME |
|  | `CKCM` | Costing Model | CHAR | 10 | 0 | CKCM | CK_COSTMODEL |
|  | `CKCMV` | Costing Model: Model Instance | NUMC | 15 | 0 | CKCMV | CKI_MODELINSTANCE |
|  | `MAXCID` | PCP: Highest Component ID Already Assigned | NUMC | 7 | 0 | — | CK_MAX_COMPONENT_ID |
|  | `INTHIER` | PCP: Cost Estimate Contains Internal Hierarchy | CHAR | 1 | 0 | — | CK_INT_HIERARCHY |
|  | `LOG_HANDLE` | Application Log: Log Handle | CHAR | 22 | 0 | — | BALLOGHNDL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `HWAER`, `FWAER`, `TWAER` |
| `T006` | `MEEHT`, `ME_SUMM1` |
| `TCURV` | `KURST`, `TKURST` |
| `AUFK` | `AUFNR` |
| `CKBS` | `EXTNR` |
| `CKCM` | `CKCM` |
| `CKCMV` | `CKCMV` |
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T821S` | `FCPMG` |
| `TCK05` | `KKBWVAR` |
| `TKA01` | `KOKRS` |
| `TKKEA` | `KKART` |
