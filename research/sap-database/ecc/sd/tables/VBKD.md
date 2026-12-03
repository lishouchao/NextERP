# VBKD — SAP ECC 表结构

- **字段总数**: 107
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN | VBUK | CHAR | 10 | 0 |
| `POSNR` | Item number of the SD document | POSNR | VBUP | NUMC | 6 | 0 |
| `KONDA` | Price group (customer) | KONDA | T188 | CHAR | 2 | 0 |
| `KDGRP` | Customer group | KDGRP | T151 | CHAR | 2 | 0 |
| `BZIRK` | Sales district | BZIRK | T171 | CHAR | 6 | 0 |
| `PLTYP` | Price list type | PLTYP | T189 | CHAR | 2 | 0 |
| `INCO1` | Incoterms (Part 1) | INCO1 | TINC | CHAR | 3 | 0 |
| `INCO2` | Incoterms (Part 2) | INCO2 | — | CHAR | 28 | 0 |
| `KZAZU` | Order Combination Indicator | KZAZU_D | — | CHAR | 1 | 0 |
| `PERFK` | Invoice dates (calendar identification) | PERFK | TFACD | CHAR | 2 | 0 |
| `PERRL` | Invoice list schedule (calendar identification) | PERRL | TFACD | CHAR | 2 | 0 |
| `MRNKZ` | Manual invoice maintenance | MRNKZ | — | CHAR | 1 | 0 |
| `KURRF` | Exchange rate for FI postings | KURRF | — | DEC | 9 | 5 |
| `VALTG` | Additional value days | VALTG | — | NUMC | 2 | 0 |
| `VALDT` | Fixed value date | VALDT | — | DATS | 8 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `ZLSCH` | Payment Method | SCHZW_BSEG | T042Z | CHAR | 1 | 0 |
| `KTGRD` | Account assignment group for this customer | KTGRD | TVKT | CHAR | 2 | 0 |
| `KURSK` | Exchange Rate for Price Determination | KURSK | — | DEC | 9 | 5 |
| `PRSDT` | Date for pricing and exchange rate | PRSDT | — | DATS | 8 | 0 |
| `FKDAT` | Billing date for billing index and printout | FKDAT | — | DATS | 8 | 0 |
| `FBUDA` | Date on which services rendered | FBUDA | — | DATS | 8 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `POPER` | Posting period | POPER | — | NUMC | 3 | 0 |
| `STCUR` | Exchange rate for statistics | STCUR | — | DEC | 9 | 5 |
| `MSCHL` | Dunning key | MSCHL | T040 | CHAR | 1 | 0 |
| `MANSP` | Dunning block | MANSP | T040S | CHAR | 1 | 0 |
| `FPLNR` | Billing plan number / invoicing plan number | FPLNR | FPLA | CHAR | 10 | 0 |
| `WAKTION` | Promotion | WAKTION | WAKH | CHAR | 10 | 0 |
| `ABSSC` | Payment guarantee procedure | ABSSCHE_CM | T691M | CHAR | 6 | 0 |
| `LCNUM` | Financial doc. processing: Internal financial doc. number | LCNUM | AKKP | CHAR | 10 | 0 |
| `J_1AFITP` | Tax type | J_1AFITP_D | J_1AFITP | CHAR | 2 | 0 |
| `J_1ARFZ` | Reason for zero VAT | J_1ARFZVAT | J_1ARFZ | CHAR | 1 | 0 |
| `J_1AREGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `J_1AGICD` | Activity Code for Gross Income Tax | J_1AGICD_D | J_1AGICD | CHAR | 2 | 0 |
| `J_1ADTYP` | Distribution Type for Employment Tax | J_1ADTYP_D | J_1ADTYP | CHAR | 2 | 0 |
| `J_1ATXREL` | Tax relevant classification | J_1ATXREL_ | J_1ATXREL | CHAR | 10 | 0 |
| `ABTNR` | Department number | ABTNR | TSAB | CHAR | 4 | 0 |
| `EMPST` | Receiving point | EMPST | — | CHAR | 25 | 0 |
| `BSTKD` | Customer purchase order number | BSTKD | — | CHAR | 35 | 0 |
| `BSTDK` | Customer purchase order date | BSTDK | — | DATS | 8 | 0 |
| `BSARK` | Customer purchase order type | BSARK | T176 | CHAR | 4 | 0 |
| `IHREZ` | Your Reference | IHREZ | — | CHAR | 12 | 0 |
| `BSTKD_E` | Ship-to Party's Purchase Order Number | BSTKD_E | — | CHAR | 35 | 0 |
| `BSTDK_E` | Ship-to party's PO date | BSTDK_E | — | DATS | 8 | 0 |
| `BSARK_E` | Ship-to party purchase order type | BSARK_E | T176 | CHAR | 4 | 0 |
| `IHREZ_E` | Ship-to party character | IHREZ_E | — | CHAR | 12 | 0 |
| `POSEX_E` | Item Number of the Underlying Purchase Order | POSEX_E | — | CHAR | 6 | 0 |
| `KURSK_DAT` | Translation Date | WWERT_D | — | DATS | 8 | 0 |
| `KURRF_DAT` | Translation Date | WWERT_D | — | DATS | 8 | 0 |
| `KDKG1` | Customer condition group 1 | KDKG1 | TVKGG | CHAR | 2 | 0 |
| `KDKG2` | Customer condition group 2 | KDKG2 | TVKGG | CHAR | 2 | 0 |
| `KDKG3` | Customer condition group 3 | KDKG3 | TVKGG | CHAR | 2 | 0 |
| `KDKG4` | Customer condition group 4 | KDKG4 | TVKGG | CHAR | 2 | 0 |
| `KDKG5` | Customer condition group 5 | KDKG5 | TVKGG | CHAR | 2 | 0 |
| `WKWAE` | Value contract currency | WKWAE | TCURC | CUKY | 5 | 0 |
| `WKKUR` | Exchange rate in value contract currency | WKKUR | — | DEC | 9 | 5 |
| `AKWAE` | Currency key for letter-of-credit procg in foreign trade | AKWAE | TCURC | CUKY | 5 | 0 |
| `AKKUR` | Exchange rate for letter-of-credit procg in foreign trade | AKKUR | — | DEC | 9 | 5 |
| `AKPRZ` | Depreciation percentage for financial document processing | AKPRZ | — | DEC | 5 | 2 |
| `J_1AINDXP` | Inflation Index | J_1AINDXP | J_1AINFT20 | CHAR | 5 | 0 |
| `J_1AIDATEP` | Indexing base date | J_1AIDATES | — | DATS | 8 | 0 |
| `BSTKD_M` | Customer PO number as matchcode field | BSTKD_M | — | CHAR | 35 | 0 |
| `DELCO` | Agreed delivery time | DELCO | TVDC | CHAR | 3 | 0 |
| `FFPRF` | Dynamic Item Processor Profile | AD01PROFNR | AD01C_PROF | CHAR | 8 | 0 |
| `BEMOT` | Accounting Indicator | BEMOT | TBMOT | CHAR | 2 | 0 |
| `FAKTF` | Billing form | FAKTF | — | CHAR | 2 | 0 |
| `RRREL` | Revenue recognition category | RR_RELTYP | — | CHAR | 1 | 0 |
| `ACDATV` | Proposed start date for accrual period | RR_ACDATV | — | CHAR | 1 | 0 |
| `VSART` | Shipping type | VSARTTR | T173 | CHAR | 2 | 0 |
| `TRATY` | Means-of-Transport Type | TRATY | TVTY | CHAR | 4 | 0 |
| `TRMTYP` | Means of Transport | TRMTYP | MARA | CHAR | 18 | 0 |
| `SDABW` | Special processing indicator | SDABW | TVSAK | CHAR | 4 | 0 |
| `WMINR` | Product catalog number | WMINR | WWMI | CHAR | 10 | 0 |
| `FKBER` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |
| `PODKZ` | Relevant for POD processing | PODKZ | — | CHAR | 1 | 0 |
| `CAMPAIGN` | Generic project planning: GUID from external R/3 system | CGPL_GUID16_R3 | — | RAW | 16 | 0 |
| `VKONT` | Contract Account Number | CORR_VKONT_KK | — | CHAR | 12 | 0 |
| `DPBP_REF_FPLNR` | Billing plan number / invoicing plan number | FPLNR | — | CHAR | 10 | 0 |
| `DPBP_REF_FPLTR` | Item for billing plan/invoice plan/payment cards | FPLTR | — | NUMC | 6 | 0 |
| `REVSP` | Revenue Distribution Type | RR_REVSP | — | CHAR | 1 | 0 |
| `REVEVTYP` | Revenue Event Type (Customizing) | RR_REVEVTYP_CUST | — | CHAR | 1 | 0 |
| `VTREF` | Reference Specifications from Contract | CORR_VTREF_KK | — | CHAR | 20 | 0 |
| `PEROP_BEG` | Period of Performance Start Date | FM_PEROP_SD_LOW | — | DATS | 8 | 0 |
| `PEROP_END` | Period of Performance End Date | FM_PEROP_SD_HIGH | — | DATS | 8 | 0 |
| `STCODE` | LST CST applicability code | J_1ISTCODE | — | CHAR | 3 | 0 |
| `FORMC1` | Form Type | J_1IFORTYP | — | CHAR | 3 | 0 |
| `FORMC2` | Form Type | J_1IFORTYP | — | CHAR | 3 | 0 |
| `STEUC` | Control code for consumption taxes in foreign trade | STEUC | — | CHAR | 16 | 0 |
| `OIC_TIME` | Time for time-pricing | OIC_TIME | — | TIMS | 6 | 0 |
| `OITITLE` | Location of title transfer for Incoterms purposes | OIC_TITLE | — | CHAR | 1 | 0 |
| `OIPTRM1` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM2` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM3` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM4` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM5` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM6` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM7` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM8` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPTRM9` | Payment terms for invoice cycle X | OIA_PTRM | — | CHAR | 4 | 0 |
| `OIPFLIC` | IS-OIL partner function for tax exemption license | OIH_PFLIC | TPAR | CHAR | 2 | 0 |
| `COMPREAS` | Abbreviation for Complaints Reason | CMP_COMPREAS_COPY | — | CHAR | 4 | 0 |
| `MNDID` | Unique Referene to Mandate per Payment Recipient | SEPA_MNDID | — | CHAR | 35 | 0 |
| `PAY_TYPE` | SEPA: Transaction Type | SEPA_PAY_TYPE | — | CHAR | 1 | 0 |
| `SEPON` | SEPA-Relevance | SD_SEPA_FLAG | — | CHAR | 1 | 0 |
| `MNDVG` | SEPA-Relevance | SD_SEPA_FLAG | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVKGG` | `KDKG1`, `KDKG2`, `KDKG3`, `KDKG4`, `KDKG5` |
| `T176` | `BSARK`, `BSARK_E` |
| `TCURC` | `WKWAE`, `AKWAE` |
| `TFACD` | `PERFK`, `PERRL` |
| `AD01C_PROF` | `FFPRF` |
| `AKKP` | `LCNUM` |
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
| `TPAR` | `OIPFLIC` |
| `TSAB` | `ABTNR` |
| `TVDC` | `DELCO` |
| `TVKT` | `KTGRD` |
| `TVSAK` | `SDABW` |
| `TVTY` | `TRATY` |
| `VBUK` | `VBELN` |
| `VBUP` | `POSNR` |
| `WAKH` | `WAKTION` |
| `WWMI` | `WMINR` |
