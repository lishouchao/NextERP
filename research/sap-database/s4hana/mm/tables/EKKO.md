# EKKO — SAP S/4HANA 表结构

> The EKKO table is intricately connected to several other SAP tables to ensure a robust and interconnected procurement system. Here are some of the most important connections:

- **字段总数**: 195
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `EBELN` | Purchasing Document Number | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `EBELN` | Purchasing Document Number | CHAR | 10 | 0 | — | EBELN |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `BSTYP` | Purchasing Document Category | CHAR | 1 | 0 | — | EBSTYP |
|  | `BSART` | Purchasing Document Type | CHAR | 4 | 0 | T161 | ESART |
|  | `BSAKZ` | Control indicator for purchasing document type | CHAR | 1 | 0 | — | BSAKZ |
|  | `LOEKZ` | Deletion Indicator in Purchasing Document | CHAR | 1 | 0 | — | ELOEK |
|  | `STATU` | Status of Purchasing Document | CHAR | 1 | 0 | — | ESTAK |
|  | `AEDAT` | Creation Date of Purchasing Document | DATS | 8 | 0 | — | MMPUR_ERDAT |
|  | `ERNAM` | User of person who created a purchasing document | CHAR | 12 | 0 | — | MMPUR_ERNAM |
|  | `LASTCHANGEDATETIME` | Change Time Stamp | DEC | 21 | 7 | — | CHANGEDATETIME |
|  | `PINCR` | Item Number Interval | NUMC | 5 | 0 | — | PINCR |
|  | `LPONR` | Last Item Number | NUMC | 5 | 0 | EKPO | LPONR |
|  | `LIFNR` | Vendor's account number | CHAR | 10 | 0 | LFA1 | ELIFN |
|  | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `ZTERM` | Terms of payment key | CHAR | 4 | 0 | — | DZTERM |
|  | `ZBD1T` | Cash (Prompt Payment) Discount Days | DEC | 3 | 0 | — | DZBDET |
|  | `ZBD2T` | Cash (Prompt Payment) Discount Days | DEC | 3 | 0 | — | DZBDET |
|  | `ZBD3T` | Cash (Prompt Payment) Discount Days | DEC | 3 | 0 | — | DZBDET |
|  | `ZBD1P` | Cash discount percentage 1 | DEC | 5 | 3 | — | DZBD1P |
|  | `ZBD2P` | Cash Discount Percentage 2 | DEC | 5 | 3 | — | DZBD2P |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `EKGRP` | Purchasing Group | CHAR | 3 | 0 | T024 | BKGRP |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `WKURS` | Exchange Rate | DEC | 9 | 5 | — | WKURS |
|  | `KUFIX` | Indicator for Fixed Exchange Rate | CHAR | 1 | 0 | — | KUFIX |
|  | `BEDAT` | Purchasing Document Date | DATS | 8 | 0 | — | EBDAT |
|  | `KDATB` | Start of Validity Period | DATS | 8 | 0 | — | KDATB |
|  | `KDATE` | End of Validity Period | DATS | 8 | 0 | — | KDATE |
|  | `BWBDT` | Closing Date for Applications | DATS | 8 | 0 | — | BWBDT |
|  | `ANGDT` | Deadline for Submission of Bid/Quotation | DATS | 8 | 0 | — | ANGAB |
|  | `BNDDT` | Binding Period for Quotation | DATS | 8 | 0 | — | EBNDT |
|  | `GWLDT` | Warranty Date | DATS | 8 | 0 | — | MM_GWLDT |
|  | `AUSNR` | Bid invitation number | CHAR | 10 | 0 | EKKO | AUSCH |
|  | `ANGNR` | Quotation Number | CHAR | 10 | 0 | — | ANGNR |
|  | `IHRAN` | Quotation Submission Date | DATS | 8 | 0 | — | IHRAN |
|  | `IHREZ` | Your Reference | CHAR | 12 | 0 | — | IHREZ |
|  | `VERKF` | Responsible Salesperson at Supplier's Office | CHAR | 30 | 0 | — | EVERK |
|  | `TELF1` | Supplier's Telephone Number | CHAR | 16 | 0 | — | TELF0 |
|  | `LLIEF` | Goods Supplier | CHAR | 10 | 0 | LFA1 | LLIEF |
|  | `KUNNR` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNNR |
|  | `ACTIVE_ID` | Active Purchasing Document | CHAR | 10 | 0 | — | EBELN_AD |
|  | `KONNR` | Number of principal purchase agreement | CHAR | 10 | 0 | EKKO | KONNR |
|  | `ABGRU` | Field Not Used | CHAR | 2 | 0 | — | ABDUM |
|  | `AUTLF` | Complete Delivery Stipulated for Each Purchase Order | CHAR | 1 | 0 | — | KMPLF |
|  | `WEAKT` | Indicator: Goods Receipt Message | CHAR | 1 | 0 | — | WEAKT |
|  | `RESWK` | Supplying (issuing) plant in case of stock transport order | CHAR | 4 | 0 | T001W | RESWK |
|  | `LBLIF` | Field not used | CHAR | 10 | 0 | LFA1 | LBLIF |
|  | `INCO1` | Incoterms (Part 1) | CHAR | 3 | 0 | TINC | INCO1 |
|  | `INCO2` | Incoterms (Part 2) | CHAR | 28 | 0 | — | INCO2 |
|  | `KTWRT` | Target Value for Header Area per Distribution | CURR | 15 | 2 | — | KTWRT |
|  | `DISTRIBUTIONTYPE` | Distribution Type for Purchasing Document | CHAR | 1 | 0 | — | MMPUR_DISTR_TYPE |
|  | `SUBMI` | Collective Number | CHAR | 10 | 0 | — | SUBMI |
|  | `KNUMV` | Number of the Document Condition | CHAR | 10 | 0 | — | KNUMV |
|  | `KALSM` | Procedure (Pricing, Output Control, Acct. Det., Costing,...) | CHAR | 6 | 0 | T683 | KALSM_D |
|  | `STAFO` | Update Group for statistics update | CHAR | 6 | 0 | * | STAFO |
|  | `LIFRE` | Different Invoicing Party | CHAR | 10 | 0 | LFA1 | LIFRE |
|  | `EXNUM` | Number of foreign trade data in MM and SD documents | CHAR | 10 | 0 | EIKP | EXNUM |
|  | `UNSEZ` | Our Reference | CHAR | 12 | 0 | — | UNSEZ |
|  | `LOGSY` | Logical System | CHAR | 10 | 0 | * | LOGSYSTEM |
|  | `UPINC` | Item Number Interval for Subitems | NUMC | 5 | 0 | — | UPINC |
|  | `STAKO` | Document with time-dependent conditions | CHAR | 1 | 0 | — | STAKO |
|  | `FRGGR` | Release group | CHAR | 2 | 0 | T16FG | FRGGR |
|  | `FRGSX` | Release Strategy | CHAR | 2 | 0 | T16FS | FRGSX |
|  | `FRGKE` | Release Indicator: Purchasing Document | CHAR | 1 | 0 | T16FB | FRGKE |
|  | `FRGZU` | Release State | CHAR | 8 | 0 | — | FRGZU |
|  | `FRGRL` | Release Not Yet Completely Effected | CHAR | 1 | 0 | — | FRGRL |
|  | `LANDS` | Country/Region for Tax Report | CHAR | 3 | 0 | T005 | LAND1_STML |
|  | `LPHIS` | Indicator for scheduling agreement release documentation | CHAR | 1 | 0 | — | LPHIS |
|  | `ADRNR` | Address Number | CHAR | 10 | 0 | * | AD_ADDRNUM |
|  | `STCEG_L` | Country/Region of Sales Tax ID Number | CHAR | 3 | 0 | * | STCEG_L |
|  | `STCEG` | VAT Registration Number | CHAR | 20 | 0 | — | STCEG |
|  | `ABSGR` | Reason for Cancellation | NUMC | 2 | 0 | T165R | ABSGR |
|  | `ADDNR` | Document number for additional | CHAR | 10 | 0 | — | ADDI_BELNR |
|  | `KORNR` | Correction of miscellaneous provisions | CHAR | 1 | 0 | — | KORNR |
|  | `MEMORY` | Purchase order not yet complete | CHAR | 1 | 0 | — | MEMER |
|  | `PROCSTAT` | Purchasing document processing state | CHAR | 2 | 0 | — | MEPROCSTATE |
|  | `PROCESS_INDICATOR` | Process Indicator for Purchase Order | CHAR | 3 | 0 | — | MMPUR_PROCESS_INDICATOR |
|  | `RLWRT` | Total value at time of release | CURR | 15 | 2 | — | RLWRT |
|  | `CR_STAT` | Change Request Status | CHAR | 2 | 0 | — | CR_STAT |
|  | `REVNO` | Version number in Purchasing | CHAR | 8 | 0 | — | REVNO |
|  | `SCMPROC` | SCM Process That Created the Purchase Order | CHAR | 1 | 0 | — | SCMPROC |
|  | `REASON_CODE` | Goods Receipt Reason Code | CHAR | 4 | 0 | — | /SAPPSPRO/_GR_REASON_CODE |
|  | `MEMORYTYPE` | Category of Incompleteness | CHAR | 1 | 0 | — | MEMORYTYPE |
|  | `RETTP` | Retention Indicator | CHAR | 1 | 0 | — | RETTP |
|  | `RETPC` | Retention in Percent | DEC | 5 | 2 | — | RETPZ |
|  | `DPTYP` | Down Payment Indicator | CHAR | 4 | 0 | — | ME_DPTYP |
|  | `DPPCT` | Down Payment Percentage | DEC | 5 | 2 | — | ME_DPPCNT |
|  | `DPAMT` | Down Payment Amount in Document Currency | CURR | 11 | 2 | — | ME_DPAMNT |
|  | `DPDAT` | Due Date for Down Payment | DATS | 8 | 0 | — | ME_DPDDAT |
|  | `MSR_ID` | Process Identification Number | CHAR | 10 | 0 | — | MSR_PROCESS_ID |
|  | `HIERARCHY_EXISTS` | Part of a Contract Hierarchy | CHAR | 1 | 0 | — | HIERARCHY_EXISTS |
|  | `GROUPING_ID` | Grouping ID for Company Codes | CHAR | 3 | 0 | * | MMPUR_D_CC_GROUPING_ID |
|  | `PARENT_ID` | ID of the Parent Document | CHAR | 10 | 0 | — | MMPUR_PARENT_DOCUMENT_ID |
|  | `THRESHOLD_EXISTS` | Threshold Value for Exchange Rates Exists | CHAR | 1 | 0 | — | EX_RATE_THRESHOLD |
|  | `LEGAL_CONTRACT` | Legal Contract Number | CHAR | 40 | 0 | — | LEGAL_CONTRACT_ID |
|  | `DESCRIPTION` | Contract Name | CHAR | 40 | 0 | — | CONTRACT_DESCRIPTION |
|  | `RELEASE_DATE` | Release Date of Contract | DATS | 8 | 0 | — | RELEASE_DATE |
|  | `VSART` | Shipping Type | CHAR | 2 | 0 | * | VERSART |
|  | `HANDOVERLOC` | Location for a physical handover of goods | CHAR | 10 | 0 | — | HANDOVER_LOC |
|  | `SHIPCOND` | Shipping Conditions | CHAR | 2 | 0 | * | VSBED |
|  | `INCOV` | Incoterms Version | CHAR | 4 | 0 | TINCV | INCOV |
|  | `INCO2_L` | Incoterms Location 1 | CHAR | 70 | 0 | — | INCO2_L |
|  | `INCO3_L` | Incoterms Location 2 | CHAR | 70 | 0 | — | INCO3_L |
|  | `INCO2_KEY` | Incoterm Location 1 - Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_1_KEY |
|  | `INCO3_KEY` | Incoterm Location 2 - Place of Delivery | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_2_KEY |
|  | `INCO4_KEY` | Incoterm - Deviating Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_DEV_PLACE_DEST_KEY |
|  | `GRWCU` | Currency of statistical values for foreign trade | CUKY | 5 | 0 | * | GRWCU |
|  | `INTRA_REL` | Relevant for Intrastat Reporting | CHAR | 1 | 0 | — | INTRA_REL |
|  | `INTRA_EXCL` | Exclude from Intrastat Reporting | CHAR | 1 | 0 | — | INTRA_EXCL |
|  | `TOTAL_STATUS_PCS` | Product Compliance Supplier Check Status (All Items) | CHAR | 1 | 0 | — | MMPUR_PC_TOTAL_STATUS_PCS |
|  | `TOTAL_STATUS_PMA` | Product Marketability Status (All Items) | CHAR | 1 | 0 | — | MMPUR_PC_TOTAL_STATUS_PMA |
|  | `TOTAL_STATUS_DG` | Dangerous Goods Status (All Items) | CHAR | 1 | 0 | — | MMPUR_PC_TOTAL_STATUS_DG |
|  | `TOTAL_STATUS_SDS` | Safety Data Sheet Status (All Items) | CHAR | 1 | 0 | — | MMPUR_PC_TOTAL_STATUS_SDS |
|  | `QTN_ERLST_SUBMSN_DATE` | The date as of which Quotations can be submitted | DATS | 8 | 0 | — | QTN_ERLST_SUBMSN_DATE |
|  | `FOLLOWON_DOC_CAT` | Follow-On Purchasing Document Category | CHAR | 1 | 0 | — | FOLLOWONDOCCAT |
|  | `FOLLOWON_DOC_TYPE` | Follow-On Purchasing Document Type | CHAR | 4 | 0 | * | FOLLOWONDOCTYPE |
|  | `DUMMY_EKKO_INCL_EEW_PS` | Data Element for Extensibility of Purchasing Document Header | CHAR | 1 | 0 | — | EKKO_INCL_EEW |
|  | `EXTERNALSYSTEM` | ID of External Reference System | CHAR | 60 | 0 | — | MMPUR_EXTREFERENCESYSTEMID |
|  | `EXTERNALREFERENCEID` | External Reference ID | CHAR | 70 | 0 | — | MMPUR_EXTERNALREFERENCEID |
|  | `EXT_REV_TMSTMP` | Timestamp for Revision of External Calls | DEC | 21 | 7 | — | MM_EXT_REV_TMSTMP |
|  | `ISEOPBLOCKED` | Business Purpose Completed | CHAR | 1 | 0 | — | EOPBLOCKED |
|  | `ISAGED` | Document is aged | CHAR | 1 | 0 | — | MMPUR_ISAGED |
|  | `FORCE_ID` | Internal Key for Force Element | CHAR | 32 | 0 | — | /ISDFPS/FORCE_ID |
|  | `FORCE_CNT` | Internal (Version) Counter | NUMC | 6 | 0 | — | /ISDFPS/FORCE_CNT |
|  | `RELOC_ID` | Relocation ID | CHAR | 10 | 0 | /ISDFPS/REL | /ISDFPS/RELOC_ID |
|  | `RELOC_SEQ_ID` | Relocation Step ID | CHAR | 4 | 0 | /ISDFPS/RELSEQ | /ISDFPS/RELOC_SEQ_ID |
|  | `SOURCE_LOGSYS` | Logical system | CHAR | 10 | 0 | * | LOGSYS |
|  | `FSH_TRANSACTION` | Transaction Number | CHAR | 10 | 0 | — | FSH_TRANSACTION |
|  | `FSH_ITEM_GROUP` | Item Group | NUMC | 5 | 0 | — | FSH_ITEM_GROUP |
|  | `FSH_VAS_LAST_ITEM` | Last VAS Item Number | NUMC | 5 | 0 | — | FSH_VAS_LAST_ITEM |
|  | `FSH_OS_STG_CHANGE` | Order Scheduling Strategy Fields Changed Manually | CHAR | 1 | 0 | — | FSH_OS_STG_CHANGE |
|  | `TMS_REF_UUID` | Reference UUID of Transportation Management | CHAR | 22 | 0 | — | TMS_REF_UUID |
|  | `/DMBE/PAYMENTDEEMED` | Deemed Payment Date | DATS | 8 | 0 | — | /DMBE/EM_DEEMEDDATE |
|  | `/DMBE/DEALNUMBER` | Deal Number | CHAR | 12 | 0 | — | /DMBE/EM_SMART_ID |
|  | `/DMBE/EVGIDRENEWAL` | Evergreen Renewal Period | CHAR | 4 | 0 | — | /DMBE/EM_EVERGREEN_ID |
|  | `/DMBE/EVGIDCANCEL` | Evergreen Cancellation Period | CHAR | 4 | 0 | — | /DMBE/EM_EVGIDCANCEL |
|  | `ZAPCGK` | Annexing package key | NUMC | 4 | 0 | /ILE/TV01 | /ILE/TAPCGK |
|  | `APCGK_EXTEND` | Extended key for annexing package | NUMC | 10 | 0 | — | /ILE/TAPCGK_EXT |
|  | `ZBAS_DATE` | Base Date | DATS | 8 | 0 | — | /ILE/TBASDATE |
|  | `ZADATTYP` | Annexing Date Type | CHAR | 1 | 0 | — | /ILE/TADATTYP |
|  | `ZSTART_DAT` | Annexing start date | DATS | 8 | 0 | — | /ILE/TASDAT |
|  | `Z_DEV` | deviation percentage | DEC | 6 | 3 | — | /ILE/TMPERC |
|  | `ZINDANX` | indicator for annexed order type | CHAR | 1 | 0 | — | /ILE/TMANIND |
|  | `ZLIMIT_DAT` | Annexing limit date (purchasing) | DATS | 8 | 0 | — | /ILE/TALDAT |
|  | `NUMERATOR` | IL Annexing Numerator | CHAR | 20 | 0 | — | /ILE/NUMERATOR |
|  | `HASHCAL_BDAT` | "The general acountant method" New base date. | DATS | 8 | 0 | — | /ILE/HASHCAL_BDAT |
|  | `HASHCAL` | Accountant general method | CHAR | 1 | 0 | — | /ILE/MTG_CHASHCAL |
|  | `NEGATIVE` | Do not allow negative annexing | CHAR | 1 | 0 | — | /ILE/NEGATIVE_ANNEXING |
|  | `HASHCAL_EXISTS` | Purchasing organization | CHAR | 4 | 0 | * | EKORG |
|  | `KNOWN_INDEX` | Known Index indicator in /ILE/T_ANNEXING_CALCULATION Func | CHAR | 1 | 0 | — | /ILE/KNOWN_INDEX_ANX |
|  | `POSTAT` | Flag for the S1POSTAT message | CHAR | 1 | 0 | — | ADSPC_POSTAT |
|  | `VZSKZ` | Interest Indicator | CHAR | 2 | 0 | * | VZSKZ |
|  | `FSH_SNST_STATUS` | Snapshot Status | CHAR | 2 | 0 | — | FSH_SNST_STATUS |
|  | `PROCE` | Procedure number | NUMC | 9 | 0 | PFM_01TD04 | PFM_01NUMPROCEDIMENTO |
|  | `CONC` | Adjustment/contest | CHAR | 5 | 0 | PFM_01TP12 | PFM_01CONCURSO |
|  | `CONT` | Contract | CHAR | 5 | 0 | PFM_01TP13 | PFM_01CONTRATO |
|  | `COMP` | Legal competence | CHAR | 5 | 0 | PFM_01TP14 | PFM_01COMPETENCIA |
|  | `OUTR` | Miscellaneous | CHAR | 5 | 0 | PFM_01TP15 | PFM_01OUTROS |
|  | `DESP` | Despatch | CHAR | 100 | 0 | — | PFM_01DESPACHO |
|  | `DESP_DAT` | Date | DATS | 8 | 0 | — | DATUM |
|  | `DESP_CARGO` | Job | CHAR | 5 | 0 | PFM_01TP16 | PFM_01CARGO |
|  | `PARE` | Assessment | CHAR | 100 | 0 | — | PFM_01PARECER |
|  | `PARE_DAT` | Date | DATS | 8 | 0 | — | DATUM |
|  | `PARE_CARGO` | Job | CHAR | 5 | 0 | PFM_01TP16 | PFM_01CARGO |
|  | `PFM_CONTRACT` | PTFM: Contract in Purchasing process | NUMC | 8 | 0 | — | PFM_CONTRACT |
|  | `POHF_TYPE` | Document for Seasonal Purchase Order Processing | CHAR | 1 | 0 | — | WRF_POHF_TYPE |
|  | `EQ_EINDT` | Delivery Date Header: All Items Have Same Delivery Date | DATS | 8 | 0 | — | WRF_POHF_EQ_EINDT |
|  | `EQ_WERKS` | Plant Header: All Items Have Same Receiving Plant | CHAR | 4 | 0 | * | WRF_POHF_EQ_EWERK |
|  | `FIXPO` | Firm Deal Indicator | CHAR | 1 | 0 | — | WRF_POHF_FIXPO |
|  | `EKGRP_ALLOW` | Take Account of Purch. Group | CHAR | 1 | 0 | — | WRF_POHF_EKGRP_ALLOW |
|  | `WERKS_ALLOW` | Take Account of Plants | CHAR | 1 | 0 | — | WRF_POHF_WERKS_ALLOW |
|  | `CONTRACT_ALLOW` | Take Account of Contracts | CHAR | 1 | 0 | — | WRF_POHF_CONTRACT_ALLOW |
|  | `PSTYP_ALLOW` | Take Account of Item Categories | CHAR | 1 | 0 | — | WRF_POHF_PSTYP_ALLOW |
|  | `FIXPO_ALLOW` | Take Account of Fixed-Date Purchases Indicator | CHAR | 1 | 0 | — | WRF_POHF_FIXPO_ALLOW |
|  | `KEY_ID_ALLOW` | Consider Budget | CHAR | 1 | 0 | — | WRF_POHF_KEY_ID_ALLOW |
|  | `AUREL_ALLOW` | Take Account of Alloc. Table Relevance | CHAR | 1 | 0 | — | WRF_POHF_AUREL_ALLOW |
|  | `DELPER_ALLOW` | Take Account of Dlvy Period | CHAR | 1 | 0 | — | WRF_POHF_DELPER_ALLOW |
|  | `EINDT_ALLOW` | Take Account of Delivery Date | CHAR | 1 | 0 | — | WRF_POHF_EINDT_ALLOW |
|  | `LTSNR_ALLOW` | Include Vendor Subrange | CHAR | 1 | 0 | — | WRF_POHF_LTSNR_ALLOW |
|  | `OTB_LEVEL` | OTB Check Level | CHAR | 1 | 0 | — | WRF_POTB_CHECK_LEVEL |
|  | `OTB_COND_TYPE` | OTB Condition Type | CHAR | 4 | 0 | * | WRF_POTB_COND_TYPE |
|  | `KEY_ID` | Unique Number of Budget | NUMC | 16 | 0 | — | WRF_BUDG_KEY_ID |
|  | `OTB_VALUE` | Required Budget | CURR | 17 | 2 | — | WRF_POTB_VALUE |
|  | `OTB_CURR` | OTB Currency | CUKY | 5 | 0 | * | WRF_POTB_CURRENCY |
|  | `OTB_RES_VALUE` | Reserved Budget for OTB-Relevant Purchasing Document | CURR | 17 | 2 | — | WRF_POTB_RES_VALUE |
|  | `OTB_SPEC_VALUE` | Special Release Budget | CURR | 17 | 2 | — | WRF_POTB_SPECIAL_VALUE |
|  | `SPR_RSN_PROFILE` | Reason Profile for OTB Special Release | CHAR | 4 | 0 | — | WRF_POTB_SPR_RSN_PROFILE |
|  | `BUDG_TYPE` | Budget Type | CHAR | 2 | 0 | — | WRF_BUDG_TYPE |
|  | `OTB_STATUS` | OTB Check Status | CHAR | 1 | 0 | — | WRF_POTB_STATUS |
|  | `OTB_REASON` | Reason Indicator for OTB Check Status | CHAR | 3 | 0 | — | WRF_POTB_STATUS_REASON |
|  | `CHECK_TYPE` | Type of OTB Check | CHAR | 1 | 0 | — | WRF_BUDG_OTB_CHECK |
|  | `CON_OTB_REQ` | OTB-Relevant Contract | CHAR | 1 | 0 | — | WRF_POTB_CON_REQ |
|  | `CON_PREBOOK_LEV` | OTB Indicator Level for Contracts | CHAR | 1 | 0 | — | WRF_POTB_PREBOOK_LEVEL |
|  | `CON_DISTR_LEV` | Distribution Using Target Value or Item Data | CHAR | 1 | 0 | — | WRF_POTB_DISTRIB_LEVEL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `LIFNR`, `LLIEF`, `LBLIF`, `LIFRE` |
| `EKKO` | `AUSNR`, `KONNR` |
| `PFM_01TP16` | `DESP_CARGO`, `PARE_CARGO` |
| `/ILE/TV01` | `ZAPCGK` |
| `/ISDFPS/REL` | `RELOC_ID` |
| `/ISDFPS/RELSEQ` | `RELOC_SEQ_ID` |
| `EIKP` | `EXNUM` |
| `EKPO` | `LPONR` |
| `KNA1` | `KUNNR` |
| `PFM_01TD04` | `PROCE` |
| `PFM_01TP12` | `CONC` |
| `PFM_01TP13` | `CONT` |
| `PFM_01TP14` | `COMP` |
| `PFM_01TP15` | `OUTR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `RESWK` |
| `T002` | `SPRAS` |
| `T005` | `LANDS` |
| `T024` | `EKGRP` |
| `T024E` | `EKORG` |
| `T161` | `BSART` |
| `T165R` | `ABSGR` |
| `T16FB` | `FRGKE` |
| `T16FG` | `FRGGR` |
| `T16FS` | `FRGSX` |
| `T683` | `KALSM` |
| `TCURC` | `WAERS` |
| `TINC` | `INCO1` |
| `TINCV` | `INCOV` |
