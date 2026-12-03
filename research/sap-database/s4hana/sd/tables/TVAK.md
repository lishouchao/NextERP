# TVAK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVAK.

- **字段总数**: 186
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AUART` | Sales Document Type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `AUART` | Sales Document Type | CHAR | 4 | 0 | — | AUART |
|  | `KOPGR` | Screen sequence group for document header & item | CHAR | 4 | 0 | TVHB | BIFGR |
|  | `LFARV` | Default delivery type | CHAR | 4 | 0 | TVLK | LFARV |
|  | `FKARV` | Proposed billing type for a delivery-related billing doc. | CHAR | 4 | 0 | TVFK | FKARV |
|  | `FKARA` | Proposed billing type for an order-related billing document | CHAR | 4 | 0 | TVFK | FKARA |
|  | `NUMKI` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `NUMKE` | Number Range of External Number Assignment | CHAR | 2 | 0 | — | NUMKE |
|  | `INCPO` | Item Number Increment of SD Documents | NUMC | 6 | 0 | — | INCPO |
|  | `UEVOR` | F-code default for overview screen | CHAR | 20 | 0 | — | UEVOR_VA |
|  | `AUGRP` | Component of the Version Number | CHAR | 2 | 0 | — | CHAR2 |
|  | `UMFNG` | Display Range | CHAR | 20 | 0 | — | UMFNG |
|  | `DABAR` | Default release type | CHAR | 1 | 0 | — | DABAR |
|  | `PARGR` | Partner Determination Procedure | CHAR | 4 | 0 | TVPG | PARGR |
|  | `FAKSK` | Billing Block | CHAR | 2 | 0 | TVFS | FAKSP |
|  | `LIFSK` | Delivery Block (Document Header) | CHAR | 2 | 0 | TVLS | LIFSK |
|  | `TRVOG` | Transaction group | CHAR | 1 | 0 | — | TRVOG_VA |
|  | `SPAPO` | Division in sales order item comes from the material | CHAR | 1 | 0 | — | SPAPO |
|  | `SPAPR` | Check Division | CHAR | 1 | 0 | — | SPAPR |
|  | `VSTRM` | Activate Delivery Scheduling | CHAR | 1 | 0 | — | VSTRM |
|  | `TRTRM` | Activate Transportation Scheduling | CHAR | 1 | 0 | — | TRTRM |
|  | `TXN08` | Number of the Standard Text | CHAR | 8 | 0 | — | TXN08 |
|  | `DIAFE` | Dialog message for incompletion | CHAR | 1 | 0 | — | DIAUV |
|  | `FELDK` | Field selection group for document header | CHAR | 4 | 0 | TVHF | FELDK |
|  | `DATVO` | Propose Current Date as Requested Delivery Date | CHAR | 1 | 0 | — | DATVO_VAK |
|  | `AWAHR` | Sales probability | NUMC | 3 | 0 | — | AWAHR_AK |
|  | `VBTYP` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VSBED` | Shipping conditions | CHAR | 2 | 0 | TVSB | VSBED_VAK |
|  | `BEZOB` | Reference Mandatory | CHAR | 1 | 0 | — | BEZOB |
|  | `TXTGR` | Text Determination Procedure | CHAR | 2 | 0 | TTXG | TXTGR |
|  | `KALVG` | Document Classification for Pricing Procedure Determination | CHAR | 2 | 0 | TVKV | KALVG |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `FEHGR` | Incompleteness Procedure for Sales Document | CHAR | 2 | 0 | TVUV | FEHGR |
|  | `INFLS` | Read Customer Material | CHAR | 1 | 0 | — | INFLS |
|  | `KUNN0` | Customer number ZERO (0) allowed | CHAR | 1 | 0 | — | KUNN0 |
|  | `KLIMP` | Check credit limit | CHAR | 1 | 0 | — | KLIMP |
|  | `KALSM` | Output determination procedure | CHAR | 6 | 0 | T683 | KALSMB |
|  | `KAPPL` | Application for output conditions | CHAR | 2 | 0 | T681A | NA_KAPPL |
|  | `KSCHL` | Output Type | CHAR | 4 | 0 | — | NA_KSCHL |
|  | `SPERR` | Sales Document Block | CHAR | 1 | 0 | — | SPEVB |
|  | `STGAK` | Statistics group for sales document type | CHAR | 2 | 0 | TVSF | STGAK |
|  | `KALSU` | Procedure for material determination | CHAR | 6 | 0 | T683 | KALSU |
|  | `KALLI` | Procedure for material listing | CHAR | 6 | 0 | T683 | KALLI |
|  | `KALAU` | Procedure for material exclusion | CHAR | 6 | 0 | T683 | KALAU |
|  | `FKAIV` | Billing type for intercompany billing | CHAR | 4 | 0 | TVFK | FKAIV |
|  | `CMGRA` | Credit group sales order | CHAR | 2 | 0 | T691D | CMGRA |
|  | `OBJART_HIN` | Archiving document type when you create a document | CHAR | 10 | 0 | TOADV | SDOBJARTH |
|  | `OBJART_VER` | Archiving document type used when you change a document | CHAR | 10 | 0 | TOADV | SDOBJARTV |
|  | `HITYP_PR` | Hierarchy type for pricing | CHAR | 1 | 0 | THIT | HITYP_PR |
|  | `ABRVW` | Usage Indicator | CHAR | 3 | 0 | TVLV | ABRVW |
|  | `ABDIS` | MRP for delivery schedule types | CHAR | 1 | 0 | — | ABDIS |
|  | `KPRGBZ` | Date type (day, week, month, interval) | CHAR | 1 | 0 | — | PRGRS |
|  | `PRDATV` | Proposed Pricing Date Based on the Requested Dlv.Date | CHAR | 1 | 0 | — | PRDATV |
|  | `VLAUF` | Lead Time in Days | DEC | 2 | 0 | — | VLAUF |
|  | `GUEBGV` | Proposed valid-from date | CHAR | 1 | 0 | — | GUEBGV |
|  | `VTERL` | Contract data allowed for sales order type | CHAR | 1 | 0 | — | VTERL |
|  | `HNWAG` | On/Off Switch for Messages About Quotations | CHAR | 1 | 0 | — | HNWAG |
|  | `HNWKM` | On/Off Switch for Messages About Outline Agreements | CHAR | 1 | 0 | — | HNWKM |
|  | `STSMA` | Status Profile | CHAR | 8 | 0 | TJ20 | J_STSMA |
|  | `LISOF` | Create delivery immediately | CHAR | 1 | 0 | — | LISOF |
|  | `AUARA` | Proposal for order type for the subsequent function | CHAR | 4 | 0 | TVAK | AUARA |
|  | `KORLI` | Delivery type for correction deliveries | CHAR | 4 | 0 | TVLK | KORLI |
|  | `VPROF` | Profile with default values for contract data | CHAR | 4 | 0 | TVVD | VPROF |
|  | `AUFAK` | Order type for request for billing | CHAR | 4 | 0 | TVAK | AUFAK |
|  | `DIAPA` | Dialog message for product attribute | CHAR | 1 | 0 | — | DIAPA |
|  | `FPART` | Billing/Invoicing Plan Type | CHAR | 2 | 0 | TFPLA | FPART |
|  | `KSCHL_KO` | Condition type for copying costs from line items | CHAR | 4 | 0 | T685 | KSCHL_KO |
|  | `EXCOK` | Carry out legal control for sales document type | CHAR | 1 | 0 | — | EXCOK |
|  | `EXMOD` | Time interval for legal control | CHAR | 1 | 0 | — | EXMOD |
|  | `KSKPF` | Pricing procedure for contract conditions at header level | CHAR | 6 | 0 | T683 | KSKPF |
|  | `KSPOS` | Pricing procedure for contract conditions at item level | CHAR | 6 | 0 | T683 | KSPOS |
|  | `LIFSM` | Delivery block | CHAR | 2 | 0 | TVLS | LIFSM |
|  | `FKTKT` | Activity type for the actions procedure | CHAR | 4 | 0 | TVKK | FKTKT |
|  | `EXDIA` | Automatic dialog in document for legal control | CHAR | 1 | 0 | — | EXDIA |
|  | `ABGRU_IN` | Reason for rejection, internally assigned by system | CHAR | 2 | 0 | TVAG | ABGRU_IN |
|  | `PRBST` | Check Customer Reference | CHAR | 1 | 0 | — | PRBST |
|  | `SCHEME_GRP` | Referencing requirement: Procedure | CHAR | 4 | 0 | TVGRPS | SCHEME_GRP |
|  | `HNWGK` | On/off switch for master contract messages | CHAR | 1 | 0 | — | HNWGK |
|  | `PUSH_GRP` | Update lower level contract - on/off | CHAR | 1 | 0 | — | PUSH_GRP |
|  | `ABRUF_PART` | Check partner authorizations | CHAR | 1 | 0 | — | ABRUF_PART |
|  | `RPART` | Payment Card Plan Type | CHAR | 2 | 0 | TFPLA | RPART |
|  | `AKTFI` | Promo determination | CHAR | 1 | 0 | — | AKTFI |
|  | `VBKLT` | Sales document indicator (for display in TVAK only) | CHAR | 1 | 0 | — | VBKLT_VA |
|  | `J_1BNFTYPE` | Nota Fiscal Type | CHAR | 2 | 0 | J_1BAA | J_1BNFTYPE |
|  | `INCUP` | Increment of Subitem Number in Sales Document | NUMC | 6 | 0 | — | INCUP |
|  | `BABSS` | Document payment guarantee procedure | CHAR | 2 | 0 | T691R | BABSSCH_CM |
|  | `EMPFI` | Receiving point determination | CHAR | 1 | 0 | — | EMPFI |
|  | `DELCF` | Commitment dates switch for calculation rule | CHAR | 1 | 0 | — | DELCF |
|  | `CCPGR` | Payment cards: Checking group - Sales document | CHAR | 2 | 0 | TVCAA | CCPGA |
|  | `EXCBC` | Boycott list check of standard partners f.Foreign Trade - On | CHAR | 1 | 0 | — | EXCBC |
|  | `EXCEM` | Embargo check of standard partners for Foreign Trade - On | CHAR | 1 | 0 | — | EXCEM |
|  | `EXCLG` | Indicator: Save legal control log | CHAR | 1 | 0 | — | EXCLG |
|  | `HNWK2` | Add Ref. to All Contracts Partner Is Authorized to Release | CHAR | 1 | 0 | — | HNWK2 |
|  | `EXTNR_RMA` | Use document number to enter external PO number | CHAR | 1 | 0 | — | RMA_EXTNR |
|  | `TDID` | Text ID | CHAR | 4 | 0 | — | TDID |
|  | `AAUART1` | Alternative sales document type | CHAR | 4 | 0 | — | AAUART |
|  | `AAUART2` | Alternative sales document type | CHAR | 4 | 0 | — | AAUART |
|  | `RFPA_SW` | Route schedule switch for order types | CHAR | 1 | 0 | — | RFPA_SW |
|  | `VARIANT` | Transaction variant | CHAR | 30 | 0 | SHDTVCIU | TCVARIANT |
|  | `ATPGM` | Type of group calls for the availability check | CHAR | 1 | 0 | — | ATPGM |
|  | `VERLI` | Procedure for material listing | CHAR | 1 | 0 | — | VERLI |
|  | `TENUR` | Only Backwards Delivery Scheduling | CHAR | 1 | 0 | — | TENUR |
|  | `J_1AFCTYPE` | Category of Credit Memo Billing Document | CHAR | 2 | 0 | — | J_1AFCTYP |
|  | `FAUPR` | Shipment Cost Information Profile | CHAR | 14 | 0 | TVFAP | FAUPR |
|  | `PVBSM` | Document procedure for determining product proposal proced. | CHAR | 2 | 0 | TPVV | PVBSM |
|  | `BPROC` | ATP: Business Transaction for ATP | CHAR | 4 | 0 | TVBPROC | BPROC |
|  | `ERMAT` | Material entry control | CHAR | 1 | 0 | — | ERMAT |
|  | `BSTVO` | Propose Current Date as Customer Reference Date | CHAR | 1 | 0 | — | BSTVO |
|  | `MSR_ACTIVE` | Advanced Returns Management Active | CHAR | 1 | 0 | — | MSR_ACTIVE |
|  | `MSR_NEXT_NUMBER` | Determination of Returns Order Number | CHAR | 1 | 0 | — | MSR_GET_NEXT_NUMBER |
|  | `MSR_AUARA` | Default Credit Memo Request Order Type | CHAR | 4 | 0 | TVAK | MSR_AUARA |
|  | `MSR_BILLING_BLK` | Billing Block | CHAR | 2 | 0 | TVFS | MSR_BILLING_BLOCK |
|  | `MSR_CM_IMMEDIATE` | Create Credit Memo Automatically | CHAR | 1 | 0 | — | MSR_CM_IMMEDIATELY |
|  | `MSR_LFART` | Default Delivery Type for Send Back to Customer | CHAR | 4 | 0 | TVLK | MSR_LFART |
|  | `FCS_ACTIVE` | Full Text Search for Sold-To Party Active | CHAR | 1 | 0 | — | FCS_ACTIVE |
|  | `MSR_DELIVERY_BLK` | Delivery Block | CHAR | 2 | 0 | TVLS | MSR_DELIVERY_BLOCK |
|  | `MSR_SDF_AUART` | Sales Document Type for Subsequent Delivery Free of Charge | CHAR | 4 | 0 | TVAK | MSR_REPLACEMENT_AUART |
|  | `RDP_PROFILE` | Risk Distribution Plan Profile | CHAR | 8 | 0 | L2TC_RDP_PROFILE | LOGTRM_RDP_PROFILE |
|  | `FKART_MEV_POST` | Billing Type for Period-End Posting | CHAR | 4 | 0 | TVFK | FKART_MEV_POST |
|  | `FKART_MEV_POST_IB` | Billing Type for Period-End Posting (ICB) | CHAR | 4 | 0 | TVFK | FKART_MEV_POST_IB |
|  | `FSH_VASS_ACT` | VAS Active Indicator in SD | CHAR | 1 | 0 | — | FSH_VASS_ACT |
|  | `FSH_VASS_KALSM` | VAS Determination Procedure in Sales and Distribution | CHAR | 6 | 0 | — | FSH_VASS_KALSM |
|  | `FSH_VASS_DEL` | Criteria for VAS Deletion during Determination in SD | CHAR | 1 | 0 | — | FSH_VASS_DEL |
|  | `FSH_VASS_DETDT` | Date for VAS Determination in Sales and Distribution | CHAR | 1 | 0 | — | FSH_VASS_DETDT |
|  | `FSH_CQ_CHECK` | Requirement Relevance for Contract | CHAR | 1 | 0 | — | FSH_CQ_CHECK |
|  | `BEWAZ` | Consider Goods Receiving Hours | CHAR | 1 | 0 | — | BEWAZ |
|  | `ITMAC` | Trade Compliance is active | CHAR | 1 | 0 | — | /SAPSLL/ITMAC |
|  | `PRE_DOC_DISP` | Display Preceding Documents | CHAR | 1 | 0 | — | PRE_DOC_DISP |
|  | `MSR_DIALOG_IF_BLOCKED` | Process Dialog Box When a Delivery Block is Set | CHAR | 1 | 0 | — | MSR_DIALOG_IF_BLOCKED |
|  | `MSR_GRQC_LFART` | Default Delivery Type for Goods Receipt Quantity Correction | CHAR | 4 | 0 | — | MSR_GRQC_LFART |
|  | `VBVWE` | Shipping Conditions from Ship-to-party Master Record | CHAR | 1 | 0 | — | VBVWE |
|  | `REQD_DATE_ROUTINE_NO` | Routine Number for Requested Delivery Date | NUMC | 7 | 0 | — | TDD_REQ_DATE_ROUTINE_NMBR |
|  | `FLEXNUM_ROUTINE_NO` | Enhancement Routine No. for Flexible Sales Doc. Numbering | NUMC | 7 | 0 | — | SDSLS_FLEXNUM_ROUTINE_NO |
|  | `PRCG_DATE_ROUTINE_NO` | Routine Number for Pricing Date | NUMC | 7 | 0 | — | TDD_PRCG_DATE_ROUTINE_NMBR |
|  | `/SAPMP/PDACT` | Activate Inheritance | CHAR | 1 | 0 | — | /SAPMP/PDACT |
|  | `/SAPMP/PPROT` | Log of Characteristic Value Inheritance | CHAR | 1 | 0 | — | /SAPMP/PPROT |
|  | `/SAPMP/PUSER` | Inheritance: Overwrite User Values | CHAR | 1 | 0 | — | /SAPMP/PUSER |
|  | `/SAPMP/PAUSW` | Inheritance of Characteristics Selection List | CHAR | 1 | 0 | — | /SAPMP/PAUSW |
|  | `/SAPMP/GAUF` | Global/Local Group May Be Undone | CHAR | 1 | 0 | — | /SAPMP/GAUF |
|  | `/SAPMP/CEACT` | Activate Configuration | CHAR | 1 | 0 | — | /SAPMP/CONF |
|  | `AD01AURET` | Order type billing request for retroactive billing | CHAR | 4 | 0 | TVAK | AD01AURET |
|  | `AD04NUMFLG` | Document type relevant for numbering | CHAR | 1 | 0 | — | AD04NUMFLG |
|  | `FSH_VAR_KALSM` | Determination Procedure | CHAR | 6 | 0 | — | FSH_VAR_KALSM |
|  | `FSH_SO_IDOC` | Create Generic Article in Sales Document via IDoc/OData API | CHAR | 1 | 0 | — | FSH_SO_IDOC |
|  | `FSH_DPR_DETPRO` | Determination Procedure for Distribution Curve | CHAR | 6 | 0 | — | FSH_DPR_DETPRO |
|  | `FSH_MSOIND` | Multi Ship-to Order Type | CHAR | 1 | 0 | — | FSH_MSOIND |
|  | `FSH_MSOAUART` | Sales Document Type | CHAR | 4 | 0 | — | FSH_MSOAUART |
|  | `FSH_VAS_CORR` | Correlate VAS Confirmed Quantity | CHAR | 1 | 0 | — | FSH_VAS_CORR |
|  | `FSH_AUTO_DC` | Automatic distribution indicator | CHAR | 1 | 0 | — | FSH_AUTO_DC |
|  | `RFM_BUS_SH_HDR` | Enable Business Data at Header Level from Partner Functions | CHAR | 1 | 0 | — | RFM_BUS_SH_HDR |
|  | `RFM_BUS_SH_ITM` | Enable Business Data at Item Level from Partner Functions | CHAR | 1 | 0 | — | RFM_BUS_SH_ITM |
|  | `RFM_VAS_PLANT_CHECK` | Enable VAS Plant Capability Check | CHAR | 1 | 0 | — | RFM_VAS_PLANT_CHECK |
|  | `LIFSP` | Schedule Line Blocked for Delivery | CHAR | 2 | 0 | * | LIFSP_EP |
|  | `RFM_BUS_DATA_DET` | Determination Strategy for Partner Functions | CHAR | 1 | 0 | — | RFM_BUS_DATA_DET |
|  | `RFM_PROV_DOCUMENT` | Provisional Document | CHAR | 1 | 0 | — | RFM_PROV_DOCUMENT |
|  | `RFM_MSO_RESTORE` | Transfer Rejected Requirements from Child MSO to Main MSO | CHAR | 1 | 0 | — | RFM_MSO_RESTORE |
|  | `RFM_MSO_REDUCTION` | Allow Quantity Reduction in Child Multi Ship-to Order | CHAR | 1 | 0 | — | RFM_MSO_REDUCTION |
|  | `RFM_VAS_ITMGRP_INCRMT` | VAS Item Group Increment | NUMC | 3 | 0 | — | RFM_VAS_ITMGRP_SD_INCRMT |
|  | `KALGT` | Procedure for GTIN Mapping | CHAR | 6 | 0 | T683 | KALGT |
|  | `J_3GKBAUL` | ETM-Relevant Indicator | CHAR | 1 | 0 | — | J_3GKBAUL |
|  | `MILL_SE_ATNAM` | Characteristic name | CHAR | 30 | 0 | — | MILL_SE_ATNAM1 |
|  | `OIPIPEVAL` | Validation indicator for pipeline fields (X=ON, blank=OFF) | CHAR | 1 | 0 | — | OID_PIPEV |
|  | `OIISOILPD` | IS-Oil plant determination indicator:  x=yes   blank=no | CHAR | 1 | 0 | — | OID_BYPASS |
|  | `OICSEGI` | Quantity schedule creation permitted | CHAR | 1 | 0 | — | OIA_CSEGI |
|  | `OIMSG_PRD` | Message type for product with contract restrictions | CHAR | 1 | 0 | — | OIDMSG_PRD |
|  | `OIMSG_SHP` | Message type for contract restrictions ship-to party | CHAR | 1 | 0 | — | OIDMSG_SHP |
|  | `OIMSG_QTY` | Message type for contract restrictions quantity | CHAR | 1 | 0 | — | OIDMSG_QTY |
|  | `OIMSG_TRM` | Message type for contract restrictions payment terms | CHAR | 1 | 0 | — | OIDMSG_TRM |
|  | `OIMSG_DAT` | Message type for contract restrictions validity period | CHAR | 1 | 0 | — | OIDMSG_DAT |
|  | `OIMSG_UOM` | Message type for contract restrictions unit of measure | CHAR | 1 | 0 | — | OIDMSG_UOM |
|  | `OIPRTFNC` | Partner function | CHAR | 2 | 0 | TPAR | OID_PTRFNC |
|  | `OIFCONTI` | IS-Oil MRN indicator for additional contract data | CHAR | 1 | 0 | — | OIF_CONTI |
|  | `OICFKARTDI` | Differential invoice billing type proposal | CHAR | 4 | 0 | TVFK | OICFKARTDI |
|  | `OIPARVW1` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW2` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW3` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW4` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW5` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW6` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW7` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW8` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OIPARVW9` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `OISUBHEAD` | Subscreen number (header) | CHAR | 4 | 0 | — | OID_SSCRHD |
|  | `OISUBITEM` | Subscreen number (item level) | CHAR | 4 | 0 | — | OID_SSCRIT |
|  | `OIUSEREXIT` | Number of the Routine Used for Copying | NUMC | 3 | 0 | * | GRPNO |
|  | `OIU_FKARA` | PRA Order related billing type | CHAR | 4 | 0 | TVFK | OIU_FKARA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TPAR` | `OIPRTFNC`, `OIPARVW1`, `OIPARVW2`, `OIPARVW3`, `OIPARVW4`, `OIPARVW5`, `OIPARVW6`, `OIPARVW7` 等 10 个 |
| `T683` | `KALSM`, `KALSU`, `KALLI`, `KALAU`, `KSKPF`, `KSPOS`, `KALGT` |
| `TVFK` | `FKARV`, `FKARA`, `FKAIV`, `FKART_MEV_POST`, `FKART_MEV_POST_IB`, `OICFKARTDI`, `OIU_FKARA` |
| `TVAK` | `AUARA`, `AUFAK`, `MSR_AUARA`, `MSR_SDF_AUART`, `AD01AURET` |
| `TVLK` | `LFARV`, `KORLI`, `MSR_LFART` |
| `TVLS` | `LIFSK`, `LIFSM`, `MSR_DELIVERY_BLK` |
| `TFPLA` | `FPART`, `RPART` |
| `TOADV` | `OBJART_HIN`, `OBJART_VER` |
| `TVFS` | `FAKSK`, `MSR_BILLING_BLK` |
| `J_1BAA` | `J_1BNFTYPE` |
| `L2TC_RDP_PROFILE` | `RDP_PROFILE` |
| `SHDTVCIU` | `VARIANT` |
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
| `T685` | `KSCHL_KO` |
| `T691D` | `CMGRA` |
| `T691R` | `BABSS` |
| `THIT` | `HITYP_PR` |
| `TJ20` | `STSMA` |
| `TPVV` | `PVBSM` |
| `TTXG` | `TXTGR` |
| `TVAG` | `ABGRU_IN` |
| `TVBPROC` | `BPROC` |
| `TVCAA` | `CCPGR` |
| `TVFAP` | `FAUPR` |
| `TVGRPS` | `SCHEME_GRP` |
| `TVHB` | `KOPGR` |
| `TVHF` | `FELDK` |
| `TVKK` | `FKTKT` |
| `TVKV` | `KALVG` |
| `TVLV` | `ABRVW` |
| `TVPG` | `PARGR` |
| `TVSB` | `VSBED` |
| `TVSF` | `STGAK` |
| `TVUV` | `FEHGR` |
| `TVVD` | `VPROF` |
