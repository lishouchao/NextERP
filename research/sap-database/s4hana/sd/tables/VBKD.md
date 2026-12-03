# VBKD — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table VBKD.

- **字段总数**: 105
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VBELN` | Sales and Distribution Document Number | CHAR | 10 |
| 3 | `POSNR` | Item number of the SD document | NUMC | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VBELN` | Sales and Distribution Document Number | CHAR | 10 | 0 | — | VBELN |
| 🔑 | `POSNR` | Item number of the SD document | NUMC | 6 | 0 | — | POSNR |
|  | `KONDA` | Customer Price Group | CHAR | 2 | 0 | T188 | KONDA |
|  | `KDGRP` | Customer Group | CHAR | 2 | 0 | T151 | KDGRP |
|  | `BZIRK` | Sales District | CHAR | 6 | 0 | T171 | BZIRK |
|  | `PLTYP` | Price List Type | CHAR | 2 | 0 | T189 | PLTYP |
|  | `INCO1` | Incoterms (Part 1) | CHAR | 3 | 0 | TINC | INCO1 |
|  | `INCO2` | Incoterms (Part 2) | CHAR | 28 | 0 | — | INCO2 |
|  | `KZAZU` | Order Combination Indicator | CHAR | 1 | 0 | — | KZAZU_D |
|  | `PERFK` | Invoice Dates (Calendar Identification) | CHAR | 2 | 0 | TFACD | PERFK |
|  | `PERRL` | Invoice List Schedule (calendar identification) | CHAR | 2 | 0 | TFACD | PERRL |
|  | `MRNKZ` | Manual Invoice Maintenance | CHAR | 1 | 0 | — | MRNKZ |
|  | `KURRF` | Exchange Rate for Postings to Financial Accounting | DEC | 9 | 5 | — | KURRF |
|  | `VALTG` | Additional Value Days | NUMC | 2 | 0 | — | VALTG |
|  | `VALDT` | Fixed Value Date | DATS | 8 | 0 | — | VALDT |
|  | `ZTERM` | Terms of payment key | CHAR | 4 | 0 | — | DZTERM |
|  | `ZLSCH` | Payment Method | CHAR | 1 | 0 | T042Z | SCHZW_BSEG |
|  | `KTGRD` | Account Assignment Group for this Customer | CHAR | 2 | 0 | TVKT | KTGRD |
|  | `KURSK` | Exchange Rate for Price Determination | DEC | 9 | 5 | — | KURSK |
|  | `PRSDT` | Date for Pricing and Exchange Rate | DATS | 8 | 0 | — | PRSDT |
|  | `FKDAT` | Billing Date | DATS | 8 | 0 | — | FKDAT |
|  | `FBUDA` | Date on which services are rendered | DATS | 8 | 0 | — | FBUDA |
|  | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
|  | `POPER` | Posting period | NUMC | 3 | 0 | — | POPER |
|  | `STCUR` | Exchange rate for statistics | DEC | 9 | 5 | — | STCUR |
|  | `MSCHL` | Dunning Key | CHAR | 1 | 0 | T040 | MSCHL |
|  | `MANSP` | Dunning Block | CHAR | 1 | 0 | T040S | MANSP |
|  | `FPLNR` | Billing plan number / invoicing plan number | CHAR | 10 | 0 | FPLA | FPLNR |
|  | `WAKTION` | Promotion | CHAR | 10 | 0 | WAKH | WAKTION |
|  | `ABSSC` | Payment Guarantee Procedure | CHAR | 6 | 0 | T691M | ABSSCHE_CM |
|  | `LCNUM` | Financial doc. processing: Internal financial doc. number | CHAR | 10 | 0 | — | LCNUM |
|  | `J_1AFITP` | Tax type | CHAR | 2 | 0 | J_1AFITP | J_1AFITP_D |
|  | `J_1ARFZ` | Reason for Zero VAT | CHAR | 1 | 0 | J_1ARFZ | J_1ARFZVAT |
|  | `J_1AREGIO` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |
|  | `J_1AGICD` | Activity Code for Gross Income Tax | CHAR | 2 | 0 | J_1AGICD | J_1AGICD_D |
|  | `J_1ADTYP` | Distribution Type for Employment Tax | CHAR | 2 | 0 | J_1ADTYP | J_1ADTYP_D |
|  | `J_1ATXREL` | Tax relevant classification | CHAR | 10 | 0 | J_1ATXREL | J_1ATXREL_ |
|  | `ABTNR` | Department number | CHAR | 4 | 0 | TSAB | ABTNR |
|  | `EMPST` | Receiving Point | CHAR | 25 | 0 | — | EMPST |
|  | `BSTKD` | Customer Reference | CHAR | 35 | 0 | — | BSTKD |
|  | `BSTDK` | Customer Reference Date | DATS | 8 | 0 | — | BSTDK |
|  | `BSARK` | Customer Purchase Order Type | CHAR | 4 | 0 | T176 | BSARK |
|  | `IHREZ` | Your Reference | CHAR | 12 | 0 | — | IHREZ |
|  | `BSTKD_E` | Ship-to Party's Customer Reference | CHAR | 35 | 0 | — | BSTKD_E |
|  | `BSTDK_E` | Ship-to Party's Customer Reference Date | DATS | 8 | 0 | — | BSTDK_E |
|  | `BSARK_E` | Ship-to Party Purchase Order Type | CHAR | 4 | 0 | T176 | BSARK_E |
|  | `IHREZ_E` | Ship-to Party Character | CHAR | 12 | 0 | — | IHREZ_E |
|  | `POSEX_E` | Item Number of the Underlying Purchase Order | CHAR | 6 | 0 | — | POSEX_E |
|  | `KURSK_DAT` | Translation date | DATS | 8 | 0 | — | WWERT_D |
|  | `KURRF_DAT` | Translation date | DATS | 8 | 0 | — | WWERT_D |
|  | `KDKG1` | Customer condition group 1 | CHAR | 2 | 0 | TVKGG | KDKG1 |
|  | `KDKG2` | Customer condition group 2 | CHAR | 2 | 0 | TVKGG | KDKG2 |
|  | `KDKG3` | Customer condition group 3 | CHAR | 2 | 0 | TVKGG | KDKG3 |
|  | `KDKG4` | Customer condition group 4 | CHAR | 2 | 0 | TVKGG | KDKG4 |
|  | `KDKG5` | Customer condition group 5 | CHAR | 2 | 0 | TVKGG | KDKG5 |
|  | `WKWAE` | Value contract currency | CUKY | 5 | 0 | TCURC | WKWAE |
|  | `WKKUR` | Exchange rate in value contract currency | DEC | 9 | 5 | — | WKKUR |
|  | `AKWAE` | Currency key for letter-of-credit procg in foreign trade | CUKY | 5 | 0 | TCURC | AKWAE |
|  | `AKKUR` | Exchange rate for letter-of-credit procg in foreign trade | DEC | 9 | 5 | — | AKKUR |
|  | `AKPRZ` | Depreciation percentage for financial document processing | DEC | 5 | 2 | — | AKPRZ |
|  | `J_1AINDXP` | Inflation Index | CHAR | 5 | 0 | J_1AINFT20 | J_1AINDXP |
|  | `J_1AIDATEP` | Indexing base date | DATS | 8 | 0 | — | J_1AIDATES |
|  | `BSTKD_M` | Customer Reference as Matchcode Field | CHAR | 35 | 0 | — | BSTKD_M |
|  | `DELCO` | Agreed Delivery Time | CHAR | 3 | 0 | TVDC | DELCO |
|  | `FFPRF` | Dynamic Item Processor Profile | CHAR | 8 | 0 | AD01C_PROF | AD01PROFNR |
|  | `BEMOT` | Accounting Indicator | CHAR | 2 | 0 | TBMOT | BEMOT |
|  | `FAKTF` | Billing form | CHAR | 2 | 0 | — | FAKTF |
|  | `RRREL` | Revenue recognition category | CHAR | 1 | 0 | — | RR_RELTYP |
|  | `ACDATV` | Proposed start date for accrual period | CHAR | 1 | 0 | — | RR_ACDATV |
|  | `VSART` | Shipping Type | CHAR | 2 | 0 | T173 | VSARTTR |
|  | `TRATY` | Means-of-Transport Type | CHAR | 4 | 0 | TVTY | TRATY |
|  | `TRMTYP` | Means of Transport | CHAR | 40 | 0 | MARA | TRMTYP |
|  | `SDABW` | Special Processing Indicator | CHAR | 4 | 0 | TVSAK | SDABW |
|  | `WMINR` | Product catalog number | CHAR | 10 | 0 | WWMI | WMINR |
|  | `FKBER` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `PODKZ` | Relevant for POD processing | CHAR | 1 | 0 | — | PODKZ |
|  | `CAMPAIGN` | Generic project planning: GUID from external R/3 system | RAW | 16 | 0 | — | CGPL_GUID16_R3 |
|  | `VKONT` | Contract Account Number | CHAR | 12 | 0 | — | CORR_VKONT_KK |
|  | `DPBP_REF_FPLNR` | Billing plan number / invoicing plan number | CHAR | 10 | 0 | — | FPLNR |
|  | `DPBP_REF_FPLTR` | Item for billing plan/invoice plan/payment cards | NUMC | 6 | 0 | — | FPLTR |
|  | `REVSP` | Revenue Distribution Type | CHAR | 1 | 0 | — | RR_REVSP |
|  | `REVEVTYP` | Revenue Event Type (Customizing) | CHAR | 1 | 0 | — | RR_REVEVTYP_CUST |
|  | `FARR_RELTYPE` | Revenue Accounting Type | CHAR | 10 | 0 | — | FARR_RELTYPE |
|  | `VTREF` | Reference Specifications from Contract | CHAR | 20 | 0 | — | CORR_VTREF_KK |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `J_1TPBUPL` | Branch Code | CHAR | 5 | 0 | — | BCODE |
|  | `INCOV` | Incoterms Version | CHAR | 4 | 0 | TINCV | INCOV |
|  | `INCO2_L` | Incoterms Location 1 | CHAR | 70 | 0 | — | INCO2_L |
|  | `INCO3_L` | Incoterms Location 2 | CHAR | 70 | 0 | — | INCO3_L |
|  | `INCO2_KEY` | Incoterm Location 1 - Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_1_KEY |
|  | `INCO3_KEY` | Incoterm Location 2 - Place of Delivery | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_2_KEY |
|  | `INCO4_KEY` | Incoterm - Deviating Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_DEV_PLACE_DEST_KEY |
|  | `PACKNO` | Package number | NUMC | 10 | 0 | ESLH | PACKNO |
|  | `PEROP_BEG` | Period of Performance Start Date | DATS | 8 | 0 | — | FM_PEROP_SD_LOW |
|  | `PEROP_END` | Period of Performance End Date | DATS | 8 | 0 | — | FM_PEROP_SD_HIGH |
|  | `STCODE` | LST CST applicability code | CHAR | 3 | 0 | * | J_1ISTCODE |
|  | `FORMC1` | Form Type | CHAR | 3 | 0 | * | J_1IFORTYP |
|  | `FORMC2` | Form Type | CHAR | 3 | 0 | * | J_1IFORTYP |
|  | `STEUC` | Control code for consumption taxes in foreign trade | CHAR | 16 | 0 | — | STEUC |
|  | `COMPREAS` | Abbreviation for Complaints Reason | CHAR | 4 | 0 | — | CMP_COMPREAS_COPY |
|  | `MNDID` | Unique Reference to Mandate for each Payee | CHAR | 35 | 0 | — | SEPA_MNDID |
|  | `PAY_TYPE` | SEPA: Payment Type | CHAR | 1 | 0 | — | SEPA_PAY_TYPE |
|  | `SEPON` | SEPA-Relevance | CHAR | 1 | 0 | — | SD_SEPA_FLAG |
|  | `MNDVG` | SEPA-Relevance | CHAR | 1 | 0 | — | SD_SEPA_FLAG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVKGG` | `KDKG1`, `KDKG2`, `KDKG3`, `KDKG4`, `KDKG5` |
| `T176` | `BSARK`, `BSARK_E` |
| `TCURC` | `WKWAE`, `AKWAE` |
| `TFACD` | `PERFK`, `PERRL` |
| `AD01C_PROF` | `FFPRF` |
| `ESLH` | `PACKNO` |
| `FPLA` | `FPLNR` |
| `J_1ADTYP` | `J_1ADTYP` |
| `J_1AFITP` | `J_1AFITP` |
| `J_1AGICD` | `J_1AGICD` |
| `J_1AINFT20` | `J_1AINDXP` |
| `J_1ARFZ` | `J_1ARFZ` |
| `J_1ATXREL` | `J_1ATXREL` |
| `MARA` | `TRMTYP` |
| `T000` | `MANDT` |
| `T005S` | `J_1AREGIO` |
| `T040` | `MSCHL` |
| `T040S` | `MANSP` |
| `T042Z` | `ZLSCH` |
| `T151` | `KDGRP` |
| `T171` | `BZIRK` |
| `T173` | `VSART` |
| `T188` | `KONDA` |
| `T189` | `PLTYP` |
| `T691M` | `ABSSC` |
| `TBMOT` | `BEMOT` |
| `TFKB` | `FKBER` |
| `TINC` | `INCO1` |
| `TINCV` | `INCOV` |
| `TSAB` | `ABTNR` |
| `TVDC` | `DELCO` |
| `TVKT` | `KTGRD` |
| `TVSAK` | `SDABW` |
| `TVTY` | `TRATY` |
| `WAKH` | `WAKTION` |
| `WWMI` | `WMINR` |
