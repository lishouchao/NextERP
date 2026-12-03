# KNVV — SAP S/4HANA 表结构

> SAP table KNVV has 5 primary key fields: MANDT,KUNNR,VKORG,VTWEG,SPART.

- **字段总数**: 107
- **主键字段**: 5
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KUNNR` | Customer Number | CHAR | 10 |
| 3 | `VKORG` | Sales Organization | CHAR | 4 |
| 4 | `VTWEG` | Distribution Channel | CHAR | 2 |
| 5 | `SPART` | Division | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KUNNR` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNNR |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVTW | VTWEG |
| 🔑 | `SPART` | Division | CHAR | 2 | 0 | TSPA | SPART |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `BEGRU` | Authorization Group | CHAR | 4 | 0 | — | BEGRU |
|  | `LOEVM` | Deletion flag for customer (sales level) | CHAR | 1 | 0 | — | LOEVM_V |
|  | `VERSG` | Customer Statistics Group | CHAR | 1 | 0 | TVSD | STGKU |
|  | `AUFSD` | Customer order block (sales area) | CHAR | 2 | 0 | TVAST | AUFSD_V |
|  | `KALKS` | Customer Classification for Pricing Procedure Determination | CHAR | 2 | 0 | TVKD | KALKS |
|  | `KDGRP` | Customer Group | CHAR | 2 | 0 | T151 | KDGRP |
|  | `BZIRK` | Sales District | CHAR | 6 | 0 | T171 | BZIRK |
|  | `KONDA` | Customer Price Group | CHAR | 2 | 0 | T188 | KONDA |
|  | `PLTYP` | Price List Type | CHAR | 2 | 0 | T189 | PLTYP |
|  | `AWAHR` | Order Probability of the Item | NUMC | 3 | 0 | — | AWAHR |
|  | `INCO1` | Incoterms (Part 1) | CHAR | 3 | 0 | TINC | INCO1 |
|  | `INCO2` | Incoterms (Part 2) | CHAR | 28 | 0 | — | INCO2 |
|  | `LIFSD` | Customer delivery block (sales area) | CHAR | 2 | 0 | TVLS | LIFSD_V |
|  | `AUTLF` | Complete Delivery Defined for Each Sales Order? | CHAR | 1 | 0 | — | AUTLF |
|  | `ANTLF` | Maximum Number of Partial Deliveries Allowed Per Item | DEC | 1 | 0 | — | ANTLF |
|  | `KZTLF` | Partial delivery at item level | CHAR | 1 | 0 | — | KZTLF |
|  | `KZAZU` | Order Combination Indicator | CHAR | 1 | 0 | — | KZAZU_D |
|  | `CHSPL` | Batch split allowed | CHAR | 1 | 0 | — | CHSPL |
|  | `LPRIO` | Delivery Priority | NUMC | 2 | 0 | TPRIO | LPRIO |
|  | `EIKTO` | Shipper's (Our) Account Number at the Customer or Vendor | CHAR | 12 | 0 | — | EIKTO |
|  | `VSBED` | Shipping Conditions | CHAR | 2 | 0 | TVSB | VSBED |
|  | `FAKSD` | Billing block for customer (sales and distribution) | CHAR | 2 | 0 | TVFS | FAKSD_V |
|  | `MRNKZ` | Manual Invoice Maintenance | CHAR | 1 | 0 | — | MRNKZ |
|  | `PERFK` | Invoice Dates (Calendar Identification) | CHAR | 2 | 0 | TFACD | PERFK |
|  | `PERRL` | Invoice List Schedule (calendar identification) | CHAR | 2 | 0 | TFACD | PERRL |
|  | `KVAKZ` | Cost estimate indicator (inactive) | CHAR | 1 | 0 | — | KVAKZ |
|  | `KVAWT` | Value limit for cost estimate (inactive) | CURR | 13 | 2 | — | KVAWT |
|  | `WAERS` | Currency | CUKY | 5 | 0 | TCURC | WAERS_V02D |
|  | `KLABC` | Customer classification (ABC analysis) | CHAR | 2 | 0 | — | KLABC |
|  | `KTGRD` | Account Assignment Group for this Customer | CHAR | 2 | 0 | TVKT | KTGRD |
|  | `ZTERM` | Terms of payment key | CHAR | 4 | 0 | — | DZTERM |
|  | `VWERK` | Delivering Plant (Own or External) | CHAR | 4 | 0 | TVKWZ | DWERK_EXT |
|  | `VKGRP` | Sales group | CHAR | 3 | 0 | TVBVK | VKGRP |
|  | `VKBUR` | Sales office | CHAR | 4 | 0 | TVBUR | VKBUR |
|  | `VSORT` | Item proposal | CHAR | 10 | 0 | — | VSORT |
|  | `KVGR1` | Customer Group 1 | CHAR | 3 | 0 | TVV1 | KVGR1 |
|  | `KVGR2` | Customer Group 2 | CHAR | 3 | 0 | TVV2 | KVGR2 |
|  | `KVGR3` | Customer Group 3 | CHAR | 3 | 0 | TVV3 | KVGR3 |
|  | `KVGR4` | Customer Group 4 | CHAR | 3 | 0 | TVV4 | KVGR4 |
|  | `KVGR5` | Customer Group 5 | CHAR | 3 | 0 | TVV5 | KVGR5 |
|  | `BOKRE` | Indicator: Customer Is Rebate-Relevant | CHAR | 1 | 0 | — | BOKRE |
|  | `BOIDT` | Start of validity per.for the rebate index for the customer | DATS | 8 | 0 | — | BOIDT |
|  | `KURST` | Exchange Rate Type | CHAR | 4 | 0 | TCURV | KURST |
|  | `PRFRE` | Relevant for price determination ID | CHAR | 1 | 0 | — | PRFRE |
|  | `PRAT1` | ID for product attribute 1 | CHAR | 1 | 0 | — | KUAT1 |
|  | `PRAT2` | ID for product attribute 2 | CHAR | 1 | 0 | — | KUAT2 |
|  | `PRAT3` | ID for product attribute 3 | CHAR | 1 | 0 | — | KUAT3 |
|  | `PRAT4` | ID for product attribute 4 | CHAR | 1 | 0 | — | KUAT4 |
|  | `PRAT5` | ID for product attribute 5 | CHAR | 1 | 0 | — | KUAT5 |
|  | `PRAT6` | ID for product attribute 6 | CHAR | 1 | 0 | — | KUAT6 |
|  | `PRAT7` | ID for product attribute 7 | CHAR | 1 | 0 | — | KUAT7 |
|  | `PRAT8` | ID for product attribute 8 | CHAR | 1 | 0 | — | KUAT8 |
|  | `PRAT9` | ID for product attribute 9 | CHAR | 1 | 0 | — | KUAT9 |
|  | `PRATA` | ID for product attribute 10 | CHAR | 1 | 0 | — | KUATA |
|  | `KABSS` | Customer payment guarantee procedure | CHAR | 4 | 0 | T691P | KABSSCH_CM |
|  | `KKBER` | Credit control area | CHAR | 4 | 0 | T014 | KKBER |
|  | `CASSD` | Sales Block for Customer (Sales Area) | CHAR | 2 | 0 | — | CASSD_V |
|  | `RDOFF` | Switch off rounding? | CHAR | 1 | 0 | — | RDOFF |
|  | `AGREL` | Indicator: Relevant for Settlement Management | CHAR | 1 | 0 | — | AGREL |
|  | `MEGRU` | Unit of Measure Group | CHAR | 4 | 0 | TWMEG | MEGRU |
|  | `UEBTO` | Overdelivery Tolerance | DEC | 3 | 1 | — | UEBTO |
|  | `UNTTO` | Underdelivery Tolerance | DEC | 3 | 1 | — | UNTTO |
|  | `UEBTK` | Unlimited Overdelivery Allowed | CHAR | 1 | 0 | — | UEBTK_V |
|  | `PVKSM` | Customer procedure for product proposal | CHAR | 2 | 0 | TPVD | PVKSM |
|  | `PODKZ` | Relevant for POD processing | CHAR | 1 | 0 | — | PODKZ |
|  | `PODTG` | Timeframe for Confirmation of POD | DEC | 11 | 0 | — | PODTG |
|  | `BLIND` | Index Structure Active for Subsequent Settlement | CHAR | 1 | 0 | — | BLIND_SD |
|  | `CARRIER_NOTIF` | Carrier is to be notified | CHAR | 1 | 0 | — | /SPE/CARRIER_NOTIF |
|  | `CVP_XBLCK_V` | Business Purpose Completed Flag | CHAR | 1 | 0 | — | CVP_XBLCK |
|  | `INCOV` | Incoterms Version | CHAR | 4 | 0 | TINCV | INCOV |
|  | `INCO2_L` | Incoterms Location 1 | CHAR | 70 | 0 | — | INCO2_L |
|  | `INCO3_L` | Incoterms Location 2 | CHAR | 70 | 0 | — | INCO3_L |
|  | `INCO2_KEY` | Incoterm Location 1 - Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_1_KEY |
|  | `INCO3_KEY` | Incoterm Location 2 - Place of Delivery | RAW | 16 | 0 | — | /SCMTMS/INC_LOC_2_KEY |
|  | `INCO4_KEY` | Incoterm - Deviating Place of Destination | RAW | 16 | 0 | — | /SCMTMS/INC_DEV_PLACE_DEST_KEY |
|  | `KNVV_EEW_CONTACT` | Data element Extension for Contact | CHAR | 1 | 0 | — | KNVV_EEW_CONTACT |
|  | `STATUS_OBJ_GUID` | Globally Unique Identifier | RAW | 16 | 0 | — | GUID |
|  | `BILLPLAN_PROC` | Billing Plan Procedure | CHAR | 4 | 0 | * | CRMT_BILLPLAN_PROC |
|  | `KNVV_ADDR_EEW_CUST` | Customer sales addr. dep. extensibility | CHAR | 1 | 0 | — | KNVV_ADDR_EEW_CUST |
|  | `/BEV1/EMLGPFAND` | Deposit on Empties | CHAR | 1 | 0 | — | /BEV1/EMGPFAND |
|  | `/BEV1/EMLGFORTS` | Indicator for Empties Update | CHAR | 1 | 0 | — | /BEV1/EMGFORTS |
|  | `J_1NBOESL` | Exchange Key for NF Processing | CHAR | 3 | 0 | /NFM/TBOESL | /NFM/BOESL |
|  | `FSH_KVGR6` | Customer Group 6 | CHAR | 3 | 0 | FSH_TVV6 | FSH_KVGR6 |
|  | `FSH_KVGR7` | Customer Group 7 | CHAR | 3 | 0 | FSH_TVV7 | FSH_KVGR7 |
|  | `FSH_KVGR8` | Customer Group 8 | CHAR | 3 | 0 | FSH_TVV8 | FSH_KVGR8 |
|  | `FSH_KVGR9` | Customer Group 9 | CHAR | 3 | 0 | FSH_TVV9 | FSH_KVGR9 |
|  | `FSH_KVGR10` | Customer Group 10 | CHAR | 3 | 0 | FSH_TVV10 | FSH_KVGR10 |
|  | `FSH_GRREG` | Grouping Rule | CHAR | 4 | 0 | FSH_GRRG_W | FSH_GRREG |
|  | `FSH_RESGY` | Release Strategy | CHAR | 4 | 0 | FSH_RESG_W | FSH_RESGY |
|  | `FSH_SC_CID` | Customer/Supplier Identifier | CHAR | 2 | 0 | FSH_SC_VCIDS | FSH_SC_CID |
|  | `FSH_VAS_DETC` | VAS Determination Mode | CHAR | 1 | 0 | — | FSH_VAS_DETC |
|  | `FSH_VAS_CG` | Value-Added Services Customer Group | CHAR | 3 | 0 | FSH_VAS_CG | FSH_VAS_CG_D |
|  | `FSH_GRSGY` | ARUN Grouping Strategy | CHAR | 4 | 0 | FSH_GRSG_W | FSH_GRSGY |
|  | `FSH_SS` | Order Scheduling Strategy | CHAR | 3 | 0 | FSH_OSS | FSH_SCH_STY |
|  | `FSH_FRATE` | Fill Rate % | NUMC | 3 | 0 | — | FSH_FRATE |
|  | `FSH_FRATE_AGG_LEVEL` | Fill Rate Aggregation Level | CHAR | 1 | 0 | — | FSH_FRATE_AGG_LEVEL |
|  | `FSH_MSOCDC` | Distribution Center of Customer | CHAR | 10 | 0 | KNA1 | FSH_MSOCDC |
|  | `FSH_MSOPID` | Customer Identification in the Partner System | CHAR | 20 | 0 | — | FSH_MSOPID |
|  | `RFM_PSST_RULE` | PSST Grouping Rule | CHAR | 4 | 0 | — | RFM_PSST_RULE |
|  | `RFM_PSST_EXCLUDE` | Exclude from PSST Grouping Rule Determination | CHAR | 1 | 0 | — | RFM_PSST_EXCLUDE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR`, `FSH_MSOCDC` |
| `TFACD` | `PERFK`, `PERRL` |
| `/NFM/TBOESL` | `J_1NBOESL` |
| `FSH_GRRG_W` | `FSH_GRREG` |
| `FSH_GRSG_W` | `FSH_GRSGY` |
| `FSH_OSS` | `FSH_SS` |
| `FSH_RESG_W` | `FSH_RESGY` |
| `FSH_SC_VCIDS` | `FSH_SC_CID` |
| `FSH_TVV10` | `FSH_KVGR10` |
| `FSH_TVV6` | `FSH_KVGR6` |
| `FSH_TVV7` | `FSH_KVGR7` |
| `FSH_TVV8` | `FSH_KVGR8` |
| `FSH_TVV9` | `FSH_KVGR9` |
| `FSH_VAS_CG` | `FSH_VAS_CG` |
| `T000` | `MANDT` |
| `T014` | `KKBER` |
| `T151` | `KDGRP` |
| `T171` | `BZIRK` |
| `T188` | `KONDA` |
| `T189` | `PLTYP` |
| `T691P` | `KABSS` |
| `TCURC` | `WAERS` |
| `TCURV` | `KURST` |
| `TINC` | `INCO1` |
| `TINCV` | `INCOV` |
| `TPRIO` | `LPRIO` |
| `TPVD` | `PVKSM` |
| `TSPA` | `SPART` |
| `TVAST` | `AUFSD` |
| `TVBUR` | `VKBUR` |
| `TVBVK` | `VKGRP` |
| `TVFS` | `FAKSD` |
| `TVKD` | `KALKS` |
| `TVKO` | `VKORG` |
| `TVKT` | `KTGRD` |
| `TVKWZ` | `VWERK` |
| `TVLS` | `LIFSD` |
| `TVSB` | `VSBED` |
| `TVSD` | `VERSG` |
| `TVTW` | `VTWEG` |
| `TVV1` | `KVGR1` |
| `TVV2` | `KVGR2` |
| `TVV3` | `KVGR3` |
| `TVV4` | `KVGR4` |
| `TVV5` | `KVGR5` |
| `TWMEG` | `MEGRU` |
