# ACDOCA — SAP S/4HANA 表结构

> ACDOCA stores line item details for various accounting entries, integrating data from financial accounting (FI), controlling (CO), asset accounting (AA), material ledger (ML), and profitability analysis (CO-PA). The table captures a wide range of attributes for each financial transaction

- **字段总数**: 492
- **主键字段**: 6
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: S/4HANA 通用日记账，替代 ECC 的 BSEG+COEP 等多表拆分

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `RCLNT` | Client | CLNT | 3 |
| 2 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 |
| 3 | `RBUKRS` | Company Code | CHAR | 4 |
| 4 | `GJAHR` | Fiscal Year | NUMC | 4 |
| 5 | `BELNR` | Document Number of an Accounting Document | CHAR | 10 |
| 6 | `DOCLN` | Six-Character Posting Item for Ledger | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `RCLNT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 | 0 | FINSC_LEDGER | FINS_LEDGER |
| 🔑 | `RBUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
| 🔑 | `BELNR` | Document Number of an Accounting Document | CHAR | 10 | 0 | — | BELNR_D |
| 🔑 | `DOCLN` | Six-Character Posting Item for Ledger | CHAR | 6 | 0 | — | DOCLN6 |
|  | `RYEAR` | General Ledger Fiscal Year | NUMC | 4 | 0 | — | GJAHR_POS |
|  | `DOCNR_LD` | Ledger specific Accounting Document Number | CHAR | 10 | 0 | — | FINS_DOCNR_LD |
|  | `RRCTY` | Record Type | CHAR | 1 | 0 | — | RRCTY |
|  | `RMVCT` | Transaction type | CHAR | 3 | 0 | T856 | RMVCT |
|  | `VORGN` | Transaction Type for General Ledger | CHAR | 4 | 0 | — | VORGN |
|  | `VRGNG` | CO Business Transaction | CHAR | 4 | 0 | TJ01 | CO_VORGANG |
|  | `BTTYPE` | Business Transaction Category | CHAR | 4 | 0 | FINSC_BTTYPE | FINS_BTTYPE |
|  | `CBTTYPE` | Business Transaction Type | CHAR | 4 | 0 | FINSC_CUSTBTTYPE | FINS_CUSTBTTYPE |
|  | `CLOSINGSTEP` | Closing step | NUMC | 3 | 0 | FINSC_CLSNGSTEP | FINS_CLOSINGSTEP |
|  | `AWTYP` | Reference procedure | CHAR | 5 | 0 | TTYP | AWTYP |
|  | `AWSYS` | Logical system of source document | CHAR | 10 | 0 | TBDLS | AWSYS |
|  | `AWORG` | Reference Organizational Units | CHAR | 10 | 0 | — | AWORG |
|  | `AWREF` | Reference document number | CHAR | 10 | 0 | — | AWREF |
|  | `AWITEM` | Reference Document Line Item | NUMC | 6 | 0 | — | FINS_AWITEM |
|  | `AWITGRP` | Group of Reference Document Line Items | NUMC | 6 | 0 | — | FINS_AWITGRP |
|  | `SUBTA` | Partial Document to be balanced to zero | NUMC | 6 | 0 | — | FINS_SUBTA |
|  | `XREVERSING` | Indicator: Item is Reversing Another Item | CHAR | 1 | 0 | — | FINS_XREVERSING |
|  | `XREVERSED` | Indicator: Item is Reversed | CHAR | 1 | 0 | — | FINS_XREVERSED |
|  | `XTRUEREV` | Indicator: True reversal (i.e. cancellation) | CHAR | 1 | 0 | — | FINS_XTRUEREV |
|  | `AWTYP_REV` | Reversal: Reference Transaction of Document to Be Reversed | CHAR | 5 | 0 | TTYP | AWTYP_REV |
|  | `AWORG_REV` | Reversal: Reference Organizations of Document to Be Reversed | CHAR | 10 | 0 | — | AWORG_REV |
|  | `AWREF_REV` | Reversal: Reference Document No. of Document to Be Reversed | CHAR | 10 | 0 | — | AWREF_REV |
|  | `AWITEM_REV` | Reversal: Reference Doc. Line Itm of Document to Be Reversed | NUMC | 6 | 0 | — | AWITEM_REV |
|  | `SUBTA_REV` | Reversal: Partial Document to be balanced to zero | NUMC | 6 | 0 | — | FINS_SUBTA_REV |
|  | `XSETTLING` | Indicator: Item is Settling or Transferring Another Item | CHAR | 1 | 0 | — | FINS_XSETTLING |
|  | `XSETTLED` | Indicator: Line Item is Settled or Transferred | CHAR | 1 | 0 | — | FINS_XSETTLED |
|  | `PREC_AWTYP` | Preceding Document Reference Transaction | CHAR | 5 | 0 | TTYP | FINS_PREC_AWTYP |
|  | `PREC_AWSYS` | Logical System of Preceding Reference Document | CHAR | 10 | 0 | TBDLS | FINS_PREC_AWSYS |
|  | `PREC_AWORG` | Preceding Document Reference Organizational Units | CHAR | 10 | 0 | — | FINS_PREC_AWORG |
|  | `PREC_AWREF` | Preceding Document Reference Document Number | CHAR | 10 | 0 | — | FINS_PREC_AWREF |
|  | `PREC_AWITEM` | Preceding Reference Document Line Item | NUMC | 6 | 0 | — | FINS_PREC_AWITEM |
|  | `PREC_SUBTA` | Preceding Partial Document to be balanced to zero | NUMC | 6 | 0 | — | FINS_PREC_SUBTA |
|  | `PREC_AWMULT` | ID of multiple Preceding Document References | RAW | 16 | 0 | — | FINS_PREC_AWMULT_UUID |
|  | `PREC_BUKRS` | Preceding Journal Entry Company Code | CHAR | 4 | 0 | T001 | FINS_PREC_BUKRS |
|  | `PREC_GJAHR` | Preceding Journal Entry Fiscal Year | NUMC | 4 | 0 | — | FINS_PREC_GJAHR |
|  | `PREC_BELNR` | Preceding Journal Entry Document Number | CHAR | 10 | 0 | — | FINS_PREC_BELNR |
|  | `PREC_DOCLN` | Preceding Journal Entry Line Item | CHAR | 6 | 0 | — | FINS_PREC_DOCLN |
|  | `XSECONDARY` | Secondary journal entry | CHAR | 1 | 0 | — | FINS_SECONDARY_ENTRY |
|  | `CLOSING_RUN_ID` | UUID of Financial Closing Run | RAW | 16 | 0 | — | CLS_RUN_ID |
|  | `ORGL_CHANGE` | Organizational Change | CHAR | 10 | 0 | FINOC_ORGLCHG | FINOC_ORGL_CHANGE |
|  | `SRC_AWTYP` | Source Document Type | CHAR | 5 | 0 | TTYP | FINS_SRC_AWTYP |
|  | `SRC_AWSYS` | Source Document System | CHAR | 10 | 0 | TBDLS | FINS_SRC_AWSYS |
|  | `SRC_AWORG` | Organizational Unit of Source Document | CHAR | 10 | 0 | — | FINS_SRC_AWORG |
|  | `SRC_AWREF` | Source Document Number | CHAR | 10 | 0 | — | FINS_SRC_AWREF |
|  | `SRC_AWITEM` | Line Item in Source Document | NUMC | 6 | 0 | — | FINS_SRC_AWITEM |
|  | `SRC_AWSUBIT` | Subitem in Source Document | NUMC | 6 | 0 | — | FINS_SRC_AWSUBIT |
|  | `XCOMMITMENT` | Indicator: Commitment | CHAR | 1 | 0 | — | FINS_XCOMMITMENT |
|  | `OBS_REASON` | Reason why this item is obsolete | CHAR | 1 | 0 | — | FINS_OBSOLETE_ITEM_REASON |
|  | `RTCUR` | Balance Transaction Currency | CUKY | 5 | 0 | TCURC | FINS_CURRT |
|  | `RWCUR` | Transaction Currency | CUKY | 5 | 0 | TCURC | FINS_CURRW |
|  | `RHCUR` | Company Code Currency | CUKY | 5 | 0 | TCURC | FINS_CURRH |
|  | `RKCUR` | Global Currency | CUKY | 5 | 0 | TCURC | FINS_CURRK |
|  | `RFCCUR` | Functional Currency | CUKY | 5 | 0 | TCURC | FINS_CURRFC |
|  | `ROCUR` | Freely Defined Currency 1 | CUKY | 5 | 0 | TCURC | FINS_CURR1 |
|  | `RVCUR` | Freely Defined Currency 2 | CUKY | 5 | 0 | TCURC | FINS_CURR2 |
|  | `RBCUR` | Freely Defined Currency 3 | CUKY | 5 | 0 | TCURC | FINS_CURR3 |
|  | `RCCUR` | Freely Defined Currency 4 | CUKY | 5 | 0 | TCURC | FINS_CURR4 |
|  | `RDCUR` | Freely Defined Currency 5 | CUKY | 5 | 0 | TCURC | FINS_CURR5 |
|  | `RECUR` | Freely Defined Currency 6 | CUKY | 5 | 0 | TCURC | FINS_CURR6 |
|  | `RFCUR` | Freely Defined Currency 7 | CUKY | 5 | 0 | TCURC | FINS_CURR7 |
|  | `RGCUR` | Freely Defined Currency 8 | CUKY | 5 | 0 | TCURC | FINS_CURR8 |
|  | `RCO_OCUR` | CO Object Currency | CUKY | 5 | 0 | TCURC | FINS_CO_OCUR |
|  | `RGM_OCUR` | Grant currency | CUKY | 5 | 0 | * | GM_GRANT_CURRENCY |
|  | `RUNIT` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `RVUNIT` | Unit of Measure for Valuation Quantity | UNIT | 3 | 0 | T006 | RVUNIT |
|  | `RRUNIT` | Unit of Measure for Reference Quantity | UNIT | 3 | 0 | T006 | RRUNIT |
|  | `RMSL_TYPE` | Quantity Type Code of the Reference Quantity | CHAR | 1 | 0 | — | FINS_RMSL_QTY_TYPE_CODE |
|  | `RIUNIT` | Unit of Measure for Inventory Quantity | UNIT | 3 | 0 | T006 | FINS_RIUNIT |
|  | `QUNIT1` | Additional Unit of Measure 1 | UNIT | 3 | 0 | T006 | FCO_QUNIT1 |
|  | `QUNIT2` | Additional Unit of Measure 2 | UNIT | 3 | 0 | T006 | FCO_QUNIT2 |
|  | `QUNIT3` | Additional Unit of Measure 3 | UNIT | 3 | 0 | T006 | FCO_QUNIT3 |
|  | `CO_MEINH` | Unit of Measure for CO Valuation Quantity | UNIT | 3 | 0 | * | FCO_MEINH |
|  | `RACCT` | Account Number | CHAR | 10 | 0 | SKB1 | RACCT |
|  | `RCNTR` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | CEPC | PRCTR |
|  | `RFAREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `RBUSA` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_SEGMENT |
|  | `SCNTR` | Sender cost center | CHAR | 10 | 0 | CSKS | SKOST |
|  | `PPRCTR` | Partner Profit Center | CHAR | 10 | 0 | CEPC | PPRCTR |
|  | `SFAREA` | Partner Functional Area | CHAR | 16 | 0 | TFKB | SFKBER |
|  | `SBUSA` | Trading partner's business area | CHAR | 4 | 0 | TGSB | PARGB |
|  | `RASSC` | Company ID of Trading Partner | CHAR | 6 | 0 | T880 | RASSC |
|  | `PSEGMENT` | Partner Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_PSEGMENT |
|  | `TSL` | Amount in Balance Transaction Currency | CURR | 23 | 2 | — | FINS_VTCUR12 |
|  | `WSL` | Amount in Transaction Currency | CURR | 23 | 2 | — | FINS_VWCUR12 |
|  | `WSL2` | Group Valuation Amount in Transaction Currency | CURR | 23 | 2 | — | FINS_VWCUR12_2 |
|  | `WSL3` | Profit-Center Valuation Amount in Transaction Currency | CURR | 23 | 2 | — | FINS_VWCUR12_3 |
|  | `HSL` | Amount in Company Code Currency | CURR | 23 | 2 | — | FINS_VHCUR12 |
|  | `KSL` | Amount in Global Currency | CURR | 23 | 2 | — | FINS_VKCUR12 |
|  | `FCSL` | Amount in Functional Currency | CURR | 23 | 2 | — | FINS_VFCCUR12 |
|  | `OSL` | Amount in Freely Defined Currency 1 | CURR | 23 | 2 | — | FINS_VOCUR12 |
|  | `VSL` | Amount in Freely Defined Currency 2 | CURR | 23 | 2 | — | FINS_VVCUR12 |
|  | `BSL` | Amount in Freely Defined Currency 3 | CURR | 23 | 2 | — | FINS_VBCUR12 |
|  | `CSL` | Amount in Freely Defined Currency 4 | CURR | 23 | 2 | — | FINS_VCCUR12 |
|  | `DSL` | Amount in Freely Defined Currency 5 | CURR | 23 | 2 | — | FINS_VDCUR12 |
|  | `ESL` | Amount in Freely Defined Currency 6 | CURR | 23 | 2 | — | FINS_VECUR12 |
|  | `FSL` | Amount in Freely Defined Currency 7 | CURR | 23 | 2 | — | FINS_VFCUR12 |
|  | `GSL` | Amount in Freely Defined Currency 8 | CURR | 23 | 2 | — | FINS_VGCUR12 |
|  | `KFSL` | Fixed Amount in Global Currency | CURR | 23 | 2 | — | FINS_VGCUR12_FIX |
|  | `KFSL2` | Group Valuation Fixed Amount in Global Currency | CURR | 23 | 2 | — | FINS_VGCUR12_FIX2 |
|  | `KFSL3` | PrCtr Valuation Fixed Amount in Global Currency | CURR | 23 | 2 | — | FINS_VGCUR12_FIX3 |
|  | `PSL` | Total Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPCUR12 |
|  | `PSL2` | Group Valuation Total Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPCUR12_2 |
|  | `PSL3` | PrCtr Valuation Total Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPCUR12_3 |
|  | `PFSL` | Fixed Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPFCUR12 |
|  | `PFSL2` | Group Valuation Fixed Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPFCUR12_2 |
|  | `PFSL3` | PrCtr Valuation Fixed Price Variance in Global Currency | CURR | 23 | 2 | — | FINS_VPFCUR12_3 |
|  | `CO_OSL` | Amount in CO Object Currency | CURR | 23 | 2 | — | FINS_VCO_OCUR12 |
|  | `GM_OSL` | Grant Amount in Grant Currency | CURR | 23 | 2 | — | GM_GRANT_AMOUNT |
|  | `HSLALT` | Alternative Value in Local Currency | CURR | 23 | 2 | — | MLHSLALT |
|  | `KSLALT` | Alternative Value in Group Currency | CURR | 23 | 2 | — | MLKSLALT |
|  | `OSLALT` | Alternative Value in Freely Defined Currency 1 | CURR | 23 | 2 | — | MLOSLALT |
|  | `VSLALT` | Alternative Value in Freely Defined Currency 2 | CURR | 23 | 2 | — | ML4SLALT |
|  | `BSLALT` | Alternative Value in Freely Defined Currency 3 | CURR | 23 | 2 | — | MLBSLALT |
|  | `CSLALT` | Alternative Value in Freely Defined Currency 4 | CURR | 23 | 2 | — | MLCSLALT |
|  | `DSLALT` | Alternative Value in Freely Defined Currency 5 | CURR | 23 | 2 | — | MLDSLALT |
|  | `ESLALT` | Alternative Value in Freely Defined Currency 6 | CURR | 23 | 2 | — | MLESLALT |
|  | `FSLALT` | Alternative Value in Freely Defined Currency 7 | CURR | 23 | 2 | — | MLFSLALT |
|  | `GSLALT` | Alternative Value in Freely Defined Currency 8 | CURR | 23 | 2 | — | MLGSLALT |
|  | `HSLEXT` | External Value in Local Currency | CURR | 23 | 2 | — | MLHSLEXT |
|  | `KSLEXT` | External Value in Group Currency | CURR | 23 | 2 | — | MLKSLEXT |
|  | `OSLEXT` | External Value in Freely Defined Currency 1 | CURR | 23 | 2 | — | MLOSLEXT |
|  | `VSLEXT` | External Value in Freely Defined Currency 2 | CURR | 23 | 2 | — | ML4SLEXT |
|  | `BSLEXT` | External Value in Freely Defined Currency 3 | CURR | 23 | 2 | — | MLBSLEXT |
|  | `CSLEXT` | External Value in Freely Defined Currency 4 | CURR | 23 | 2 | — | MLCSLEXT |
|  | `DSLEXT` | External Value in Freely Defined Currency 5 | CURR | 23 | 2 | — | MLDSLEXT |
|  | `ESLEXT` | External Value in Freely Defined Currency 6 | CURR | 23 | 2 | — | MLESLEXT |
|  | `FSLEXT` | External Value in Freely Defined Currency 7 | CURR | 23 | 2 | — | MLFSLEXT |
|  | `GSLEXT` | External Value in Freely Defined Currency 8 | CURR | 23 | 2 | — | MLGSLEXT |
|  | `HVKWRT` | Value at Sales Price in Local Currency | CURR | 23 | 2 | — | MLHVKWRT |
|  | `MSL` | Quantity | QUAN | 23 | 3 | — | QUAN1_12 |
|  | `MFSL` | Fixed quantity | QUAN | 23 | 3 | — | QUAN1_12_FIX |
|  | `VMSL` | Valuation quantity | QUAN | 23 | 3 | — | VQUAN1_12 |
|  | `VMFSL` | Fixed valuation quantity | QUAN | 23 | 3 | — | VQUAN1_12_FIX |
|  | `RMSL` | Reference quantity | QUAN | 23 | 3 | — | RQUAN1_12 |
|  | `QUANT1` | Additional Quantity 1 | QUAN | 23 | 3 | — | FCO_QUAN1_L |
|  | `QUANT2` | Additional Quantity 2 | QUAN | 23 | 3 | — | FCO_QUAN2_L |
|  | `QUANT3` | Additional Quantity 3 | QUAN | 23 | 3 | — | FCO_QUAN3_L |
|  | `CO_MEGBTR` | CO Valuation Quantity | QUAN | 23 | 3 | — | FCO_MEGBTR |
|  | `CO_MEFBTR` | CO Valuation Quantity Fix | QUAN | 23 | 3 | — | FCO_MEFBTR |
|  | `HSALK3` | Inventory Value in Local Currency | CURR | 23 | 2 | — | MLHSALK3 |
|  | `KSALK3` | Inventory Value in Group Currency | CURR | 23 | 2 | — | MLKSALK3 |
|  | `OSALK3` | Inventory Value in Freely Defined Currency 1 | CURR | 23 | 2 | — | MLOSALK3 |
|  | `VSALK3` | Inventory Value in Freely Defined Currency 2 | CURR | 23 | 2 | — | ML4SALK3 |
|  | `HSALKV` | Alternative Inventory Value in Local Currency | CURR | 23 | 2 | — | MLHSALKV |
|  | `KSALKV` | Alternative Inventory Value in Group Currency | CURR | 23 | 2 | — | MLKSALKV |
|  | `OSALKV` | Alternative Inventory Value in Freely Defined Currency 1 | CURR | 23 | 2 | — | MLOSALKV |
|  | `VSALKV` | Alternative Inventory Value  in Freely Defined Currency 2 | CURR | 23 | 2 | — | ML4SALKV |
|  | `HPVPRS` | Moving Average Price in Local Currency | CURR | 23 | 2 | — | MLHPVPRS |
|  | `KPVPRS` | Moving Average Price in Group Currency | CURR | 23 | 2 | — | MLKPVPRS |
|  | `OPVPRS` | Moving Average Price in Another Currency | CURR | 23 | 2 | — | MLOPVPRS |
|  | `VPVPRS` | Moving Average Price in Fourth Currency | CURR | 23 | 2 | — | ML4PVPRS |
|  | `HSTPRS` | Standard Price in Local Currency | CURR | 23 | 2 | — | MLHSTPRS |
|  | `KSTPRS` | Standard Price in Group Currency | CURR | 23 | 2 | — | MLKSTPRS |
|  | `OSTPRS` | Standard Price in Another Currency | CURR | 23 | 2 | — | MLOSTPRS |
|  | `VSTPRS` | Standard Price in Fourth Currency | CURR | 23 | 2 | — | ML4STPRS |
|  | `HVKSAL` | Inventory Value at Sales Price in Local Currency | CURR | 23 | 2 | — | MLHVKSAL |
|  | `LBKUM` | Inventory Quantity | QUAN | 23 | 3 | — | MLLBKUM |
|  | `DRCRK` | Debit/Credit Indicator | CHAR | 1 | 0 | — | SHKZG |
|  | `POPER` | Posting period | NUMC | 3 | 0 | — | POPER |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | T009 | PERIV |
|  | `FISCYEARPER` | Period/Year | NUMC | 7 | 0 | — | JAHRPER |
|  | `BUDAT` | Posting Date in the Document | DATS | 8 | 0 | — | BUDAT |
|  | `BLDAT` | Document Date in Document | DATS | 8 | 0 | — | BLDAT |
|  | `BLART` | Document Type | CHAR | 2 | 0 | T003 | BLART |
|  | `BUZEI` | Number of Line Item Within Accounting Document | NUMC | 3 | 0 | — | BUZEI |
|  | `ZUONR` | Assignment number | CHAR | 18 | 0 | — | DZUONR |
|  | `BSCHL` | Posting Key | CHAR | 2 | 0 | TBSL | BSCHL |
|  | `BSTAT` | Document Status | CHAR | 1 | 0 | — | BSTAT_D |
|  | `LINETYPE` | Item Category | CHAR | 5 | 0 | T8G02 | LINETYPE |
|  | `KTOSL` | Transaction Key | CHAR | 3 | 0 | — | KTOSL |
|  | `SLALITTYPE` | Subledger-Specific Line Item Type | NUMC | 5 | 0 | FINSTS_SLALITTY | SLALITTYPE |
|  | `XSPLITMOD` | Item Changed by Document Splitting | CHAR | 1 | 0 | — | XSPLITMOD |
|  | `USNAM` | User Name | CHAR | 12 | 0 | * | USNAM |
|  | `TIMESTAMP` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |
|  | `EPRCTR` | Partner profit center for elimination of internal business | CHAR | 10 | 0 | CEPC | EPRCTR |
|  | `RHOART` | Type of origin object (EC-PCA) | NUMC | 2 | 0 | — | HOART |
|  | `GLACCOUNT_TYPE` | Type of a General Ledger Account | CHAR | 1 | 0 | — | GLACCOUNT_TYPE |
|  | `KTOPL` | Chart of Accounts | CHAR | 4 | 0 | T004 | KTOPL |
|  | `LOKKT` | Alternative Account Number in Company Code | CHAR | 10 | 0 | SKA1 | ALTKT_SKB1 |
|  | `KTOP2` | Alternative Chart of Accounts | CHAR | 4 | 0 | T004 | KTOP2 |
|  | `RBUNIT` | Consolidation Unit | CHAR | 18 | 0 | FINCS_BUNIT | FINCS_MD_BUNIT |
|  | `RBUPTR` | Partner Consolidation Unit | CHAR | 18 | 0 | FINCS_BUNIT | FINCS_MD_BUPTR |
|  | `RCOMP` | Company | CHAR | 6 | 0 | T880 | RCOMP_D |
|  | `RITCLG` | Consolidation Chart of Accounts | CHAR | 2 | 0 | TF120 | FC_ITCLG |
|  | `RITEM` | Financial Statement Item | CHAR | 10 | 0 | FINCS_FSITEM | FINCS_FSI_ITEM |
|  | `SITYP` | Subitem Category | CHAR | 3 | 0 | TF110 | FC_SITYP |
|  | `SUBIT` | Subitem | CHAR | 10 | 0 | TF115 | FC_SITEM |
|  | `REBZG` | Document No. of the Invoice to Which the Transaction Belongs | CHAR | 10 | 0 | — | REBZG |
|  | `REBZJ` | Fiscal Year of the Relevant Invoice (for Credit Memo) | NUMC | 4 | 0 | — | REBZJ |
|  | `REBZZ` | Line Item in the Relevant Invoice | NUMC | 3 | 0 | — | REBZZ |
|  | `REBZT` | Follow-On Document Type | CHAR | 1 | 0 | — | REBZT |
|  | `RBEST` | Category of Reference Purchase Order | NUMC | 3 | 0 | — | CO_RBEST |
|  | `EBELN_LOGSYS` | Logical System of Purchasing Document | CHAR | 10 | 0 | * | EBELN_LOGSYS |
|  | `EBELN` | Purchasing Document Number | CHAR | 10 | 0 | EKKO | EBELN |
|  | `EBELP` | Item Number of Purchasing Document | NUMC | 5 | 0 | EKPO | EBELP |
|  | `ZEKKN` | Sequential Number of Account Assignment | NUMC | 2 | 0 | — | DZEKKN |
|  | `SGTXT` | Item Text | CHAR | 50 | 0 | — | SGTXT |
|  | `KDAUF` | Sales Order Number | CHAR | 10 | 0 | * | KDAUF |
|  | `KDPOS` | Item number in Sales Order | NUMC | 6 | 0 | — | KDPOS |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `KUNNR` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNNR |
|  | `FBUDA` | Date on which services are rendered | DATS | 8 | 0 | — | FBUDA |
|  | `PEROP_BEG` | Billing Period of Performance Start Date | DATS | 8 | 0 | — | FM_PEROP_FI_LOW |
|  | `PEROP_END` | Billing Period of Performance End Date | DATS | 8 | 0 | — | FM_PEROP_FI_HIGH |
|  | `COCO_NUM` | Condition Contract | CHAR | 10 | 0 | — | WCB_COCO_NUM |
|  | `WWERT` | Translation date | DATS | 8 | 0 | — | WWERT_D |
|  | `PRCTR_DRVTN_SOURCE_TYPE` | Profit Center Derivation Source Type | CHAR | 2 | 0 | — | FINOC_PRCTR_DRVTN_SOURCE_TYPE |
|  | `KOART` | Account type | CHAR | 1 | 0 | — | KOART |
|  | `UMSKZ` | Special G/L Indicator | CHAR | 1 | 0 | T074U | UMSKZ |
|  | `TAX_COUNTRY` | Tax Reporting Country/Region | CHAR | 3 | 0 | — | FOT_TAX_COUNTRY |
|  | `MWSKZ` | Tax on sales/purchases code | CHAR | 2 | 0 | T007A | MWSKZ |
|  | `HBKID` | Short Key for a House Bank | CHAR | 5 | 0 | T012 | HBKID |
|  | `HKTID` | ID for Account Details | CHAR | 5 | 0 | T012K | HKTID |
|  | `VALUT` | Value date | DATS | 8 | 0 | — | VALUT |
|  | `XOPVW` | Indicator: Open Item Management? | CHAR | 1 | 0 | — | XOPVW |
|  | `AUGDT` | Clearing Date | DATS | 8 | 0 | — | AUGDT |
|  | `AUGBL` | Document Number of the Clearing Document | CHAR | 10 | 0 | — | AUGBL |
|  | `AUGGJ` | Fiscal Year of Clearing Document | NUMC | 4 | 0 | — | AUGGJ |
|  | `AFABE` | Depreciation Area Real or Derived | NUMC | 2 | 0 | FAAV_DEPR_AREA | AFABER |
|  | `ANLN1` | Main Asset Number | CHAR | 12 | 0 | ANLH | ANLN1 |
|  | `ANLN2` | Asset Subnumber | CHAR | 4 | 0 | ANLA | ANLN2 |
|  | `BZDAT` | Asset Value Date | DATS | 8 | 0 | — | BZDAT |
|  | `ANBWA` | Asset Transaction Type | CHAR | 3 | 0 | TABW | ANBWA |
|  | `MOVCAT` | Transaction Type Category | CHAR | 2 | 0 | FAAI_MOVCAT | FAA_MOVCAT |
|  | `DEPR_PERIOD` | Posting Period of Depreciation | NUMC | 3 | 0 | — | PERAF |
|  | `ANLGR` | Group Asset | CHAR | 12 | 0 | ANLH | ANLGR |
|  | `ANLGR2` | Subnumber of Group Asset | CHAR | 4 | 0 | ANLA | ANLGR2 |
|  | `SETTLEMENT_RULE` | Distribution Rule Group | NUMC | 3 | 0 | — | BUREG |
|  | `ANLKL` | Asset Class | CHAR | 8 | 0 | ANKA | ANLKL |
|  | `KTOGR` | Account Determination | CHAR | 8 | 0 | T095A | KTOGR |
|  | `PANL1` | Main Number Partner Asset (Transfer) | CHAR | 12 | 0 | ANLH | PANL1 |
|  | `PANL2` | Partner Asset Subnumber (Transfer) | CHAR | 4 | 0 | ANLA | PANL2 |
|  | `ANLN2_PN` | Prima Nota Information for ASSET_SUBNO | CHAR | 4 | 0 | * | ANLN2_PN |
|  | `BWASL_PN` | Asset Transaction Type | CHAR | 3 | 0 | TABW | BWASL |
|  | `BZDAT_PN` | Prima Nota Information for BZDAT | DATS | 8 | 0 | — | BZDAT_PN |
|  | `UBZDT_PN` | Original Value Date of Transaction | DATS | 8 | 0 | — | UBZDT |
|  | `XVABG_PN` | Indicator: Post Complete Retirement | CHAR | 1 | 0 | — | XVABG |
|  | `ANBTR_PN` | Amount Posted | CURR | 23 | 2 | — | ANBTR |
|  | `PROZS_PN` | Asset Retirement: Percentage Rate | DEC | 5 | 2 | — | PROZS |
|  | `XMANPROPVAL_PN` | Indicator Proportional Values Entered Manually | CHAR | 1 | 0 | — | XMANPROPVAL |
|  | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | * | CK_KALNR |
|  | `VPRSV` | Price control indicator | CHAR | 1 | 0 | — | VPRSV |
|  | `MLAST` | Material Price Determination: Control | CHAR | 1 | 0 | — | CK_ML_ABST |
|  | `KZBWS` | Valuation of Special Stock | CHAR | 1 | 0 | — | MLKZBWS |
|  | `XOBEW` | Vendor Stock Valuation Indicator | CHAR | 1 | 0 | — | MLXOBEW |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | * | SOBKZ |
|  | `VTSTAMP` | Valuation Time Stamp | DEC | 21 | 7 | — | VTIMESTAMPL |
|  | `MAT_KDAUF` | Sales Document Number of Valuated Special Inventory | CHAR | 10 | 0 | — | MLMAT_KDAUF |
|  | `MAT_KDPOS` | Sales Document Item Number of Valuated Special Inventory | NUMC | 6 | 0 | — | MLMAT_KDPOS |
|  | `MAT_PSPNR` | WBS Element (internal) of Valuated Special Inventory | NUMC | 8 | 0 | * | MLMAT_PSPNR |
|  | `MAT_PS_POSID` | WBS Element (external) of Valuated Special Inventory | CHAR | 24 | 0 | — | MLMAT_PS_POSID |
|  | `MAT_LIFNR` | Supplier of Valuated Special Inventory | CHAR | 10 | 0 | — | MLMAT_LIFNR |
|  | `BWTAR` | Valuation Type | CHAR | 10 | 0 | T149D | BWTAR_D |
|  | `BWKEY` | Valuation area | CHAR | 4 | 0 | T001K | BWKEY |
|  | `HPEINH` | Price Unit in Local Currency | DEC | 5 | 0 | — | MLHPEINH |
|  | `KPEINH` | Price Unit in Group Currency | DEC | 5 | 0 | — | MLKPEINH |
|  | `OPEINH` | Price Unit in Another Currency | DEC | 5 | 0 | — | MLOPEINH |
|  | `VPEINH` | Price Unit in Fourth Currency | DEC | 5 | 0 | — | ML4PEINH |
|  | `MLPTYP` | Original Process Category | CHAR | 4 | 0 | CKMLMV009 | ML_PTYP_ORG |
|  | `MLCATEG` | Category in Material Update Structure | CHAR | 2 | 0 | — | ML_KATEGORIE |
|  | `QSBVALT` | Procurement Alternative/Process | NUMC | 12 | 0 | * | ML_QSBVALT |
|  | `QSPROCESS` | Production Process | NUMC | 12 | 0 | * | ML_QSPROCESS |
|  | `PERART` | Type of Period | CHAR | 2 | 0 | — | ML_PER_ART |
|  | `MLPOSNR` | Item in Material Ledger Document | NUMC | 6 | 0 | — | ML_MLPOS |
|  | `INV_MOV_CATEG` | Balance Sheet Valuation: Inventory Movement Category | CHAR | 1 | 0 | — | FBV_INV_MOV_CATEG |
|  | `BUKRS_SENDER` | Company Code in Sender System | CHAR | 4 | 0 | — | BUKRS_SENDER |
|  | `RACCT_SENDER` | General Ledger Account in Sender System | CHAR | 10 | 0 | — | RACCT_SENDER |
|  | `ACCAS_SENDER` | Account Assignment in Sender System | CHAR | 30 | 0 | — | ACCAS_SENDER |
|  | `ACCASTY_SENDER` | Account Assignment Type in Sender System | CHAR | 2 | 0 | TBO00 | ACCASTY_SENDER |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `HRKFT` | CO key subnumber | CHAR | 14 | 0 | COKEY | CO_SUBKEY |
|  | `HKGRP` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | TKKH1 | HRKFT |
|  | `PAROB1` | Partner object (always filled) | CHAR | 22 | 0 | ONR00 | PAROB1 |
|  | `PAROBSRC` | Source of PAROB: PAROB1 or type of partner object | CHAR | 1 | 0 | — | FINS_PAROB_SRC |
|  | `USPOB` | Source Object (Cost Center/Activity Type) | CHAR | 22 | 0 | ONR00 | USPOB |
|  | `CO_BELKZ` | CO Debit/Credit Indicator | CHAR | 1 | 0 | — | FINS_CO_BELKZ |
|  | `CO_BEKNZ` | Debit/Credit Indicator (Origin) | CHAR | 1 | 0 | — | FINS_CO_BEKNZ |
|  | `BELTP` | Debit Type | NUMC | 1 | 0 | — | BP_INOUT |
|  | `MUVFLG` | Indicator: Quantity Is Incomplete | NUMC | 1 | 0 | — | FCO_MUV_CODE |
|  | `GKONT` | Offsetting Account Number | CHAR | 10 | 0 | — | GKONT |
|  | `GKOAR` | Offsetting Account Type | CHAR | 1 | 0 | — | GKOAR |
|  | `ERLKZ` | Completion Indicator for Line Item | CHAR | 1 | 0 | — | KBLERLKZ |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `PAOBJNR` | Profitability Segment Number (CO-PA) | NUMC | 10 | 0 | — | RKEOBJNR |
|  | `XPAOBJNR_CO_REL` | Indicator: Profitability segm. relevant for CO compatibility | CHAR | 1 | 0 | — | FINS_XPAOBJNR_CO_REL |
|  | `SCOPE` | Object Class | CHAR | 2 | 0 | — | SCOPE_CV |
|  | `LOGSYSO` | Logical System of Object | CHAR | 10 | 0 | TBDLS | LOGSYSO |
|  | `PBUKRS` | Company Code of Partner | CHAR | 4 | 0 | T001 | PBUKRS |
|  | `PSCOPE` | Partner object class | CHAR | 2 | 0 | — | PSCOPE_CV |
|  | `LOGSYSP` | Logical system of partner object | CHAR | 10 | 0 | TBDLS | LOGSYSP |
|  | `BWSTRAT` | Strategy for Determining an Allocation Price | CHAR | 1 | 0 | — | BWSTRAT |
|  | `OBJNR_HK` | Object Number of Origin Object | CHAR | 22 | 0 | ONR00 | OBJNR_HK |
|  | `AUFNR_ORG` | Origin Order Number | CHAR | 12 | 0 | AUFK | AUFNR_HK |
|  | `UKOSTL` | Origin cost center | CHAR | 10 | 0 | CSKS | USP_KOSTL |
|  | `ULSTAR` | Origin activity | CHAR | 6 | 0 | CSLA | USP_LSTAR |
|  | `UPRZNR` | Source: Business Process | CHAR | 12 | 0 | CBPR | USP_PRZNR |
|  | `UPRCTR` | Origin Profit Center | CHAR | 10 | 0 | CEPC | FINS_ORIGIN_PRCTR |
|  | `UMATNR` | Origin Material Number | CHAR | 40 | 0 | MARA | FINS_ORIGIN_MATNR |
|  | `VARC_UACCT` | Origin G/L Account of a Variance | CHAR | 10 | 0 | SKB1 | FINS_VARC_ORIGIN_ACCT |
|  | `ACCAS` | Account Assignment | CHAR | 30 | 0 | — | ACCAS |
|  | `ACCASTY` | Object Type | CHAR | 2 | 0 | TBO00 | J_OBART |
|  | `LSTAR` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `AUTYP` | Order category | NUMC | 2 | 0 | — | AUFTYP |
|  | `PS_PSP_PNR` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | * | PS_PSP_PNR |
|  | `PS_POSID` | Work Breakdown Structure Element (WBS Element) | CHAR | 24 | 0 | — | PS_POSID |
|  | `PS_PRJ_PNR` | Project (internal) | NUMC | 8 | 0 | PROJ | PS_INTNR |
|  | `PS_PSPID` | Project definition | CHAR | 24 | 0 | — | PS_PSPID |
|  | `NPLNR` | Network Number for Account Assignment | CHAR | 12 | 0 | AUFK | NPLNR |
|  | `NPLNR_VORGN` | Network activity | CHAR | 4 | 0 | — | NPVRG |
|  | `PRZNR` | Business Process | CHAR | 12 | 0 | CBPR | CO_PRZNR |
|  | `KSTRG` | Cost Object | CHAR | 12 | 0 | CKPH | KSTRG |
|  | `BEMOT` | Accounting Indicator | CHAR | 2 | 0 | TBMOT | BEMOT |
|  | `RSRCE` | Resource | CHAR | 10 | 0 | CSKR | CO_RESSOURCE |
|  | `QMNUM` | Notification Number | CHAR | 12 | 0 | QMEL | QMNUM |
|  | `SERVICE_DOC_TYPE` | Service Document Type | CHAR | 4 | 0 | CRMC_PROC_TYPE | FCO_SRVDOC_TYPE |
|  | `SERVICE_DOC_ID` | Service Document ID | CHAR | 10 | 0 | FCO_SRVDOC | FCO_SRVDOC_ID |
|  | `SERVICE_DOC_ITEM_ID` | Service Document Item ID | NUMC | 6 | 0 | FCO_SRVDOC | FCO_SRVDOC_ITEM_ID |
|  | `SERVICE_CONTRACT_TYPE` | Service Contract Type | CHAR | 4 | 0 | CRMC_PROC_TYPE | FCO_SRVCONTRACT_TYPE |
|  | `SERVICE_CONTRACT_ID` | Service Contract ID | CHAR | 10 | 0 | FCO_SRVDOC | FCO_SRVCONTRACT_ID |
|  | `SERVICE_CONTRACT_ITEM_ID` | Service Contract Item ID | NUMC | 6 | 0 | FCO_SRVDOC | FCO_SRVCONTRACT_ITEM_ID |
|  | `SOLUTION_ORDER_ID` | Solution Order ID | CHAR | 10 | 0 | — | FCO_SOLUTION_ORDER_ID |
|  | `SOLUTION_ORDER_ITEM_ID` | Solution Order Item ID | NUMC | 6 | 0 | — | FCO_SOLUTION_ORDER_ITEM_ID |
|  | `VTKEY` | Identification of a Provider Contract | CHAR | 20 | 0 | DFKK_VT_H | VTKEY_KK |
|  | `VTPOS` | Contract: Item Number | NUMC | 6 | 0 | DFKK_VT_I | VTPOS_KK |
|  | `RA_CONTRACT_ID` | Revenue Accounting Contract ID | CHAR | 14 | 0 | FARR_D_CONTRACT | FARR_CONTRACT_ID |
|  | `RA_POB_ID` | Performance Obligation ID | CHAR | 16 | 0 | FARR_D_POB | FARR_POB_ID |
|  | `ERKRS` | Operating concern | CHAR | 4 | 0 | TKEB | ERKRS |
|  | `PACCAS` | Partner Account Assignment | CHAR | 30 | 0 | — | PACCAS |
|  | `PACCASTY` | Partner Object Type | CHAR | 2 | 0 | TBO00 | CO_POBART |
|  | `PLSTAR` | Partner activity | CHAR | 6 | 0 | CSLA | PAR_LSTAR |
|  | `PAUFNR` | Partner order number | CHAR | 12 | 0 | AUFK | PAR_AUFNR |
|  | `PAUTYP` | Partner Order Category | NUMC | 2 | 0 | — | FCO_PAR_AUFTYP |
|  | `PPS_PSP_PNR` | Partner Work Breakdown Structure Element (internal ID) | NUMC | 8 | 0 | * | FCO_PAR_PSP_PNR |
|  | `PPS_POSID` | Partner Work Breakdown Structure Element | CHAR | 24 | 0 | — | FCO_PAR_POSID |
|  | `PPS_PRJ_PNR` | Partner Project (internal ID) | NUMC | 8 | 0 | PROJ | FCO_PAR_PRJ_PNR |
|  | `PPS_PSPID` | Partner Project | CHAR | 24 | 0 | — | FCO_PAR_PSPID |
|  | `PKDAUF` | Number of Partner Sales Order | CHAR | 10 | 0 | * | PAR_KDAUF |
|  | `PKDPOS` | Partner Sales Order Item | NUMC | 6 | 0 | * | PAR_KDPOS |
|  | `PPAOBJNR` | Partner profitability segment number (CO-PA) | NUMC | 10 | 0 | — | RKEPOBJ |
|  | `PNPLNR` | Partner Project Network | CHAR | 12 | 0 | AUFK | PAR_NPLN |
|  | `PNPLNR_VORGN` | Partner Project Network Activity | CHAR | 4 | 0 | — | PAR_VORNR_AUF |
|  | `PPRZNR` | Partner Business Process | CHAR | 12 | 0 | CBPR | PAR_PRZNR |
|  | `PKSTRG` | Partner Cost Object | CHAR | 12 | 0 | CKPH | PAR_KSTRG |
|  | `PSERVICE_DOC_TYPE` | Partner Service Document Type | CHAR | 4 | 0 | CRMC_PROC_TYPE | FCO_PSRVDOC_TYPE |
|  | `PSERVICE_DOC_ID` | Partner Service Document ID | CHAR | 10 | 0 | FCO_SRVDOC | FCO_PSRVDOC_ID |
|  | `PSERVICE_DOC_ITEM_ID` | Partner Service Document Item ID | NUMC | 6 | 0 | — | FCO_PSRVDOC_ITEM_ID |
|  | `CO_ACCASTY_N1` | Type of first statistical account assignment | CHAR | 2 | 0 | — | FINS_ACCASTY_N1 |
|  | `CO_ACCASTY_N2` | Type of second statistical account assignment | CHAR | 2 | 0 | — | FINS_ACCASTY_N2 |
|  | `CO_ACCASTY_N3` | Type of third statistical account assignment | CHAR | 2 | 0 | — | FINS_ACCASTY_N3 |
|  | `CO_ZLENR` | Document Item Number | NUMC | 3 | 0 | — | DZLENR |
|  | `CO_BELNR` | Document Number | CHAR | 10 | 0 | * | CO_BELNR |
|  | `CO_BUZEI` | Posting Row | NUMC | 3 | 0 | — | CO_BUZEI |
|  | `CO_BUZEI1` | Posting row of CO item in first additional valuation | NUMC | 3 | 0 | — | FCO_BUZEI1 |
|  | `CO_BUZEI2` | Posting row of CO item in second additional valuation | NUMC | 3 | 0 | — | FCO_BUZEI2 |
|  | `CO_BUZEI5` | Posting row of CO item in valuation view 5 | NUMC | 3 | 0 | — | FCO_BUZEI5 |
|  | `CO_BUZEI6` | Posting row of CO item in valuation view 6 | NUMC | 3 | 0 | — | FCO_BUZEI6 |
|  | `CO_BUZEI7` | Posting row of CO item in valuation view 7 | NUMC | 3 | 0 | — | FCO_BUZEI7 |
|  | `CO_REFBZ` | Posting Row of Reference Document | NUMC | 3 | 0 | — | CO_REFBZ |
|  | `CO_REFBZ1` | Posting row of reference document in first add'l valuation | NUMC | 3 | 0 | — | FCO_REFBZ1 |
|  | `CO_REFBZ2` | Posting row of reference document in second add'l valuation | NUMC | 3 | 0 | — | FCO_REFBZ2 |
|  | `CO_REFBZ5` | Posting row of reference document in valuation view 5 | NUMC | 3 | 0 | — | FCO_REFBZ5 |
|  | `CO_REFBZ6` | Posting row of reference document in valuation view 6 | NUMC | 3 | 0 | — | FCO_REFBZ6 |
|  | `CO_REFBZ7` | Posting row of reference document in valuation view 7 | NUMC | 3 | 0 | — | FCO_REFBZ7 |
|  | `OVERTIMECAT` | Overtime Category | CHAR | 4 | 0 | * | CATS_OVERTIME_CATEGORY |
|  | `WORK_ITEM_ID` | Work Item ID | CHAR | 10 | 0 | — | /CPD/PFP_WORKITEM_ID |
|  | `ARBID` | Object ID of the resource | NUMC | 8 | 0 | CRID | CR_OBJID |
|  | `VORNR` | Operation/Activity Number | CHAR | 4 | 0 | — | VORNR |
|  | `AUFPS` | Order item number | NUMC | 4 | 0 | — | CO_POSNR |
|  | `UVORN` | Suboperation | CHAR | 4 | 0 | — | UVORN |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | EQUI | EQUNR |
|  | `TPLNR` | Functional Location | CHAR | 30 | 0 | IFLOT | TPLNR |
|  | `ISTRU` | Assembly | CHAR | 40 | 0 | MARA | ISTRU |
|  | `ILART` | Maintenance activity type | CHAR | 3 | 0 | T353I | ILA |
|  | `PLKNZ` | Maintenance order planning indicator | CHAR | 1 | 0 | — | AUF_PLKNZ |
|  | `ARTPR` | Priority Type | CHAR | 2 | 0 | T356A | ARTPR |
|  | `PRIOK` | Priority | CHAR | 1 | 0 | T356 | PRIOK |
|  | `MAUFNR` | Number of Superior Order | CHAR | 12 | 0 | AUFK | MAUFNR |
|  | `MATKL_MM` | Material Group | CHAR | 9 | 0 | T023 | FINS_MATKL_MM |
|  | `PAUFPS` | Partner Order Item Number | NUMC | 4 | 0 | — | FCO_PAR_AUFPS |
|  | `PLANNED_PARTS_WORK` | Planned Parts/Work | CHAR | 1 | 0 | — | FINS_PLANNED_PARTS_WORK |
|  | `FKART` | Billing Type | CHAR | 4 | 0 | TVFK | FKART |
|  | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
|  | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVTW | VTWEG |
|  | `SPART` | Division | CHAR | 2 | 0 | TSPA | SPART |
|  | `MATNR_COPA` | Product Sold | CHAR | 40 | 0 | MARA | FINS_MATNR_PA |
|  | `MATKL` | Product Sold Group | CHAR | 9 | 0 | T023 | FINS_MATKL_PA |
|  | `KDGRP` | Customer Group | CHAR | 2 | 0 | T151 | KDGRP |
|  | `LAND1` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1_GP |
|  | `BRSCH` | Industry key | CHAR | 4 | 0 | T016 | BRSCH |
|  | `BZIRK` | Sales District | CHAR | 6 | 0 | T171 | BZIRK |
|  | `KUNRE` | Bill-to Party | CHAR | 10 | 0 | KNA1 | KUNRE |
|  | `KUNWE` | Ship-to Party | CHAR | 10 | 0 | KNA1 | KUNWE |
|  | `KONZS` | Group key | CHAR | 10 | 0 | — | KONZS |
|  | `ACDOC_COPA_EEW_DUMMY_PA` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |
|  | `KMDEST_PA` | Destination | CHAR | 5 | 0 | T2211 | RKESKMDEST |
|  | `KMSTGE_PA` | Strategic Business Unit | NUMC | 2 | 0 | T2247 | RKESKMSTGE |
|  | `WWOLI_PA` |  | CHAR | 10 | 0 | T2500 | RKEG_WWOLI |
|  | `ARTNRG_PA` | Generic Article | CHAR | 40 | 0 | MARA | FSH_ARTNRG |
|  | `BONUS_PA` | Volume rebate group | CHAR | 2 | 0 | TVBO | BONUS |
|  | `COLLE_PA` | Fashion Collection | CHAR | 10 | 0 | FSH_COLLECTIONS | FSH_COLLECTION |
|  | `SAISJ_PA` | Season Year | CHAR | 4 | 0 | — | FSH_SAISJ |
|  | `SAISO_PA` | Season | CHAR | 10 | 0 | FSH_SEASONS | FSH_SAISO |
|  | `CRMCSTY_PA` | CRM Cost Element | CHAR | 10 | 0 | * | RKECRMCSTY |
|  | `DUMMY_MRKT_SGMNT_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `RE_BUKRS` | Cash Origin Company Code | CHAR | 4 | 0 | T001 | FIS_RE_BUKRS |
|  | `RE_ACCOUNT` | Cash Origin Account | CHAR | 10 | 0 | SKA1 | FIS_RE_ACCOUNT |
|  | `FIKRS` | Financial Management Area | CHAR | 4 | 0 | FM01 | FIKRS |
|  | `FIPEX` | Commitment Item | CHAR | 24 | 0 | FMCI | FM_FIPEX |
|  | `FISTL` | Funds Center | CHAR | 16 | 0 | FMFCTR | FISTL |
|  | `MEASURE` | Funded Program | CHAR | 24 | 0 | FMMEASURE | FM_MEASURE |
|  | `RFUND` | Fund | CHAR | 10 | 0 | FMFINCODE | BP_GEBER |
|  | `RGRANT_NBR` | Grant | CHAR | 20 | 0 | — | GM_GRANT_NBR |
|  | `RBUDGET_PD` | Budget Period | CHAR | 10 | 0 | FMFUNDBPD | FM_BUDGET_PERIOD |
|  | `SFUND` | Partner Fund | CHAR | 10 | 0 | FMFINCODE | BP_P_GEBER |
|  | `SGRANT_NBR` | Partner Grant | CHAR | 20 | 0 | — | GM_GRANT_PARTNER |
|  | `SBUDGET_PD` | FM: Partner Budget Period | CHAR | 10 | 0 | FMFUNDBPD | FM_PBUDGET_PERIOD |
|  | `BDGT_ACCOUNT` | Budget Account | CHAR | 10 | 0 | SKA1 | PSM_BDGT_ACCOUNT |
|  | `BDGT_ACCOUNT_COCODE` | Budget Account Company Code | CHAR | 4 | 0 | T001 | PSM_BDGT_ACCOUNT_COCODE |
|  | `BDGT_CNSMPN_DATE` | Budget Consumption Date | DATS | 8 | 0 | — | PSM_BDGT_CNSMPN_DATE |
|  | `BDGT_CNSMPN_PERIOD` | CC Fiscal Period for Budget Consumption Date | NUMC | 3 | 0 | — | PSM_BDGT_CNSMPN_PERIOD |
|  | `BDGT_CNSMPN_YEAR` | CC Fiscal Year for Budget Consumption Date | NUMC | 4 | 0 | — | PSM_BDGT_CNSMPN_YEAR |
|  | `BDGT_RELEVANT` | Budget-Relevant Indicator | CHAR | 1 | 0 | — | PSM_BDGT_RELEVANT |
|  | `BDGT_CNSMPN_TYPE` | Budget Consumption Type | CHAR | 2 | 0 | PSM_D_BDGTCNSTY | PSM_BDGT_CNSMPN_TYPE |
|  | `BDGT_CNSMPN_AMOUNT_TYPE` | Budget Consumption Amount Type | CHAR | 4 | 0 | — | PSM_BDGT_CNSMPN_AMOUNT_TYPE |
|  | `RSPONSORED_PROG` | Sponsored Program | CHAR | 20 | 0 | * | GM_SPONSORED_PROG |
|  | `RSPONSORED_CLASS` | Sponsored Class | CHAR | 20 | 0 | * | GM_SPONSORED_CLASS |
|  | `RBDGT_VLDTY_NBR` | Budget Validity Number | CHAR | 3 | 0 | — | GM_BDGT_VLDTY_NBR |
|  | `KBLNR` | Document Number for Earmarked Funds | CHAR | 10 | 0 | * | KBLNR_FI |
|  | `KBLPOS` | Earmarked Funds: Document Item | NUMC | 3 | 0 | * | KBLPOS |
|  | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
|  | `EGRUP` | Equity group | CHAR | 3 | 0 | T8JF | JV_EGROUP |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `VPTNR` | Partner account number | CHAR | 10 | 0 | KNA1 | JV_PART |
|  | `BTYPE` | Billing Indicator | CHAR | 2 | 0 | T8JA | JV_BILIND |
|  | `ETYPE` | Equity type | CHAR | 3 | 0 | T8JE | JV_ETYPE |
|  | `PRODPER` | Production Month (Date to find period and year) | DATS | 8 | 0 | — | JV_PRODPER |
|  | `BILLM` | Billing Month | DATS | 8 | 0 | — | JV_BILLM |
|  | `POM` | Processing operational month | DATS | 8 | 0 | — | JV_POM |
|  | `CBRUNID` | Cutback Run ID (Joint Venture Accounting) | DEC | 21 | 7 | — | JV_CBRUNID |
|  | `JVACTIVITY` | JVA Activity (Joint Venture Accounting) | CHAR | 2 | 0 | — | JV_ACTIVITY |
|  | `PVNAME` | Partner Venture (Joint Venture Accounting) | CHAR | 6 | 0 | * | JV_PVNAME |
|  | `PEGRUP` | Partner Equity Group (Joint Venture Accounting) | CHAR | 3 | 0 | * | JV_PEGRUP |
|  | `S_RECIND` | Allocation: Sender Credit Recovery Indicator | CHAR | 2 | 0 | * | JV_SRECIND |
|  | `CBRACCT` | Cutback Account (Joint Venture Accounting) | CHAR | 10 | 0 | * | JV_CBRACCT |
|  | `CBOBJNR` | Cutback Cost Object (Joint Venture Accounting) | CHAR | 22 | 0 | * | JV_CBOBJNR |
|  | `SWENR` | Business Entity Number | CHAR | 8 | 0 | — | REBDBENO |
|  | `SGENR` | Number of Building | CHAR | 8 | 0 | — | REBDBUNO |
|  | `SGRNR` | Number of Land | CHAR | 8 | 0 | — | REBDPRNO |
|  | `SMENR` | Number of Rental Object | CHAR | 8 | 0 | — | REBDRONO |
|  | `RECNNR` | Contract Number | CHAR | 13 | 0 | — | RECNNUMBER |
|  | `SNKSL` | Service Charge Key | CHAR | 4 | 0 | — | RESCSCKEY |
|  | `SEMPSL` | Settlement Unit | CHAR | 5 | 0 | — | RESCSUID |
|  | `DABRZ` | Reference date for settlement | DATS | 8 | 0 | — | DABRBEZ |
|  | `PSWENR` | Partner Business Entity Number | CHAR | 8 | 0 | — | FINS_PAR_SWENR |
|  | `PSGENR` | Partner Building Number | CHAR | 8 | 0 | — | FINS_PAR_SGENR |
|  | `PSGRNR` | Partner Land Number | CHAR | 8 | 0 | — | FINS_PAR_SGRNR |
|  | `PSMENR` | Number of Partner Rental Unit | CHAR | 8 | 0 | — | FINS_PAR_SMENR |
|  | `PRECNNR` | Partner Contract Number | CHAR | 13 | 0 | — | FINS_PAR_RECNNR |
|  | `PSNKSL` | Partner Service Charge Key | CHAR | 4 | 0 | — | FINS_PAR_SNKSL |
|  | `PSEMPSL` | Partner Settlement Unit | CHAR | 5 | 0 | — | FINS_PAR_SEMPSL |
|  | `PDABRZ` | Partner Reference Date for Settlement | DATS | 8 | 0 | — | FINS_PAR_DABRBEZ |
|  | `ACROBJTYPE` | Type of the Accrual Object | CHAR | 4 | 0 | TACR_OBJ_TYPE | ACR_OBJ_TYPE |
|  | `ACRLOGSYS` | Logical System of the Accrual Object | CHAR | 10 | 0 | — | ACR_LOGSYS |
|  | `ACROBJ_ID` | Identifier of the Accrual Object | CHAR | 32 | 0 | — | ACR_OBJ_ID |
|  | `ACRSOBJ_ID` | Identifier of the Accrual Subobject | CHAR | 32 | 0 | — | ACR_SUBOBJ_ID |
|  | `ACRITMTYPE` | Type of the Item of the Accrual Subobject | CHAR | 11 | 0 | — | ACR_ITEM_TYPE |
|  | `ACRREFOBJ_ID` | Identifier of the Accrual Reference Object | CHAR | 32 | 0 | — | ACR_REFOBJ_ID |
|  | `ACRVALDAT` | Accrual Value Date | DATS | 8 | 0 | — | ACR_VALUE_DATE |
|  | `VALOBJTYPE` | Type of the Financial Valuation Object | CHAR | 4 | 0 | FINSC_VAL_TYPE | VAL_OBJ_TYPE |
|  | `VALOBJ_ID` | Identifier of the Financial Valuation Object | CHAR | 32 | 0 | — | VAL_OBJ_ID |
|  | `VALSOBJ_ID` | Identifier of the Financial Valuation Subobject | CHAR | 32 | 0 | — | VAL_SUBOBJ_ID |
|  | `NETDT` | Net Due Date | DATS | 8 | 0 | — | NETDT |
|  | `RISK_CLASS` | Risk Class | CHAR | 3 | 0 | UKM_RISK_CL | UKM_RISK_CLASS |
|  | `ACDOC_EEW_DUMMY` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `DUMMY_INCL_EEW_COBL` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `FUP_ACTION` | Follow-up action for this Universal Journal Entry Line Item | CHAR | 1 | 0 | — | FINS_ACDOC_FOLLOW_UP_ACTION |
|  | `SDM_VERSION` | SDM: Version field for ACDOCA | CHAR | 2 | 0 | — | FINS_SDM_VERSION_ACDOCA |
|  | `MIG_SOURCE` | Source of a migrated journal entry item | CHAR | 1 | 0 | — | FINS_ACDOC_MIG_SOURCE |
|  | `MIG_DOCLN` | Item ID of migrated G/L line item | CHAR | 6 | 0 | — | FINS_MIG_DOCLN |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `RTCUR`, `RWCUR`, `RHCUR`, `RKCUR`, `RFCCUR`, `ROCUR`, `RVCUR`, `RBCUR` 等 14 个 |
| `T006` | `RUNIT`, `RVUNIT`, `RRUNIT`, `RIUNIT`, `QUNIT1`, `QUNIT2`, `QUNIT3` |
| `AUFK` | `AUFNR_ORG`, `AUFNR`, `NPLNR`, `PAUFNR`, `PNPLNR`, `MAUFNR` |
| `FCO_SRVDOC` | `SERVICE_DOC_ID`, `SERVICE_DOC_ITEM_ID`, `SERVICE_CONTRACT_ID`, `SERVICE_CONTRACT_ITEM_ID`, `PSERVICE_DOC_ID` |
| `MARA` | `MATNR`, `UMATNR`, `ISTRU`, `MATNR_COPA`, `ARTNRG_PA` |
| `T001` | `RBUKRS`, `PREC_BUKRS`, `PBUKRS`, `RE_BUKRS`, `BDGT_ACCOUNT_COCODE` |
| `TBDLS` | `AWSYS`, `PREC_AWSYS`, `SRC_AWSYS`, `LOGSYSO`, `LOGSYSP` |
| `CEPC` | `PRCTR`, `PPRCTR`, `EPRCTR`, `UPRCTR` |
| `KNA1` | `KUNNR`, `KUNRE`, `KUNWE`, `VPTNR` |
| `ONR00` | `OBJNR`, `PAROB1`, `USPOB`, `OBJNR_HK` |
| `TTYP` | `AWTYP`, `AWTYP_REV`, `PREC_AWTYP`, `SRC_AWTYP` |
| `ANLA` | `ANLN2`, `ANLGR2`, `PANL2` |
| `ANLH` | `ANLN1`, `ANLGR`, `PANL1` |
| `CBPR` | `UPRZNR`, `PRZNR`, `PPRZNR` |
| `CRMC_PROC_TYPE` | `SERVICE_DOC_TYPE`, `SERVICE_CONTRACT_TYPE`, `PSERVICE_DOC_TYPE` |
| `CSKS` | `RCNTR`, `SCNTR`, `UKOSTL` |
| `CSLA` | `ULSTAR`, `LSTAR`, `PLSTAR` |
| `SKA1` | `LOKKT`, `RE_ACCOUNT`, `BDGT_ACCOUNT` |
| `TBO00` | `ACCASTY_SENDER`, `ACCASTY`, `PACCASTY` |
| `CKPH` | `KSTRG`, `PKSTRG` |
| `FAGL_SEGM` | `SEGMENT`, `PSEGMENT` |
| `FINCS_BUNIT` | `RBUNIT`, `RBUPTR` |
| `FMFINCODE` | `RFUND`, `SFUND` |
| `FMFUNDBPD` | `RBUDGET_PD`, `SBUDGET_PD` |
| `PROJ` | `PS_PRJ_PNR`, `PPS_PRJ_PNR` |
| `SKB1` | `RACCT`, `VARC_UACCT` |
| `T004` | `KTOPL`, `KTOP2` |
| `T023` | `MATKL_MM`, `MATKL` |
| `T880` | `RASSC`, `RCOMP` |
| `TABW` | `ANBWA`, `BWASL_PN` |
| `TFKB` | `RFAREA`, `SFAREA` |
| `TGSB` | `RBUSA`, `SBUSA` |
| `ANKA` | `ANLKL` |
| `CKMLMV009` | `MLPTYP` |
| `COKEY` | `HRKFT` |
| `CRID` | `ARBID` |
| `CSKR` | `RSRCE` |
| `DFKK_VT_H` | `VTKEY` |
| `DFKK_VT_I` | `VTPOS` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `EQUI` | `EQUNR` |
| `FAAI_MOVCAT` | `MOVCAT` |
| `FAAV_DEPR_AREA` | `AFABE` |
| `FARR_D_CONTRACT` | `RA_CONTRACT_ID` |
| `FARR_D_POB` | `RA_POB_ID` |
| `FINCS_FSITEM` | `RITEM` |
| `FINOC_ORGLCHG` | `ORGL_CHANGE` |
| `FINSC_BTTYPE` | `BTTYPE` |
| `FINSC_CLSNGSTEP` | `CLOSINGSTEP` |
| `FINSC_CUSTBTTYPE` | `CBTTYPE` |
| `FINSC_LEDGER` | `RLDNR` |
| `FINSC_VAL_TYPE` | `VALOBJTYPE` |
| `FINSTS_SLALITTY` | `SLALITTYPE` |
| `FM01` | `FIKRS` |
| `FMCI` | `FIPEX` |
| `FMFCTR` | `FISTL` |
| `FMMEASURE` | `MEASURE` |
| `FSH_COLLECTIONS` | `COLLE_PA` |
| `FSH_SEASONS` | `SAISO_PA` |
| `IFLOT` | `TPLNR` |
| `LFA1` | `LIFNR` |
| `PSM_D_BDGTCNSTY` | `BDGT_CNSMPN_TYPE` |
| `QMEL` | `QMNUM` |
| `T000` | `RCLNT` |
| `T001K` | `BWKEY` |
| `T001W` | `WERKS` |
| `T003` | `BLART` |
| `T005` | `LAND1` |
| `T007A` | `MWSKZ` |
| `T009` | `PERIV` |
| `T012` | `HBKID` |
| `T012K` | `HKTID` |
| `T016` | `BRSCH` |
| `T074U` | `UMSKZ` |
| `T095A` | `KTOGR` |
| `T149D` | `BWTAR` |
| `T151` | `KDGRP` |
| `T171` | `BZIRK` |
| `T2211` | `KMDEST_PA` |
| `T2247` | `KMSTGE_PA` |
| `T2500` | `WWOLI_PA` |
| `T353I` | `ILART` |
| `T356` | `PRIOK` |
| `T356A` | `ARTPR` |
| `T856` | `RMVCT` |
| `T8G02` | `LINETYPE` |
| `T8JA` | `BTYPE` |
| `T8JE` | `ETYPE` |
| `T8JF` | `EGRUP` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TACR_OBJ_TYPE` | `ACROBJTYPE` |
| `TBMOT` | `BEMOT` |
| `TBSL` | `BSCHL` |
| `TF110` | `SITYP` |
| `TF115` | `SUBIT` |
| `TF120` | `RITCLG` |
| `TJ01` | `VRGNG` |
| `TKA01` | `KOKRS` |
| `TKEB` | `ERKRS` |
| `TKKH1` | `HKGRP` |
| `TSPA` | `SPART` |
| `TVBO` | `BONUS_PA` |
| `TVFK` | `FKART` |
| `TVKO` | `VKORG` |
| `TVTW` | `VTWEG` |
| `UKM_RISK_CL` | `RISK_CLASS` |
