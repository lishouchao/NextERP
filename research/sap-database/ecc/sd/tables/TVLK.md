# TVLK — SAP ECC 表结构

- **字段总数**: 65
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `LFART` | Delivery Type | LFART | — | CHAR | 4 | 0 |
| `KOPGR` | Screen sequence group for document header & item | BIFGR | TVHB | CHAR | 4 | 0 |
| `UEVOR` | F-code default for overview screen | UEVOR_VL | — | CHAR | 4 | 0 |
| `TXN08` | Number of the standard text | TXN08 | — | CHAR | 8 | 0 |
| `UMFNG` | Display Range | UMFNG | — | CHAR | 20 | 0 |
| `NUMKI` | Number range in the case of internal number assignment | NUMKI | — | CHAR | 2 | 0 |
| `NUMKE` | Number range in the case of external number assignment | NUMKE | — | CHAR | 2 | 0 |
| `NUMKIRULE` | Rule for Determining Number Ranges for Decentralized LES | LESHP_NUMKI_RULE | — | CHAR | 1 | 0 |
| `INCPO` | Increment of item number in the SD document | INCPO | — | NUMC | 6 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | TVPG | CHAR | 4 | 0 |
| `AUFER` | A sales order is required as basis for delivery | AUFER | — | CHAR | 1 | 0 |
| `DAART` | Default order type for deliveries without reference to order | DAART | TVAK | CHAR | 4 | 0 |
| `POBED` | Requirement for item that does not refer to a sales order | POBED | — | NUMC | 3 | 0 |
| `REGGR` | Dummy function | DUMMY_3 | — | CHAR | 3 | 0 |
| `REGLG` | Rule for determining the storage location for picking | REGLG | — | CHAR | 4 | 0 |
| `WAAUS` | Dummy function in length 1 | DUMMY | — | CHAR | 1 | 0 |
| `ROUTF` | New route determination: with or without a check? | ROUTF | — | CHAR | 1 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `TXTGR` | Text determination procedure | TXTGR | TTXG | CHAR | 2 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `KAPPL` | Application for output conditions | NA_KAPPL | T681A | CHAR | 2 | 0 |
| `KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |
| `KSCHL` | Output Type | NA_KSCHL | T685 | CHAR | 4 | 0 |
| `STGAK` | Statistics group for sales document type | STGAK | TVSF | CHAR | 2 | 0 |
| `CMGRL` | Delivery credit group | CMGRL | T691D | CHAR | 2 | 0 |
| `CMGRK` | Credit group for picking | CMGRK | T691D | CHAR | 2 | 0 |
| `CMGRW` | Goods issue credit group | CMGRW | T691D | CHAR | 2 | 0 |
| `QHERK` | Inspection Lot Origin | QHERK | TQ31 | CHAR | 2 | 0 |
| `TRSPG` | Shipment Blocking Reason | TRSPG | TTSG | CHAR | 2 | 0 |
| `TDIIX` | Transportation relevant indicator for delivery | TDIIX_LIEF | — | CHAR | 1 | 0 |
| `PROFIDNETZ` | Network profile | PROFIDNZPL | TCN41 | CHAR | 7 | 0 |
| `EXCOK` | Carry out legal control for sales document type | EXCOK | — | CHAR | 1 | 0 |
| `NEUTE` | Reschedule deliveries | NEUTE | — | CHAR | 1 | 0 |
| `KALSP` | Shipping: Pricing procedure | KALSP | T683 | CHAR | 6 | 0 |
| `FEHGR` | Incompletion procedure for sales document | FEHGR | TVUV | CHAR | 2 | 0 |
| `LNSPL` | Perform Delivery Split According to Warehouse Number | LNSPL | — | CHAR | 1 | 0 |
| `AVERP` | Automatic packing using packing proposal | AVERP | — | CHAR | 1 | 0 |
| `PM_ITEM_GEN` | Generation of Delivery Items for HU Packaging Materials | LESHP_ITEM_GEN | — | CHAR | 1 | 0 |
| `REGTB` | Rule for determining door and material staging area | REGTB | — | CHAR | 4 | 0 |
| `BZOPS` | Staging area determination at delivery item level? | BZOPS | — | CHAR | 1 | 0 |
| `EXCBC` | Boycott list check of standard partners f.Foreign Trade - On | EXCBC | — | CHAR | 1 | 0 |
| `EXCEM` | Embargo check of standard partners for Foreign Trade - On | EXCEM | — | CHAR | 1 | 0 |
| `EXCLG` | Indicator: Save legal control log | EXCLG | — | CHAR | 1 | 0 |
| `J_1ADOCCLS` | Document Class | J_1ADOCCL_ | J_1ADOCCLS | CHAR | 1 | 0 |
| `RFPL_SW` | Route schedule switch for delivery types | RFPL_SW | — | CHAR | 1 | 0 |
| `TSEGTP` | Event group time segment delivery header | TSEGTPLLIK | TTSEGTPLH | CHAR | 10 | 0 |
| `UVEIB` | Doc. pricing procedure for incomplete export/import data | UVEIB | T609B | CHAR | 3 | 0 |
| `DBTCH` | Distribution Mode for the Delivery | DBTCH | — | CHAR | 1 | 0 |
| `DSFAD` | Delivery Split for Additional Partners | TVLK_DSFAD | — | CHAR | 1 | 0 |
| `SPOFI` | Rules for Shipping Point Determination | SPOFI | — | CHAR | 1 | 0 |
| `OIDELDCM` | Active flag f. Document Change Management (DCM) f.deliveries | OIC_SDP_DDCM | — | CHAR | 1 | 0 |
| `SPE_NUMKT` | Number Range for Temporary Inbound Deliveries | /SPE/INB_NUMKT | — | CHAR | 2 | 0 |
| `SPE_NR_RECYCLING` | Enable Number Reuse for Unchecked/Temporary Deliveries | /SPE/NR_RECYCLING | — | CHAR | 1 | 0 |
| `BORGR_LIFEX_MUST` | Required Entry | /SPE/EXID_MUST | — | CHAR | 1 | 0 |
| `BORGR_LIFEX_UNQ` | Uniqueness of the External ID | /SPE/EXID_UNIQUE | — | CHAR | 1 | 0 |
| `BORGR_LIFEX_EEDI` | Error Message Type when ID Transferred by EDI Is Not Unique | /SPE/EXID_ERREDI | — | CHAR | 1 | 0 |
| `BORGR_LIFEX_EDIA` | Type of Error Message when Online ID is not Unique | /SPE/EXID_ERRDIA | — | CHAR | 1 | 0 |
| `BORGR_SODET` | Automatic PO Determination | /SPE/INB_SODET | — | CHAR | 1 | 0 |
| `HOLD_DATA` | Indicator Whether Inbound Deliveries on Hold Are Allowed | /SPE/HOLD_DATA | — | CHAR | 1 | 0 |
| `TDID` | Text ID | TDID | TTXS | CHAR | 4 | 0 |
| `TDSPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `EDI_WEIGHTVOL` | Adopt Weight and Volume from IDoc | BORGR_EDI_WEIGHTVOL | — | CHAR | 1 | 0 |
| `SPE_ENABLE_VALID` | Enable Validation for All Deliveries within VL60 | /SPE/INB_ENABLE_VALIDATION | — | CHAR | 1 | 0 |
| `MSR_FKARA` | Default Billing Type | MSR_FKARA | TVFK | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T691D` | `CMGRL`, `CMGRK`, `CMGRW` |
| `T683` | `KALSM`, `KALSP` |
| `J_1ADOCCLS` | `J_1ADOCCLS` |
| `T000` | `MANDT` |
| `T002` | `TDSPRAS` |
| `T609B` | `UVEIB` |
| `T681A` | `KAPPL` |
| `T685` | `KSCHL` |
| `TCN41` | `PROFIDNETZ` |
| `TQ31` | `QHERK` |
| `TTSEGTPLH` | `TSEGTP` |
| `TTSG` | `TRSPG` |
| `TTXG` | `TXTGR` |
| `TTXS` | `TDID` |
| `TVAK` | `DAART` |
| `TVFK` | `MSR_FKARA` |
| `TVHB` | `KOPGR` |
| `TVPG` | `PARGR` |
| `TVSF` | `STGAK` |
| `TVUV` | `FEHGR` |
