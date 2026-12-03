# EKKO — SAP ECC 表结构

- **字段总数**: 151
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | — | CHAR | 10 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `BSTYP` | Purchasing Document Category | EBSTYP | — | CHAR | 1 | 0 |
| `BSART` | Purchasing Document Type | ESART | T161 | CHAR | 4 | 0 |
| `BSAKZ` | Control indicator for purchasing document type | BSAKZ | — | CHAR | 1 | 0 |
| `LOEKZ` | Deletion Indicator in Purchasing Document | ELOEK | — | CHAR | 1 | 0 |
| `STATU` | Status of Purchasing Document | ESTAK | — | CHAR | 1 | 0 |
| `AEDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `PINCR` | Item Number Interval | PINCR | — | NUMC | 5 | 0 |
| `LPONR` | Last Item Number | LPONR | EKPO | NUMC | 5 | 0 |
| `LIFNR` | Vendor Account Number | ELIFN | LFA1 | CHAR | 10 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `ZBD1T` | Cash (Prompt Payment) Discount Days | DZBDET | — | DEC | 3 | 0 |
| `ZBD2T` | Cash (Prompt Payment) Discount Days | DZBDET | — | DEC | 3 | 0 |
| `ZBD3T` | Cash (Prompt Payment) Discount Days | DZBDET | — | DEC | 3 | 0 |
| `ZBD1P` | Cash Discount Percentage 1 | DZBD1P | — | DEC | 5 | 3 |
| `ZBD2P` | Cash Discount Percentage 2 | DZBD2P | — | DEC | 5 | 3 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `EKGRP` | Purchasing Group | BKGRP | T024 | CHAR | 3 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `WKURS` | Exchange Rate | WKURS | — | DEC | 9 | 5 |
| `KUFIX` | Indicator: Fixing of Exchange Rate | KUFIX | — | CHAR | 1 | 0 |
| `BEDAT` | Purchasing Document Date | EBDAT | — | DATS | 8 | 0 |
| `KDATB` | Start of Validity Period | KDATB | — | DATS | 8 | 0 |
| `KDATE` | End of Validity Period | KDATE | — | DATS | 8 | 0 |
| `BWBDT` | Closing Date for Applications | BWBDT | — | DATS | 8 | 0 |
| `ANGDT` | Deadline for Submission of Bid/Quotation | ANGAB | — | DATS | 8 | 0 |
| `BNDDT` | Binding Period for Quotation | EBNDT | — | DATS | 8 | 0 |
| `GWLDT` | Warranty Date | MM_GWLDT | — | DATS | 8 | 0 |
| `AUSNR` | Bid invitation number | AUSCH | EKKO | CHAR | 10 | 0 |
| `ANGNR` | Quotation Number | ANGNR | — | CHAR | 10 | 0 |
| `IHRAN` | Quotation Submission Date | IHRAN | — | DATS | 8 | 0 |
| `IHREZ` | Your Reference | IHREZ | — | CHAR | 12 | 0 |
| `VERKF` | Responsible Salesperson at Vendor's Office | EVERK | — | CHAR | 30 | 0 |
| `TELF1` | Vendor's Telephone Number | TELF0 | — | CHAR | 16 | 0 |
| `LLIEF` | Supplying Vendor | LLIEF | LFA1 | CHAR | 10 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `KONNR` | Number of Principal Purchase Agreement | KONNR | EKKO | CHAR | 10 | 0 |
| `ABGRU` | Field Not Used | ABDUM | — | CHAR | 2 | 0 |
| `AUTLF` | Complete Delivery Stipulated for Each Purchase Order | KMPLF | — | CHAR | 1 | 0 |
| `WEAKT` | Indicator: Goods Receipt Message | WEAKT | — | CHAR | 1 | 0 |
| `RESWK` | Supplying (Issuing) Plant in Stock Transport Order | RESWK | T001W | CHAR | 4 | 0 |
| `LBLIF` | Field not used | LBLIF | LFA1 | CHAR | 10 | 0 |
| `INCO1` | Incoterms (Part 1) | INCO1 | TINC | CHAR | 3 | 0 |
| `INCO2` | Incoterms (Part 2) | INCO2 | — | CHAR | 28 | 0 |
| `KTWRT` | Target Value for Header Area per Distribution | KTWRT | — | CURR | 15 | 2 |
| `SUBMI` | Collective Number | SUBMI | — | CHAR | 10 | 0 |
| `KNUMV` | Number of the document condition | KNUMV | — | CHAR | 10 | 0 |
| `KALSM` | Procedure (Pricing, Output Control, Acct. Det., Costing,...) | KALSM_D | T683 | CHAR | 6 | 0 |
| `STAFO` | Update group for statistics update | STAFO | — | CHAR | 6 | 0 |
| `LIFRE` | Different Invoicing Party | LIFRE | LFA1 | CHAR | 10 | 0 |
| `EXNUM` | Number of foreign trade data in MM and SD documents | EXNUM | EIKP | CHAR | 10 | 0 |
| `UNSEZ` | Our Reference | UNSEZ | — | CHAR | 12 | 0 |
| `LOGSY` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `UPINC` | Item Number Interval for Subitems | UPINC | — | NUMC | 5 | 0 |
| `STAKO` | Document with time-dependent conditions | STAKO | — | CHAR | 1 | 0 |
| `FRGGR` | Release group | FRGGR | T16FG | CHAR | 2 | 0 |
| `FRGSX` | Release Strategy | FRGSX | T16FS | CHAR | 2 | 0 |
| `FRGKE` | Release Indicator: Purchasing Document | FRGKE | T16FB | CHAR | 1 | 0 |
| `FRGZU` | Release status | FRGZU | — | CHAR | 8 | 0 |
| `FRGRL` | Release Not Yet Completely Effected | FRGRL | — | CHAR | 1 | 0 |
| `LANDS` | Country for Tax Return | LAND1_STML | T005 | CHAR | 3 | 0 |
| `LPHIS` | Indicator for scheduling agreement release documentation | LPHIS | — | CHAR | 1 | 0 |
| `ADRNR` | Address number | AD_ADDRNUM | — | CHAR | 10 | 0 |
| `STCEG_L` | Country of Sales Tax ID Number | STCEG_L | — | CHAR | 3 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `ABSGR` | Reason for Cancellation | ABSGR | T165R | NUMC | 2 | 0 |
| `ADDNR` | Document number for additional | ADDI_BELNR | — | CHAR | 10 | 0 |
| `KORNR` | Correction of miscellaneous provisions | KORNR | — | CHAR | 1 | 0 |
| `MEMORY` | Purchase order not yet complete | MEMER | — | CHAR | 1 | 0 |
| `PROCSTAT` | Purchasing document processing state | MEPROCSTATE | — | CHAR | 2 | 0 |
| `RLWRT` | Total value at time of release | RLWRT | — | CURR | 15 | 2 |
| `REVNO` | Version number in Purchasing | REVNO | — | CHAR | 8 | 0 |
| `SCMPROC` | SCM Process That Created the Purchase Order | SCMPROC | — | CHAR | 1 | 0 |
| `REASON_CODE` | Goods Receipt Reason Code | /SAPPSPRO/_GR_REASON_CODE | — | CHAR | 4 | 0 |
| `MEMORYTYPE` | Category of Incompleteness | MEMORYTYPE | — | CHAR | 1 | 0 |
| `RETTP` | Retention Indicator | RETTP | — | CHAR | 1 | 0 |
| `RETPC` | Retention in Percent | RETPZ | — | DEC | 5 | 2 |
| `DPTYP` | Down Payment Indicator | ME_DPTYP | — | CHAR | 4 | 0 |
| `DPPCT` | Down Payment Percentage | ME_DPPCNT | — | DEC | 5 | 2 |
| `DPAMT` | Down Payment Amount in Document Currency | ME_DPAMNT | — | CURR | 11 | 2 |
| `DPDAT` | Due Date for Down Payment | ME_DPDDAT | — | DATS | 8 | 0 |
| `MSR_ID` | Process Identification Number | MSR_PROCESS_ID | — | CHAR | 10 | 0 |
| `HIERARCHY_EXISTS` | Part of a Contract Hierarchy | HIERARCHY_EXISTS | — | CHAR | 1 | 0 |
| `THRESHOLD_EXISTS` | Threshold Value for Exchange Rates Exists | EX_RATE_THRESHOLD | — | CHAR | 1 | 0 |
| `LEGAL_CONTRACT` | Legal Contract Number | LEGAL_CONTRACT_ID | — | CHAR | 40 | 0 |
| `DESCRIPTION` | Contract Name | CONTRACT_DESCRIPTION | — | CHAR | 40 | 0 |
| `RELEASE_DATE` | Release Date of Contract | RELEASE_DATE | — | DATS | 8 | 0 |
| `VSART` | Shipping type | VERSART | — | CHAR | 2 | 0 |
| `HANDOVERLOC` | Location for a physical handover of goods | HANDOVER_LOC | — | CHAR | 10 | 0 |
| `FORCE_ID` | Internal Key for Force Element | /ISDFPS/FORCE_ID | — | CHAR | 32 | 0 |
| `FORCE_CNT` | Internal (Version) Counter | /ISDFPS/FORCE_CNT | — | NUMC | 6 | 0 |
| `RELOC_ID` | Relocation ID | /ISDFPS/RELOC_ID | /ISDFPS/REL | CHAR | 10 | 0 |
| `RELOC_SEQ_ID` | Relocation Step ID | /ISDFPS/RELOC_SEQ_ID | /ISDFPS/RELSEQ | CHAR | 4 | 0 |
| `SOURCE_LOGSYS` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `OIEXGNUM` | Exchange agreement number | OIA_EXGNUM | — | CHAR | 10 | 0 |
| `OIEXGTYP` | Exchange type | OIA_EXGTYP | — | CHAR | 4 | 0 |
| `OIAEVGTYPE` | Evergreen type | OIA_EVTYPE | — | CHAR | 1 | 0 |
| `OIPIPEVAL` | Validation indicator for pipeline fields (X=ON, blank=OFF) | OID_PIPEV | — | CHAR | 1 | 0 |
| `OIC_LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `OIC_DCITYC` | Destination city code | OIC_DCITYC | T005G | CHAR | 4 | 0 |
| `OIC_DCOUNC` | Destination county code | OIC_DCOUNC | T005E | CHAR | 3 | 0 |
| `OIC_DREGIO` | Destination region | OIC_DREGIO | T005S | CHAR | 3 | 0 |
| `OIC_DLAND1` | Destination country | OIC_DLAND1 | T005 | CHAR | 3 | 0 |
| `OIC_OCITYC` | Origin city code | OIC_OCITYC | T005G | CHAR | 4 | 0 |
| `OIC_OCOUNC` | Origin county code | OIC_OCOUNC | T005E | CHAR | 3 | 0 |
| `OIC_OREGIO` | Origin region | OIC_OREGIO | T005S | CHAR | 3 | 0 |
| `OIC_OLAND1` | Origin country | OIC_OLAND1 | T005 | CHAR | 3 | 0 |
| `OIC_PORGIN` | Tax origin | OIC_PORGIN | — | CHAR | 15 | 0 |
| `OIC_PDESTN` | Tax destination | OIC_PDESTN | — | CHAR | 15 | 0 |
| `OIC_PTRIP` | Pipeline trip number (external) | OIC_PTRIP | — | CHAR | 16 | 0 |
| `OIC_MOT` | IS-OIL MAP external details mode of transport | OIC_MOT | TVTR | CHAR | 2 | 0 |
| `OIC_AORGIN` | Alternate origin | OIC_AORGIN | — | CHAR | 15 | 0 |
| `OIC_ADESTN` | Alternate destination | OIC_ADESTN | — | CHAR | 15 | 0 |
| `OIC_TRUCKN` | Truck number | OIC_TRUCKN | — | CHAR | 10 | 0 |
| `OIA_BASELO` | Base location | OIA_BASELO | — | CHAR | 15 | 0 |
| `OID_EXTBOL` | External bill of lading | OID_EXTBOL | — | CHAR | 16 | 0 |
| `OID_MISCDL` | Miscellaneous delivery number | OID_MISCDL | — | CHAR | 16 | 0 |
| `VZSKZ` | Interest calculation indicator | VZSKZ | — | CHAR | 2 | 0 |
| `POHF_TYPE` | Document for Seasonal Purchase Order Processing | WRF_POHF_TYPE | — | CHAR | 1 | 0 |
| `EQ_EINDT` | Delivery Date Header: All Items Have Same Delivery Date | WRF_POHF_EQ_EINDT | — | DATS | 8 | 0 |
| `EQ_WERKS` | Plant Header: All Items Have Same Receiving Plant | WRF_POHF_EQ_EWERK | — | CHAR | 4 | 0 |
| `FIXPO` | Firm Deal Indicator | WRF_POHF_FIXPO | — | CHAR | 1 | 0 |
| `EKGRP_ALLOW` | Take Account of Purch. Group | WRF_POHF_EKGRP_ALLOW | — | CHAR | 1 | 0 |
| `WERKS_ALLOW` | Take Account of Plants | WRF_POHF_WERKS_ALLOW | — | CHAR | 1 | 0 |
| `CONTRACT_ALLOW` | Take Account of Contracts | WRF_POHF_CONTRACT_ALLOW | — | CHAR | 1 | 0 |
| `PSTYP_ALLOW` | Take Account of Item Categories | WRF_POHF_PSTYP_ALLOW | — | CHAR | 1 | 0 |
| `FIXPO_ALLOW` | Take Account of Fixed-Date Purchases Indicator | WRF_POHF_FIXPO_ALLOW | — | CHAR | 1 | 0 |
| `KEY_ID_ALLOW` | Consider Budget | WRF_POHF_KEY_ID_ALLOW | — | CHAR | 1 | 0 |
| `AUREL_ALLOW` | Take Account of Alloc. Table Relevance | WRF_POHF_AUREL_ALLOW | — | CHAR | 1 | 0 |
| `DELPER_ALLOW` | Take Account of Dlvy Period | WRF_POHF_DELPER_ALLOW | — | CHAR | 1 | 0 |
| `EINDT_ALLOW` | Take Account of Delivery Date | WRF_POHF_EINDT_ALLOW | — | CHAR | 1 | 0 |
| `LTSNR_ALLOW` | Include Vendor Subrange | WRF_POHF_LTSNR_ALLOW | — | CHAR | 1 | 0 |
| `OTB_LEVEL` | OTB Check Level | WRF_POTB_CHECK_LEVEL | — | CHAR | 1 | 0 |
| `OTB_COND_TYPE` | OTB Condition Type | WRF_POTB_COND_TYPE | — | CHAR | 4 | 0 |
| `KEY_ID` | Unique Number of Budget | WRF_BUDG_KEY_ID | — | NUMC | 16 | 0 |
| `OTB_VALUE` | Required Budget | WRF_POTB_VALUE | — | CURR | 17 | 2 |
| `OTB_CURR` | OTB Currency | WRF_POTB_CURRENCY | — | CUKY | 5 | 0 |
| `OTB_RES_VALUE` | Reserved Budget for OTB-Relevant Purchasing Document | WRF_POTB_RES_VALUE | — | CURR | 17 | 2 |
| `OTB_SPEC_VALUE` | Special Release Budget | WRF_POTB_SPECIAL_VALUE | — | CURR | 17 | 2 |
| `SPR_RSN_PROFILE` | Reason Profile for OTB Special Release | WRF_POTB_SPR_RSN_PROFILE | — | CHAR | 4 | 0 |
| `BUDG_TYPE` | Budget Type | WRF_BUDG_TYPE | — | CHAR | 2 | 0 |
| `OTB_STATUS` | OTB Check Status | WRF_POTB_STATUS | — | CHAR | 1 | 0 |
| `OTB_REASON` | Reason Indicator for OTB Check Status | WRF_POTB_STATUS_REASON | — | CHAR | 3 | 0 |
| `CHECK_TYPE` | Type of OTB Check | WRF_BUDG_OTB_CHECK | — | CHAR | 1 | 0 |
| `CON_OTB_REQ` | OTB-Relevant Contract | WRF_POTB_CON_REQ | — | CHAR | 1 | 0 |
| `CON_PREBOOK_LEV` | OTB Indicator Level for Contracts | WRF_POTB_PREBOOK_LEVEL | — | CHAR | 1 | 0 |
| `CON_DISTR_LEV` | Distribution Using Target Value or Item Data | WRF_POTB_DISTRIB_LEVEL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `LIFNR`, `LLIEF`, `LBLIF`, `LIFRE`, `OIC_LIFNR` |
| `T005` | `LANDS`, `OIC_DLAND1`, `OIC_OLAND1` |
| `EKKO` | `AUSNR`, `KONNR` |
| `T005E` | `OIC_DCOUNC`, `OIC_OCOUNC` |
| `T005G` | `OIC_DCITYC`, `OIC_OCITYC` |
| `T005S` | `OIC_DREGIO`, `OIC_OREGIO` |
| `/ISDFPS/REL` | `RELOC_ID` |
| `/ISDFPS/RELSEQ` | `RELOC_SEQ_ID` |
| `EIKP` | `EXNUM` |
| `EKPO` | `LPONR` |
| `KNA1` | `KUNNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `RESWK` |
| `T002` | `SPRAS` |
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
| `TVTR` | `OIC_MOT` |
