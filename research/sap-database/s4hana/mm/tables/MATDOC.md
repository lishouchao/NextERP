# MATDOC — SAP S/4HANA 表结构

> SAP table MATDOC has 7 primary key fields: MANDT,KEY1,KEY2,KEY3,KEY4,KEY5,KEY6.

- **字段总数**: 326
- **主键字段**: 7
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KEY1` |  | RAW | 4 |
| 3 | `KEY2` |  | RAW | 4 |
| 4 | `KEY3` |  | RAW | 5 |
| 5 | `KEY4` |  | RAW | 1 |
| 6 | `KEY5` |  | RAW | 1 |
| 7 | `KEY6` |  | RAW | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `KEY1` |  | RAW | 4 | 0 | — | — |
| 🔑 | `KEY2` |  | RAW | 4 | 0 | — | — |
| 🔑 | `KEY3` |  | RAW | 5 | 0 | — | — |
| 🔑 | `KEY4` |  | RAW | 1 | 0 | — | — |
| 🔑 | `KEY5` |  | RAW | 1 | 0 | — | — |
| 🔑 | `KEY6` |  | RAW | 1 | 0 | — | — |
|  | `RECORD_TYPE` | Record Type | CHAR | 30 | 0 | — | NSDM_RECORD_TYPE |
|  | `HEADER_COUNTER` | Material Document Counter | INT4 | 10 | 0 | — | NSDM_HEADER_COUNTER |
|  | `MATBF` | Material in Respect of Which Stock is Managed | CHAR | 40 | 0 | * | MATBF |
|  | `WERKS` | Plant | CHAR | 4 | 0 | — | WERKS_D |
|  | `LGORT_SID` | Storage Location (Stock Identifier) | CHAR | 4 | 0 | * | NSDM_LGORT |
|  | `CHARG_SID` | Batch Number (Stock Identifier) | CHAR | 10 | 0 | * | NSDM_CHARG |
|  | `LIFNR_SID` | Supplier for Special Stock | CHAR | 10 | 0 | — | NSDM_LIFNR |
|  | `MAT_KDAUF` | Sales order number of valuated sales order stock | CHAR | 10 | 0 | — | MAT_KDAUF |
|  | `MAT_KDPOS` | Sales Order Item of Valuated Sales Order Stock | NUMC | 6 | 0 | — | MAT_KDPOS |
|  | `MAT_PSPNR` | Valuated Sales Order Stock WBS Element | NUMC | 8 | 0 | * | MAT_PSPNR |
|  | `KUNNR_SID` | Customer for Special Stock | CHAR | 10 | 0 | — | NSDM_KUNNR |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | * | SOBKZ |
|  | `LBBSA_SID` | Stock Type of Goods Movement (Stock Identifier) | CHAR | 2 | 0 | — | NSDM_LBBSA |
|  | `DISUB_OWNER_SID` | Additional Supplier for Special Stock | CHAR | 10 | 0 | — | NSDM_DISUB_OWNER |
|  | `RESOURCENAME_SID` | Resource Name (Stock Identifier) | CHAR | 40 | 0 | — | NSDM_RESOURCENAME_SID |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | — | BUKRS |
|  | `CHARG_WHS_SG` | Batch Number of Warehouse Stock (Stock Identifier) | CHAR | 10 | 0 | * | NSDM_CHARG_WHS |
|  | `MENGU` | Quantity Updating in Material Master Record | CHAR | 1 | 0 | — | MENGU |
|  | `WERTU` | Value Updating in Material Master Record | CHAR | 1 | 0 | — | WERTU |
|  | `VBOBJ_SG` | SD Document Object | CHAR | 1 | 0 | — | NSDM_VBOBJ |
|  | `KZBWS` | Valuation of Special Stock | CHAR | 1 | 0 | — | KZBWS |
|  | `BSTAUS_SG` | Stock Characteristics | CHAR | 1 | 0 | — | NSDM_BSTAUS |
|  | `BSTTYP_SG` | Stock Category | CHAR | 1 | 0 | — | NSDM_BSTTYP |
|  | `KALNR` | Cost Estimate Number - Product Costing | NUMC | 12 | 0 | * | CK_KALNR1 |
|  | `BERID` | MRP Area | CHAR | 10 | 0 | * | BERID |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | * | WAERS |
|  | `DMBTR` | Amount in Local Currency | CURR | 13 | 2 | — | DMBTR_CS |
|  | `BNBTR` | Delivery costs in local currency | CURR | 13 | 2 | — | BNBTR |
|  | `BUALT` | Amount Posted in Alternative Price Control | CURR | 13 | 2 | — | BUALT |
|  | `DMBUM` | Revaluation amount on back-posting to a previous period | CURR | 13 | 2 | — | DMBUM |
|  | `EXBWR` | Externally Entered Posting Amount in Local Currency | CURR | 13 | 2 | — | EXBWR |
|  | `VKWRT` | Value at Sales Prices Including Value-Added Tax | CURR | 13 | 2 | — | VKWRT |
|  | `EXVKW` | Externally Entered Sales Value in Local Currency | CURR | 13 | 2 | — | EXVKW |
|  | `SALK3` | Value of total valuated stock before the posting | CURR | 13 | 2 | — | SALK3_MSEG |
|  | `VKWRA` | Value at Sales Prices Excluding Value Added Tax | CURR | 13 | 2 | — | VKWRA |
|  | `J_1BEXBASE` | Alternate base amount in document currency | CURR | 13 | 2 | — | J_1BEXBASE |
|  | `STOCK_VKWRT` | Value at Sales Prices Including Value-Added Tax | CURR | 13 | 2 | — | NSDM_STOCK_VKWRT |
|  | `DMBTR_STOCK` | Amount in Local Currency with Sign of Stock Quantity | CURR | 13 | 2 | — | NSDM_DMBTR_STOCK |
|  | `DMBTR_CONS` | Amount in Local Currency with Sign of Consumption Quantity | CURR | 13 | 2 | — | NSDM_DMBTR_CONS |
|  | `MEINS` | Base Unit of Measure | UNIT | 3 | 0 | * | MEINS |
|  | `MENGE` | Quantity | QUAN | 13 | 3 | — | MENGE_D |
|  | `LBKUM` | Total valuated stock before the posting | QUAN | 13 | 3 | — | LBKUM_MSEG |
|  | `STOCK_QTY` | Stock Quantity | QUAN | 31 | 14 | — | NSDM_STOCK_QTY |
|  | `CONSUMPTION_QTY` | Consumption Quantity | QUAN | 31 | 14 | — | NSDM_CONSUMPTION_QTY |
|  | `ERFME` | Unit of entry | UNIT | 3 | 0 | * | ERFME |
|  | `ERFMG` | Quantity in unit of entry | QUAN | 13 | 3 | — | ERFMG |
|  | `BPRME` | Order Price Unit (Purchasing) | UNIT | 3 | 0 | * | BPRME |
|  | `BPMNG` | Quantity in Purchase Order Price Unit | QUAN | 13 | 3 | — | BPMNG |
|  | `BSTME` | Purchase Order Unit of Measure | UNIT | 3 | 0 | * | BSTME |
|  | `BSTMG` | Goods receipt quantity in order unit | QUAN | 13 | 3 | — | MB_BSTMG |
|  | `LSMEH` | Unit of Measure From Delivery Note | UNIT | 3 | 0 | * | LSMEH |
|  | `LSMNG` | Quantity in Unit of Measure from Delivery Note | QUAN | 13 | 3 | — | LSMNG |
|  | `PBAMG` | Quantity | QUAN | 13 | 3 | — | MENGE_D |
|  | `CURRENCY_A1` | Analytical Currency of Warehouse Stock - not used | CUKY | 5 | 0 | * | NSDM_ANALYTIC_CURRENCY |
|  | `PRICE_A1` | Analytical Price of one Base Unit of Measure - not used | DEC | 31 | 14 | — | NSDM_ANALYTIC_PRICE |
|  | `PRICE_SOURCE_A1` | Indicator for Analytical Value of Price Source - not used | CHAR | 32 | 0 | — | NSDM_PRICE_SOURCE |
|  | `STOCK_VALUE_A1` | Analytical Value of Warehouse Stock - not used | DEC | 31 | 14 | — | NSDM_STOCK_VALUE |
|  | `CONS_VALUE_A1` | Analytical Value of Consumption Quantity - not used | DEC | 31 | 14 | — | NSDM_CONSUMPTION_VALUE |
|  | `/CWM/MENGE` | Quantity in Parallel Unit of Measure | QUAN | 13 | 3 | — | /CWM/MENGE |
|  | `/CWM/MEINS` | Parallel Unit of Measure | UNIT | 3 | 0 | * | /CWM/MEINS |
|  | `/CWM/ERFMG` | Quantity in Parallel Unit of Entry | QUAN | 13 | 3 | — | /CWM/ERFMG |
|  | `/CWM/ERFME` | PUoM Entry Unit of Measure | UNIT | 3 | 0 | * | /CWM/ERFME |
|  | `/CWM/STOCK_QTY` | Stock Quantity in PUoM | QUAN | 31 | 14 | — | /CWM/STOCK_QTY |
|  | `/CWM/CONSUMPTION_QTY` | Consumption Quantity in PUoM | QUAN | 31 | 14 | — | /CWM/CONSUMPTION_QTY |
|  | `/CWM/MEINS_SID` | Parallel Unit of Measure (Stock Identifier) | UNIT | 3 | 0 | * | /CWM/MEINS_SID |
|  | `UMMAB_CID` | Receiving/Issuing Material | CHAR | 40 | 0 | * | UMMAT |
|  | `UMWRK_CID` | Plant | CHAR | 4 | 0 | — | WERKS_D |
|  | `LGORT_CID` | Storage Location (Stock Identifier) | CHAR | 4 | 0 | * | NSDM_LGORT |
|  | `CHARG_CID` | Batch Number (Stock Identifier) | CHAR | 10 | 0 | * | NSDM_CHARG |
|  | `LIFNR_CID` | Supplier for Special Stock | CHAR | 10 | 0 | — | NSDM_LIFNR |
|  | `MAT_KDAUF_CID` | Sales and Distribution Document Number (Stock Identifier) | CHAR | 10 | 0 | — | NSDM_VBELN |
|  | `MAT_KDPOS_CID` | Item Number of the SD Document (Stock Identifier) | NUMC | 6 | 0 | — | NSDM_POSNR |
|  | `MAT_PSPNR_CID` | Work Breakdown Structure Element (Stock Identifier) | NUMC | 8 | 0 | * | NSDM_PS_PSP_PNR |
|  | `KUNNR_CID` | Customer for Special Stock | CHAR | 10 | 0 | — | NSDM_KUNNR |
|  | `UMSOK_CID` | Special Stock Indicator | CHAR | 1 | 0 | * | SOBKZ |
|  | `LBBSA_CID` | Stock Type of Goods Movement (Stock Identifier) | CHAR | 2 | 0 | — | NSDM_LBBSA |
|  | `DISUB_OWNER_CID` | Account Number of Supplier | CHAR | 10 | 0 | — | LIFNR |
|  | `RESOURCENAME_CID` | Resource Name (Stock Identifier Complement) | CHAR | 40 | 0 | — | NSDM_RESOURCENAME_CID |
|  | `UMBUK_CG` | Company Code | CHAR | 4 | 0 | — | BUKRS |
|  | `CHARG_WHS_CG` | Batch Number of Warehouse Stock (Stock Identifier) | CHAR | 10 | 0 | * | NSDM_CHARG_WHS |
|  | `UMMEN_CG` | Quantity Updating in Material Master Record | CHAR | 1 | 0 | — | MENGU |
|  | `UMWER_CG` | Value Updating in Material Master Record | CHAR | 1 | 0 | — | WERTU |
|  | `VBOBJ_CG` | SD Document Object | CHAR | 1 | 0 | — | NSDM_VBOBJ |
|  | `UMKZBWS_CG` | Valuation of Special Stock | CHAR | 1 | 0 | — | KZBWS |
|  | `BSTAUS_CG` | Stock Characteristics | CHAR | 1 | 0 | — | NSDM_BSTAUS |
|  | `BSTTYP_CG` | Stock Category | CHAR | 1 | 0 | — | NSDM_BSTTYP |
|  | `KALNR_CG` | Complement Cost Estimate Number - Product Costing | NUMC | 12 | 0 | * | NSDM_UMKALNR |
|  | `BUDAT` | Posting Date in the Document | DATS | 8 | 0 | — | BUDAT |
|  | `CPUDT` | Day On Which Accounting Document Was Entered | DATS | 8 | 0 | — | CPUDT |
|  | `CPUTM` | Time of Entry | TIMS | 6 | 0 | — | CPUTM |
|  | `YEARDAY_BUDAT` | Year-Day-Combination | NUMC | 7 | 0 | — | NSDM_YEARDAY |
|  | `YEARWEEK_BUDAT` | Year-Week-Combination | NUMC | 6 | 0 | — | NSDM_YEARWEEK |
|  | `YEARMONTH_BUDAT` | Year-Month-Combination | NUMC | 6 | 0 | — | NSDM_YEARMONTH |
|  | `YEARQUARTER_BUDAT` | Year-Quarter-Combination | NUMC | 5 | 0 | — | NSDM_YEARQUARTER |
|  | `YEAR_BUDAT` | Year | NUMC | 4 | 0 | — | NSDM_YEAR |
|  | `QUARTER_BUDAT` | Quarter (1 - 4) | NUMC | 1 | 0 | — | NSDM_QUARTER |
|  | `MONTH_BUDAT` | Month (1 - 12) | NUMC | 2 | 0 | — | NSDM_MONTH |
|  | `WEEK_BUDAT` | Calendar Week (1 - 53) | NUMC | 2 | 0 | — | NSDM_WEEK |
|  | `DAY_BUDAT` | Day of Year (1 - 366) | NUMC | 3 | 0 | — | NSDM_DAY |
|  | `WEEKDAY_BUDAT` | Week Day | NUMC | 1 | 0 | — | NSDM_WEEKDAY |
|  | `BLDAT` | Document Date in Document | DATS | 8 | 0 | — | BLDAT |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `SPE_BUDAT_UHR` | Time of Goods Issue (Local, Relating to a Plant) | TIMS | 6 | 0 | — | WAUHR |
|  | `SPE_BUDAT_ZONE` | Time Zone | CHAR | 6 | 0 | * | TZNZONE |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | * | PERIV |
|  | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
|  | `GJPER` | Period/Year | NUMC | 7 | 0 | — | JAHRPER |
|  | `GJPER_CURR_PER` | Period/Year | NUMC | 7 | 0 | — | JAHRPER |
|  | `VFDAT` | Shelf Life Expiration or Best-Before Date | DATS | 8 | 0 | — | VFDAT |
|  | `DABRBZ` | Reference date for settlement | DATS | 8 | 0 | — | DABRBEZ |
|  | `DABRZ` | Reference date for settlement | DATS | 8 | 0 | — | DABRBEZ |
|  | `HSDAT` | Date of Manufacture | DATS | 8 | 0 | — | HSDAT |
|  | `MBLNR` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `MJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `ZEILE` | Item in Material Document | NUMC | 4 | 0 | — | MBLPO |
|  | `LINE_ID` | Unique identification of document line | NUMC | 6 | 0 | — | MB_LINE_ID |
|  | `PARENT_ID` | Identifier of immediately superior line | NUMC | 6 | 0 | — | MB_PARENT_ID |
|  | `LINE_DEPTH` | Hierarchy level of line in document | NUMC | 2 | 0 | — | MB_LINE_DEPTH |
|  | `MAA_URZEI` | Original Line for Account Assignment Item in Material Doc. | NUMC | 4 | 0 | — | MAA_URZEI |
|  | `KDAUF` | Sales Order Number | CHAR | 10 | 0 | — | KDAUF |
|  | `KDPOS` | Item number in Sales Order | NUMC | 6 | 0 | — | KDPOS |
|  | `KDEIN` | Delivery schedule for sales order | NUMC | 4 | 0 | — | KDEIN |
|  | `EBELN` | Purchase order number | CHAR | 10 | 0 | * | BSTNR |
|  | `EBELP` | Item Number of Purchasing Document | NUMC | 5 | 0 | * | EBELP |
|  | `LFBJA` | Fiscal Year of a Reference Document | NUMC | 4 | 0 | — | LFBJA |
|  | `LFBNR` | Document No. of a Reference Document | CHAR | 10 | 0 | — | LFBNR |
|  | `LFPOS` | Item of a Reference Document | NUMC | 4 | 0 | — | LFPOS |
|  | `SJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `SMBLN` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `SMBLP` | Item in Material Document | NUMC | 4 | 0 | — | MBLPO |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | * | AUFNR |
|  | `ANLN1` | Main Asset Number | CHAR | 12 | 0 | * | ANLN1 |
|  | `ANLN2` | Asset Subnumber | CHAR | 4 | 0 | * | ANLN2 |
|  | `BELNR` | Document Number of an Accounting Document | CHAR | 10 | 0 | — | BELNR_D |
|  | `BUZEI` | Number of Line Item Within Accounting Document | NUMC | 3 | 0 | — | BUZEI |
|  | `BELUM` | Document Number of an Accounting Document | CHAR | 10 | 0 | — | BELNR_D |
|  | `BUZUM` | Number of Line Item Within Accounting Document | NUMC | 3 | 0 | — | BUZEI |
|  | `RSNUM` | Number of reservation/dependent requirements | NUMC | 10 | 0 | * | RSNUM |
|  | `RSPOS` | Item Number of Reservation / Dependent Requirements | NUMC | 4 | 0 | — | RSPOS |
|  | `TBNUM` | Transfer Requirement Number | NUMC | 10 | 0 | * | TBNUM |
|  | `TBPOS` | Transfer Requirement Item | NUMC | 4 | 0 | — | TBPOS |
|  | `UBNUM` | Posting Change Number | NUMC | 10 | 0 | — | UBNUM |
|  | `TANUM` | Transfer Order Number | NUMC | 10 | 0 | — | TANUM |
|  | `URZEI` | Original line in material document | NUMC | 4 | 0 | — | URZEI |
|  | `XBLNR` | Reference Document Number | CHAR | 16 | 0 | — | XBLNR1 |
|  | `VBELN_IM` | Delivery | CHAR | 10 | 0 | — | VBELN_VL |
|  | `VBELP_IM` | Delivery Item | NUMC | 6 | 0 | — | POSNR_VL |
|  | `LE_VBELN` | Delivery | CHAR | 10 | 0 | — | VBELN_VL |
|  | `SPE_LOGSYS` | Logical System of EWM Material Document | CHAR | 10 | 0 | * | /SPE/_LOGSYS_MD |
|  | `SPE_MDNUM_EWM` | Number of Material Document in EWM | CHAR | 16 | 0 | — | /SPE/MDNUM_EWM |
|  | `CANCELLED` | Item has been Cancelled | CHAR | 1 | 0 | — | NSDM_CANCELLED_IND |
|  | `CANCELLATION_TYPE` | Relevance for Analytics | CHAR | 1 | 0 | — | NSDM_CANCELLATION_TYPE |
|  | `REVERSAL_MOVEMENT` | Reversal movement type | CHAR | 1 | 0 | — | XSTBW |
|  | `SERVICE_DOC_TYPE` | Service Document Type | CHAR | 4 | 0 | — | FCO_SRVDOC_TYPE |
|  | `SERVICE_DOC_ID` | Service Document ID | CHAR | 10 | 0 | — | FCO_SRVDOC_ID |
|  | `SERVICE_DOC_ITEM_ID` | Service Document Item ID | NUMC | 6 | 0 | — | FCO_SRVDOC_ITEM_ID |
|  | `EWM_LGNUM` | Warehouse Number/Warehouse Complex | CHAR | 4 | 0 | — | /SCWM/LGNUM |
|  | `EWM_GMDOC` | Warehouse Document for Goods Movement | NUMC | 12 | 0 | — | /SCWM/DE_GM_DOC |
|  | `EWM_LGPLA` | Storage Bin | CHAR | 18 | 0 | * | /SCWM/LGPLA |
|  | `XSTOR` | Reversal, return delivery, or transfer posting | CHAR | 1 | 0 | — | KZSTO |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | * | BWART |
|  | `XAUTO` | Item automatically created | CHAR | 1 | 0 | — | MB_XAUTO |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | — | MATNR |
|  | `LGORT` | Storage location | CHAR | 4 | 0 | * | LGORT_D |
|  | `CHARG` | Batch Number | CHAR | 10 | 0 | * | CHARG_D |
|  | `BWTAR` | Valuation Type | CHAR | 10 | 0 | * | BWTAR_D |
|  | `INSMK` | Stock Type | CHAR | 1 | 0 | — | MB_INSMK |
|  | `ZUSCH` | Batch status key | CHAR | 1 | 0 | — | DZUSCH |
|  | `ZUSTD` | Batch in Restricted-Use Stock | CHAR | 1 | 0 | — | DZUSTD |
|  | `LIFNR` | Vendor's account number | CHAR | 10 | 0 | — | ELIFN |
|  | `KUNNR` | Account number of customer | CHAR | 10 | 0 | * | EKUNN |
|  | `PLPLA` | Distribution of Differences | CHAR | 10 | 0 | — | PLPLA |
|  | `SHKZG` | Debit/Credit Indicator | CHAR | 1 | 0 | — | SHKZG |
|  | `SHKUM` | Debit/credit indicator in revaluation | CHAR | 1 | 0 | — | SHKUM |
|  | `ELIKZ` | "Delivery Completed" Indicator | CHAR | 1 | 0 | — | ELIKZ |
|  | `SGTXT` | Item Text | CHAR | 50 | 0 | — | SGTXT |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | — | EQUNR |
|  | `WEMPF` | Goods Recipient | CHAR | 12 | 0 | — | WEMPF |
|  | `ABLAD` | Unloading Point | CHAR | 25 | 0 | — | ABLAD |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | * | GSBER |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | * | KOKRS |
|  | `PARGB` | Trading partner's business area | CHAR | 4 | 0 | * | PARGB |
|  | `PARBU` | Clearing company code | CHAR | 4 | 0 | * | PARBU |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | * | KOSTL |
|  | `PROJN` | Old: Project number : No longer used --> PS_POSNR | CHAR | 16 | 0 | — | PROJN |
|  | `XSKST` | Indicator: Statistical Posting to Cost Center | CHAR | 1 | 0 | — | XSKST |
|  | `XSAUF` | Indicator: Posting to Order Is Statistical | CHAR | 1 | 0 | — | XSAUF |
|  | `XSPRO` | Indicator: Posting to Project Is Statistical | CHAR | 1 | 0 | — | XSPRO |
|  | `XSERG` | Indicator: Posting to Profitability Analysis Is Statistical | CHAR | 1 | 0 | — | XSERG |
|  | `XRUEM` | Allow Posting to Previous Period (Backposting) | CHAR | 1 | 0 | — | XRUEM |
|  | `XRUEJ` | Indicator: post to previous year | CHAR | 1 | 0 | — | XRUEJ |
|  | `KZEAR` | Final Issue for Reservation | CHAR | 1 | 0 | — | KZEAR |
|  | `KZSTR` | Transaction/event is relevant to statistics | CHAR | 1 | 0 | — | KZSTR |
|  | `UMMAT` | Receiving/Issuing Material | CHAR | 40 | 0 | * | UMMAT |
|  | `UMCHA` | Receiving/Issuing Batch | CHAR | 10 | 0 | * | UMCHA |
|  | `UMLGO` | Receiving/issuing storage location | CHAR | 4 | 0 | * | UMLGO |
|  | `UMZST` | Status of Transfer Batch | CHAR | 1 | 0 | — | UMZST |
|  | `UMZUS` | Status key of transfer batch | CHAR | 1 | 0 | — | UMZUS |
|  | `KZBEW` | Movement Indicator | CHAR | 1 | 0 | — | KZBEW |
|  | `KZVBR` | Consumption posting | CHAR | 1 | 0 | — | KZVBR |
|  | `KZZUG` | Receipt Indicator | CHAR | 1 | 0 | — | KZZUG |
|  | `WEUNB` | Goods Receipt, Non-Valuated | CHAR | 1 | 0 | — | WEUNB |
|  | `PALAN` | WMS Number of pallets | DEC | 11 | 0 | — | PALAN |
|  | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | * | LGNUM |
|  | `LGTYP` | Storage Type | CHAR | 3 | 0 | — | LGTYP |
|  | `LGPLA` | Storage Bin | CHAR | 10 | 0 | — | LGPLA |
|  | `BESTQ` | Stock Category in the Warehouse Management System | CHAR | 1 | 0 | — | BESTQ |
|  | `BWLVS` | Movement Type for Warehouse Management | NUMC | 3 | 0 | * | BWLVS |
|  | `XBLVS` | Indicator: posting in warehouse management system | CHAR | 1 | 0 | — | XBLVS |
|  | `VSCHN` | Ind: interim storage posting for source stor.type and bin | CHAR | 1 | 0 | — | T333_VSCHN |
|  | `NSCHN` | Ind.: interim storage posting for dest.stor.type and bin | CHAR | 1 | 0 | — | T333_NSCHN |
|  | `DYPLA` | Indicator: dynamic storage bin | CHAR | 1 | 0 | — | DYPLA |
|  | `TBPRI` | Transfer Priority | CHAR | 1 | 0 | — | TBPRI |
|  | `WEANZ` | Number of GR/GI Slips to Be Printed | NUMC | 3 | 0 | — | WEANZ |
|  | `GRUND` | Reason for Movement | NUMC | 4 | 0 | * | MB_GRBEW |
|  | `EVERS` | Shipping Instructions | CHAR | 2 | 0 | * | EVERS |
|  | `EVERE` | Compliance with Shipping Instructions | CHAR | 2 | 0 | * | EVERE |
|  | `IMKEY` | Internal Key for Real Estate Object | CHAR | 8 | 0 | — | IMKEY |
|  | `KSTRG` | Cost Object | CHAR | 12 | 0 | * | KSTRG |
|  | `PAOBJNR` | Profitability Segment Number (CO-PA) | NUMC | 10 | 0 | — | RKEOBJNR |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |
|  | `PS_PSP_PNR` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | * | PS_PSP_PNR |
|  | `NPLNR` | Network Number for Account Assignment | CHAR | 12 | 0 | * | NPLNR |
|  | `AUFPL` | Routing number of operations in the order | NUMC | 10 | 0 | — | CO_AUFPL |
|  | `APLZL` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `AUFPS` | Order item number | NUMC | 4 | 0 | — | CO_POSNR |
|  | `VPTNR` | Partner account number | CHAR | 10 | 0 | * | JV_PART |
|  | `FIPOS` | Commitment Item | CHAR | 14 | 0 | * | FIPOS |
|  | `SAKTO` | G/L Account Number | CHAR | 10 | 0 | — | SAKNR |
|  | `XWSBR` | Reversal of GR allowed for GR-based IV despite invoice | CHAR | 1 | 0 | — | XWSBR |
|  | `EMLIF` | Supplier to be Supplied/Who is to Receive Delivery | CHAR | 10 | 0 | * | EMLIF |
|  | `AKTNR` | Promotion | CHAR | 10 | 0 | * | WAKTION |
|  | `ZEKKN` | Sequential Number of Account Assignment | NUMC | 2 | 0 | — | DZEKKN |
|  | `CUOBJ_CH` | Internal object number of the batch classification | NUMC | 18 | 0 | — | CUOBJ_CH |
|  | `PPRCTR` | Partner Profit Center | CHAR | 10 | 0 | * | PPRCTR |
|  | `RSART` | Record type | CHAR | 1 | 0 | — | RSART |
|  | `GEBER` | Fund | CHAR | 10 | 0 | * | BP_GEBER |
|  | `FISTL` | Funds Center | CHAR | 16 | 0 | * | FISTL |
|  | `BUSTM` | Posting string for quantities | CHAR | 4 | 0 | — | BUSTM |
|  | `BUSTW` | Posting String for Values | CHAR | 4 | 0 | — | BUSTW |
|  | `VPRSV` | Price control indicator | CHAR | 1 | 0 | — | VPRSV |
|  | `FKBER` | Functional Area | CHAR | 16 | 0 | * | FKBER |
|  | `XBEAU` | Purchase order created at time of goods receipt | CHAR | 1 | 0 | — | XBEAU |
|  | `QINSPST` | Status of Goods Receipt Inspection | CHAR | 1 | 0 | — | QINSPST |
|  | `MWSKZ` | Tax on sales/purchases code | CHAR | 2 | 0 | * | MWSKZ |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | * | TXJCD |
|  | `EMATN` | Material number corresponding to manufacturer part number | CHAR | 40 | 0 | * | EMATN |
|  | `J_1AGIRUPD` | Goods issue revaluation performed | CHAR | 1 | 0 | — | J_1AGIRUPD |
|  | `VKMWS` | Tax on sales/purchases code | CHAR | 2 | 0 | * | MWSKZ |
|  | `BERKZ` | Material Staging Indicator for Production Supply | CHAR | 1 | 0 | — | BERKZ |
|  | `XWOFF` | Calculation of val. open | CHAR | 1 | 0 | — | XWOFF |
|  | `BEMOT` | Accounting Indicator | CHAR | 2 | 0 | * | BEMOT |
|  | `PRZNR` | Business Process | CHAR | 12 | 0 | * | CO_PRZNR |
|  | `LLIEF` | Goods Supplier | CHAR | 10 | 0 | * | LLIEF |
|  | `LSTAR` | Activity Type | CHAR | 6 | 0 | — | LSTAR |
|  | `XOBEW` | Vendor Stock Valuation Indicator | CHAR | 1 | 0 | — | XOBEW |
|  | `GRANT_NBR` | Grant | CHAR | 20 | 0 | — | GM_GRANT_NBR |
|  | `ZUSTD_T156M` | Stock Type Modification (Read from Table T156M) | CHAR | 1 | 0 | — | BAMOK_MSEG |
|  | `SPE_GTS_STOCK_TY` | GTS Stock Type | CHAR | 1 | 0 | — | /SPE/GTS_STOCK_TYPE |
|  | `KBLNR` | Document Number for Earmarked Funds | CHAR | 10 | 0 | * | KBLNR_FI |
|  | `KBLPOS` | Earmarked Funds: Document Item | NUMC | 3 | 0 | * | KBLPOS |
|  | `XMACC` | Multiple Account Assignment | CHAR | 1 | 0 | — | XMACC |
|  | `UMMAB` | Receiving/Issuing Material | CHAR | 40 | 0 | * | UMMAT |
|  | `UMBAR` | Valuation Type of Transfer Batch | CHAR | 10 | 0 | * | UMBAR |
|  | `UMWRK` | Plant | CHAR | 4 | 0 | — | WERKS_D |
|  | `UMSOK` | Special Stock Indicator | CHAR | 1 | 0 | * | SOBKZ |
|  | `SGT_SCAT` | Stock Segment | CHAR | 40 | 0 | — | SGT_SCAT |
|  | `SGT_UMSCAT` | Receiving/Issuing Stock Segment | CHAR | 40 | 0 | — | SGT_UMSCAT |
|  | `SGT_RCAT` | Requirement Segment | CHAR | 40 | 0 | — | SGT_RCAT |
|  | `DISUB_OWNER` | Account Number of Supplier | CHAR | 10 | 0 | — | LIFNR |
|  | `COMPL_MARK` | Completed indicator | CHAR | 1 | 0 | — | COMPL_MARK |
|  | `FZGLS_MARK` | Do Not Adjust Cumulative Received Quantity | CHAR | 1 | 0 | — | FZGLS |
|  | `ETANP_MARK` | Adjust Open Quantity in Scheduling Agreement Item | CHAR | 1 | 0 | — | ETANP |
|  | `POPUP_MARK` | Display Dialog Box | CHAR | 1 | 0 | — | POPUP |
|  | `XSAUT` | Create serial number automatically | CHAR | 1 | 0 | — | XSAUT |
|  | `SERVICEPERFORMER` | Service Performer | CHAR | 10 | 0 | * | SERVICEPERFORMER |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `KNTTP_GR` | Account Assignment Category | CHAR | 1 | 0 | * | KNTTP |
|  | `WORK_ITEM_ID` | Work Item ID | CHAR | 10 | 0 | — | /CPD/PFP_WORKITEM_ID |
|  | `FBUDA` | Date on which services are rendered | DATS | 8 | 0 | — | FBUDA |
|  | `DUMMY_INCL_EEW_COBL` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `FSH_SEASON_YEAR` | Season Year | CHAR | 4 | 0 | — | FSH_SAISJ |
|  | `FSH_SEASON` | Season | CHAR | 10 | 0 | — | FSH_SAISO |
|  | `FSH_COLLECTION` | Fashion Collection | CHAR | 10 | 0 | * | FSH_COLLECTION |
|  | `FSH_THEME` | Fashion Theme | CHAR | 10 | 0 | — | FSH_THEME |
|  | `WRF_CHARSTC1` | Characteristic Value 1 | CHAR | 18 | 0 | — | WRF_CHARSTC1 |
|  | `WRF_CHARSTC2` | Characteristic Value 2 | CHAR | 18 | 0 | — | WRF_CHARSTC2 |
|  | `WRF_CHARSTC3` | Characteristic Value 3 | CHAR | 18 | 0 | — | WRF_CHARSTC3 |
|  | `DUMMY_MATDOC_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `OINAVNW` | Non-deductible input tax | CURR | 13 | 2 | — | NAVNW |
|  | `OICONDCOD` | Joint Venture Indicator (Condition Key) | CHAR | 2 | 0 | * | JV_CONDCOD |
|  | `CONDI` | Joint Venture Indicator (Condition Key) | CHAR | 2 | 0 | * | JV_CONDCOD |
|  | `ASS_PSPNR` | Assigned Operative WBS Element | NUMC | 8 | 0 | — | PMMO_ASSIGNED_PS_POSNR_D |
|  | `BLART` | Document Type | CHAR | 2 | 0 | * | BLART |
|  | `BLAUM` | Document type of revaluation document | CHAR | 2 | 0 | * | BLAUM |
|  | `TCODE` | Undefined range (can be used for patch levels) | CHAR | 4 | 0 | — | CHAR4 |
|  | `BKTXT` | Document Header Text | CHAR | 25 | 0 | — | BKTXT |
|  | `FRATH` | Unplanned delivery costs | CURR | 13 | 2 | — | FRATH |
|  | `FRBNR` | Number of Bill of Lading at Time of Goods Receipt | CHAR | 16 | 0 | — | FRBNR1 |
|  | `WEVER` | Version for Printing GR/GI Slip | CHAR | 1 | 0 | — | WEVER |
|  | `XABLN` | Goods Receipt/Issue Slip Number | CHAR | 10 | 0 | — | XABLN |
|  | `AWSYS` | Logical System | CHAR | 10 | 0 | * | LOGSYSTEM |
|  | `BLA2D` | Doc. type for additional doc. in purchase account management | CHAR | 2 | 0 | * | BLA2D |
|  | `BFWMS` | Control posting for external WMS | CHAR | 1 | 0 | — | BFWMS |
|  | `VGART` | Transaction/Event Type | CHAR | 2 | 0 | * | VGART |
|  | `USNAM` | User Name | CHAR | 12 | 0 | * | USNAM |
|  | `TCODE2` | Transaction Code | CHAR | 20 | 0 | * | TCODE |
|  | `EXNUM` | Number of foreign trade data in MM and SD documents | CHAR | 10 | 0 | — | EXNUM |
|  | `GTS_CUSREF_NO` | Customs Reference Number for Scrapping | CHAR | 35 | 0 | — | /SAPSLL/SCREF_SPI |
|  | `FLS_RSTO` | Store Return with Inbound and Outbound Delivery | CHAR | 1 | 0 | — | FLS_RSTO |
|  | `MSR_ACTIVE` | Advanced Returns Management Active | CHAR | 1 | 0 | — | MSR_ACTIVE |
|  | `XCOMPL` | Single-Character Flag | CHAR | 1 | 0 | — | CHAR1 |
|  | `KNUMV` | Number of the Document Condition | CHAR | 10 | 0 | — | KNUMV |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `XPRINT` | Print via Output Control | CHAR | 1 | 0 | — | XNAPR |
|  | `LMBMV` | Under/Overdelivery | CHAR | 1 | 0 | — | LMBMV |
|  | `PABPM` | Percentage variance in order price unit | DEC | 4 | 2 | — | PABPM |
|  | `XFMAT` | Material is a missing part | CHAR | 1 | 0 | — | XFMAT |
|  | `KNBDR` | Print kanban card | CHAR | 1 | 0 | — | KNBDR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
