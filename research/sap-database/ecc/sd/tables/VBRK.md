# VBRK — SAP ECC 表结构

- **字段总数**: 126
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Billing Document | VBELN_VF | VBUK | CHAR | 10 | 0 |
| `FKART` | Billing Type | FKART | TVFK | CHAR | 4 | 0 |
| `FKTYP` | Billing category | FKTYP | — | CHAR | 1 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `WAERK` | SD Document Currency | WAERK | TCURC | CUKY | 5 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `KALSM` | Sales and Distribution: Pricing Procedure in Pricing | KALSMASD | T683 | CHAR | 6 | 0 |
| `KNUMV` | Number of the document condition | KNUMV | — | CHAR | 10 | 0 |
| `VSBED` | Shipping Conditions | VSBED | TVSB | CHAR | 2 | 0 |
| `FKDAT` | Billing date for billing index and printout | FKDAT | — | DATS | 8 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `POPER` | Posting period | POPER | — | NUMC | 3 | 0 |
| `KONDA` | Price group (customer) | KONDA | T188 | CHAR | 2 | 0 |
| `KDGRP` | Customer group | KDGRP | T151 | CHAR | 2 | 0 |
| `BZIRK` | Sales district | BZIRK | T171 | CHAR | 6 | 0 |
| `PLTYP` | Price list type | PLTYP | T189 | CHAR | 2 | 0 |
| `INCO1` | Incoterms (Part 1) | INCO1 | TINC | CHAR | 3 | 0 |
| `INCO2` | Incoterms (Part 2) | INCO2 | — | CHAR | 28 | 0 |
| `EXPKZ` | Export indicator | EXPKZ | — | CHAR | 1 | 0 |
| `RFBSK` | Status for transfer to accounting | RFBSK | — | CHAR | 1 | 0 |
| `MRNKZ` | Manual invoice maintenance | MRNKZ | — | CHAR | 1 | 0 |
| `KURRF` | Exchange rate for FI postings | KURRF | — | DEC | 9 | 5 |
| `CPKUR` | ID:Exchange rate setting (no new rate determ.in bill.doc.) | CPKUR | — | CHAR | 1 | 0 |
| `VALTG` | Additional value days | VALTG | — | NUMC | 2 | 0 |
| `VALDT` | Fixed value date | VALDT | — | DATS | 8 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `ZLSCH` | Payment Method | SCHZW_BSEG | T042Z | CHAR | 1 | 0 |
| `KTGRD` | Account assignment group for this customer | KTGRD | TVKT | CHAR | 2 | 0 |
| `LAND1` | Country of Destination | LLAND | T005 | CHAR | 3 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `COUNC` | County Code | COUNC | T005E | CHAR | 3 | 0 |
| `CITYC` | City Code | CITYC | T005G | CHAR | 4 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `TAXK1` | Tax classification 1 for customer | TAXK1 | — | CHAR | 1 | 0 |
| `TAXK2` | Tax classification 2 for customer | TAXK2 | — | CHAR | 1 | 0 |
| `TAXK3` | Tax classification 3 for customer | TAXK3 | — | CHAR | 1 | 0 |
| `TAXK4` | Tax Classification 4 Customer | TAXK4 | — | CHAR | 1 | 0 |
| `TAXK5` | Tax classification 5 for customer | TAXK5 | — | CHAR | 1 | 0 |
| `TAXK6` | Tax classification 6 for customer | TAXK6 | — | CHAR | 1 | 0 |
| `TAXK7` | Tax classification 7 for customer | TAXK7 | — | CHAR | 1 | 0 |
| `TAXK8` | Tax classification 8 for customer | TAXK8 | — | CHAR | 1 | 0 |
| `TAXK9` | Tax classification 9 for customer | TAXK9 | — | CHAR | 1 | 0 |
| `NETWR` | Net Value in Document Currency | NETWR | — | CURR | 15 | 2 |
| `ZUKRI` | Combination criteria in the billing document | DZUKRI | — | CHAR | 40 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERZET` | Entry time | ERZET | — | TIMS | 6 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `STAFO` | Update group for statistics update | STAFO | — | CHAR | 6 | 0 |
| `KUNRG` | Payer | KUNRG | KNA1 | CHAR | 10 | 0 |
| `KUNAG` | Sold-to party | KUNAG | KNA1 | CHAR | 10 | 0 |
| `MABER` | Dunning Area | MABER | T047M | CHAR | 2 | 0 |
| `STWAE` | Statistics currency | STWAE | TCURC | CUKY | 5 | 0 |
| `EXNUM` | Number of foreign trade data in MM and SD documents | EXNUM | EIKP | CHAR | 10 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `SFAKN` | Cancelled billing document number | SFAKN | VBUK | CHAR | 10 | 0 |
| `KNUMA` | Agreement (various conditions grouped together) | KNUMA | KONA | CHAR | 10 | 0 |
| `FKART_RL` | Invoice list type | FKART_RL | TVFK | CHAR | 4 | 0 |
| `FKDAT_RL` | Billing date for the invoice list | FKDAT_RL | — | DATS | 8 | 0 |
| `KURST` | Exchange Rate Type | KURST | TCURV | CHAR | 4 | 0 |
| `MSCHL` | Dunning key | MSCHL | T040 | CHAR | 1 | 0 |
| `MANSP` | Dunning block | MANSP | T040S | CHAR | 1 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `KKBER` | Credit control area | KKBER | T014 | CHAR | 4 | 0 |
| `KNKLI` | Customer's account number with credit limit reference | KNKLI | KNA1 | CHAR | 10 | 0 |
| `CMWAE` | Currency key of credit control area | WAERS_CM | TCURC | CUKY | 5 | 0 |
| `CMKUF` | Credit data exchange rate at billing document rate | CMKUF | — | DEC | 9 | 5 |
| `HITYP_PR` | Hierarchy type for pricing | HITYP_PR | THIT | CHAR | 1 | 0 |
| `BSTNK_VF` | Customer purchase order number | BSTKD | — | CHAR | 35 | 0 |
| `VBUND` | Company ID of trading partner | RASSC | T880 | CHAR | 6 | 0 |
| `FKART_AB` | Accrual billing type | FKART_AB | — | CHAR | 4 | 0 |
| `KAPPL` | Application | KAPPL | — | CHAR | 2 | 0 |
| `LANDTX` | Tax departure country | LANDTX | — | CHAR | 3 | 0 |
| `STCEG_H` | Origin of sales tax ID number | STCEG_H | — | CHAR | 1 | 0 |
| `STCEG_L` | Country of Sales Tax ID Number | STCEG_L | — | CHAR | 3 | 0 |
| `XBLNR` | Reference Document Number | XBLNR_V1 | — | CHAR | 16 | 0 |
| `ZUONR` | Assignment number | ORDNR_V | — | CHAR | 18 | 0 |
| `MWSBK` | Tax amount in document currency | MWSBP | — | CURR | 13 | 2 |
| `LOGSYS` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `FKSTO` | Billing document is cancelled | FKSTO | — | CHAR | 1 | 0 |
| `XEGDR` | Indicator: Triangular deal within the EU ? | XEGDR | — | CHAR | 1 | 0 |
| `RPLNR` | Number of payment card plan type | RPLNR | FPLA | CHAR | 10 | 0 |
| `LCNUM` | Financial doc. processing: Internal financial doc. number | LCNUM | AKKP | CHAR | 10 | 0 |
| `J_1AFITP` | Tax type | J_1AFITP_D | J_1AFITP | CHAR | 2 | 0 |
| `KURRF_DAT` | Translation Date | WWERT_D | — | DATS | 8 | 0 |
| `AKWAE` | Currency key for letter-of-credit procg in foreign trade | AKWAE | TCURC | CUKY | 5 | 0 |
| `AKKUR` | Exchange rate for letter-of-credit procg in foreign trade | AKKUR | — | DEC | 9 | 5 |
| `KIDNO` | Payment Reference | KIDNO | — | CHAR | 30 | 0 |
| `BVTYP` | Partner Bank Type | BVTYP | — | CHAR | 4 | 0 |
| `NUMPG` | Number of pages of invoice | J_1ANOPG | — | NUMC | 3 | 0 |
| `BUPLA` | Business Place | BUPLA | J_1BBRANCH | CHAR | 4 | 0 |
| `VKONT` | Contract Account Number | CORR_VKONT_KK | — | CHAR | 12 | 0 |
| `FKK_DOCSTAT` | Additional Status Transfer to Fin. Accounting (Res. RFBSK) | DOCSTAT_KK | — | CHAR | 1 | 0 |
| `NRZAS` | Character Field of Length 12 | CHAR12 | — | CHAR | 12 | 0 |
| `SPE_BILLING_IND` | EWM Billing Indicator | /SPE/DE_BILLING_IND | — | CHAR | 1 | 0 |
| `VTREF` | Reference Specifications from Contract | CORR_VTREF_KK | — | CHAR | 20 | 0 |
| `FK_SOURCE_SYS` | Source System | FK_SOURCE_SYS | — | CHAR | 10 | 0 |
| `FKTYP_CRM` | Billing Category in CRM | FKTYP_CRM | — | CHAR | 1 | 0 |
| `STGRD` | Reason for Reversal | STGRD | T041C | CHAR | 2 | 0 |
| `VBTYP_EXT` | Extension of SD Document Category | TDD_VBTYP_EXT | — | CHAR | 4 | 0 |
| `DPC_REL` | Flag: DPC relevant | /SAPPCE/DPC_REL | — | CHAR | 1 | 0 |
| `OICHEADOFF` | Head office account number (in branch accounts) | KNRZE | — | CHAR | 10 | 0 |
| `OIC_INPD` | Invoice pricing date rule | OIC_INPD | — | CHAR | 1 | 0 |
| `OINETCYC` | Netting cycle (FI blocking indicator) | OIA_NETCYC | T008 | CHAR | 1 | 0 |
| `OIEXGNUM` | Exchange agreement number | OIA_EXGNUM | — | CHAR | 10 | 0 |
| `OIEXGTYP` | Exchange type | OIA_EXGTYP | — | CHAR | 4 | 0 |
| `OIFEEPD` | Fee pricing date | OIA_FEEPD | — | CHAR | 1 | 0 |
| `OIRIINVDOC` | SSR invoicing - invoicing document type | OIRI_INVDOC | — | CHAR | 3 | 0 |
| `OIRIPBLNR` | Business location identifier (IS-Oil MRN) | OIF_PBLNR | — | CHAR | 10 | 0 |
| `OIRICOMMCAL` | Calendar for monthly commission recalculation | OIRI_COMMCAL | — | CHAR | 2 | 0 |
| `OIRIDCLAIM` | Daily claim document | OIRI_DCLAIM | — | CHAR | 1 | 0 |
| `OIRIPCTOT` | Payment card total | OIRI_PCTOT | — | CURR | 15 | 2 |
| `OIRICHIND` | Clearing house document indicator | OIRI_CHIND | — | CHAR | 1 | 0 |
| `OIRMATHANDGRP` | Material handling group (IS-Oil SSR) | OIRA_MATHANDGRP | — | CHAR | 2 | 0 |
| `OIR_CHOBJ` | SSR PC: Clearing house | OIRE_CHOBJ | — | CHAR | 6 | 0 |
| `OICSDPORGINV` | Original billing document | OIC_VBELN_ORG | — | CHAR | 10 | 0 |
| `OICSDPVERNO` | Version number sequence | OIC_SDP_DVERNO | — | CHAR | 2 | 0 |
| `MNDID` | Unique Referene to Mandate per Payment Recipient | SEPA_MNDID | — | CHAR | 35 | 0 |
| `PAY_TYPE` | SEPA: Transaction Type | SEPA_PAY_TYPE | — | CHAR | 1 | 0 |
| `SEPON` | SEPA-Relevance | SD_SEPA_FLAG | — | CHAR | 1 | 0 |
| `MNDVG` | SEPA-Relevance | SD_SEPA_FLAG | — | CHAR | 1 | 0 |
| `SPPAYM` | Payment Form for Special Payment Method | SPPAYM | — | CHAR | 2 | 0 |
| `SPPORD` | Sales Order for Special Payment Method | SPPORD | — | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `WAERK`, `STWAE`, `CMWAE`, `AKWAE` |
| `KNA1` | `KUNRG`, `KUNAG`, `KNKLI` |
| `TVFK` | `FKART`, `FKART_RL` |
| `VBUK` | `VBELN`, `SFAKN` |
| `AKKP` | `LCNUM` |
| `EIKP` | `EXNUM` |
| `FPLA` | `RPLNR` |
| `J_1AFITP` | `J_1AFITP` |
| `J_1BBRANCH` | `BUPLA` |
| `KONA` | `KNUMA` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T005` | `LAND1` |
| `T005E` | `COUNC` |
| `T005G` | `CITYC` |
| `T005S` | `REGIO` |
| `T008` | `OINETCYC` |
| `T014` | `KKBER` |
| `T040` | `MSCHL` |
| `T040S` | `MANSP` |
| `T041C` | `STGRD` |
| `T042Z` | `ZLSCH` |
| `T047M` | `MABER` |
| `T151` | `KDGRP` |
| `T171` | `BZIRK` |
| `T188` | `KONDA` |
| `T189` | `PLTYP` |
| `T683` | `KALSM` |
| `T880` | `VBUND` |
| `TCURV` | `KURST` |
| `THIT` | `HITYP_PR` |
| `TINC` | `INCO1` |
| `TSPA` | `SPART` |
| `TVKO` | `VKORG` |
| `TVKT` | `KTGRD` |
| `TVSB` | `VSBED` |
| `TVTW` | `VTWEG` |
