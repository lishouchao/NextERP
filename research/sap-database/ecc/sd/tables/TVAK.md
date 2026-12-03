# TVAK — SAP ECC 表结构

- **字段总数**: 82
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AUART` | Sales Document Type | AUART | — | CHAR | 4 | 0 |
| `KOPGR` | Screen sequence group for document header & item | BIFGR | TVHB | CHAR | 4 | 0 |
| `LFARV` | Default delivery type | LFARV | TVLK | CHAR | 4 | 0 |
| `FKARV` | Proposed billing type for a delivery-related billing doc. | FKARV | TVFK | CHAR | 4 | 0 |
| `FKARA` | Proposed billing type for an order-related billing document | FKARA | TVFK | CHAR | 4 | 0 |
| `NUMKI` | Number range in the case of internal number assignment | NUMKI | — | CHAR | 2 | 0 |
| `NUMKE` | Number range in the case of external number assignment | NUMKE | — | CHAR | 2 | 0 |
| `INCPO` | Increment of item number in the SD document | INCPO | — | NUMC | 6 | 0 |
| `UEVOR` | F-code default for overview screen | UEVOR_VA | — | CHAR | 20 | 0 |
| `AUGRP` | Version Number Component | CHAR2 | — | CHAR | 2 | 0 |
| `UMFNG` | Display Range | UMFNG | — | CHAR | 20 | 0 |
| `DABAR` | Default release type | DABAR | — | CHAR | 1 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | TVPG | CHAR | 4 | 0 |
| `FAKSK` | Block | FAKSP | TVFS | CHAR | 2 | 0 |
| `LIFSK` | Delivery block (document header) | LIFSK | TVLS | CHAR | 2 | 0 |
| `TRVOG` | Transaction group | TRVOG_VA | — | CHAR | 1 | 0 |
| `SPAPO` | Division in sales order item comes from the material | SPAPO | — | CHAR | 1 | 0 |
| `SPAPR` | Check division | SPAPR | — | CHAR | 1 | 0 |
| `VSTRM` | Activate delivery scheduling | VSTRM | — | CHAR | 1 | 0 |
| `TRTRM` | Activate transportation scheduling | TRTRM | — | CHAR | 1 | 0 |
| `TXN08` | Number of the standard text | TXN08 | — | CHAR | 8 | 0 |
| `DIAFE` | Dialog message for incompletion | DIAUV | — | CHAR | 1 | 0 |
| `FELDK` | Field selection group for document header | FELDK | TVHF | CHAR | 4 | 0 |
| `DATVO` | Propose current date as requested delivery date | DATVO_VAK | — | CHAR | 1 | 0 |
| `AWAHR` | Sales probability | AWAHR_AK | — | NUMC | 3 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `VSBED` | Shipping conditions | VSBED_VAK | TVSB | CHAR | 2 | 0 |
| `BEZOB` | Reference mandatory | BEZOB | — | CHAR | 1 | 0 |
| `TXTGR` | Text determination procedure | TXTGR | TTXG | CHAR | 2 | 0 |
| `KALVG` | Document procedure (for determining pricing procedure) | KALVG | TVKV | CHAR | 1 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `FEHGR` | Incompletion procedure for sales document | FEHGR | TVUV | CHAR | 2 | 0 |
| `INFLS` | Read customer-material info record ? | INFLS | — | CHAR | 1 | 0 |
| `KUNN0` | Customer number ZERO (0) allowed | KUNN0 | — | CHAR | 1 | 0 |
| `KLIMP` | Check credit limit | KLIMP | — | CHAR | 1 | 0 |
| `KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |
| `KAPPL` | Application for output conditions | NA_KAPPL | T681A | CHAR | 2 | 0 |
| `KSCHL` | Output Type | NA_KSCHL | — | CHAR | 4 | 0 |
| `SPERR` | Sales document block | SPEVB | — | CHAR | 1 | 0 |
| `STGAK` | Statistics group for sales document type | STGAK | TVSF | CHAR | 2 | 0 |
| `KALSU` | Procedure for material determination | KALSU | T683 | CHAR | 6 | 0 |
| `KALLI` | Procedure for material listing | KALLI | T683 | CHAR | 6 | 0 |
| `KALAU` | Procedure for material exclusion | KALAU | T683 | CHAR | 6 | 0 |
| `FKAIV` | Billing type for intercompany billing | FKAIV | TVFK | CHAR | 4 | 0 |
| `CMGRA` | Credit group sales order | CMGRA | T691D | CHAR | 2 | 0 |
| `OBJART_HIN` | Archiving document type when you create a document | SDOBJARTH | TOADV | CHAR | 10 | 0 |
| `OBJART_VER` | Archiving document type used when you change a document | SDOBJARTV | TOADV | CHAR | 10 | 0 |
| `HITYP_PR` | Hierarchy type for pricing | HITYP_PR | THIT | CHAR | 1 | 0 |
| `ABRVW` | Usage Indicator | ABRVW | TVLV | CHAR | 3 | 0 |
| `ABDIS` | MRP for delivery schedule types | ABDIS | — | CHAR | 1 | 0 |
| `KPRGBZ` | Date type (day, week, month, interval) | PRGRS | — | CHAR | 1 | 0 |
| `PRDATV` | Proposed pricing date based on the requested dlv.date | PRDATV | — | CHAR | 1 | 0 |
| `VLAUF` | Lead Time in Days | VLAUF | — | DEC | 2 | 0 |
| `GUEBGV` | Proposed valid-from date | GUEBGV | — | CHAR | 1 | 0 |
| `VTERL` | Contract data allowed for sales order type | VTERL | — | CHAR | 1 | 0 |
| `HNWAG` | On/off switch for messages about quotations | HNWAG | — | CHAR | 1 | 0 |
| `HNWKM` | On/off switch for messages about outline agreements | HNWKM | — | CHAR | 1 | 0 |
| `STSMA` | Status Profile | J_STSMA | TJ20 | CHAR | 8 | 0 |
| `LISOF` | Create delivery immediately | LISOF | — | CHAR | 1 | 0 |
| `AUARA` | Proposal for order type for the subsequent function | AUARA | TVAK | CHAR | 4 | 0 |
| `KORLI` | Delivery type for correction deliveries | KORLI | TVLK | CHAR | 4 | 0 |
| `VPROF` | Profile with default values for contract data | VPROF | TVVD | CHAR | 4 | 0 |
| `AUFAK` | Order type for request for billing | AUFAK | TVAK | CHAR | 4 | 0 |
| `DIAPA` | Dialog message for product attribute | DIAPA | — | CHAR | 1 | 0 |
| `FPART` | Billing/Invoicing Plan Type | FPART | TFPLA | CHAR | 2 | 0 |
| `KSCHL_KO` | Condition type for copying costs from line items | KSCHL_KO | T685 | CHAR | 4 | 0 |
| `EXCOK` | Carry out legal control for sales document type | EXCOK | — | CHAR | 1 | 0 |
| `EXMOD` | Time interval for legal control | EXMOD | — | CHAR | 1 | 0 |
| `KSKPF` | Pricing procedure for contract conditions at header level | KSKPF | T683 | CHAR | 6 | 0 |
| `KSPOS` | Pricing procedure for contract conditions at item level | KSPOS | T683 | CHAR | 6 | 0 |
| `LIFSM` | Delivery block | LIFSM | TVLS | CHAR | 2 | 0 |
| `FKTKT` | Activity type for the actions procedure | FKTKT | TVKK | CHAR | 4 | 0 |
| `EXDIA` | Automatic dialog in document for legal control | EXDIA | — | CHAR | 1 | 0 |
| `ABGRU_IN` | Reason for rejection, internally assigned by system | ABGRU_IN | TVAG | CHAR | 2 | 0 |
| `PRBST` | Check purchase order number | PRBST | — | CHAR | 1 | 0 |
| `SCHEME_GRP` | Referencing requirement: Procedure | SCHEME_GRP | TVGRPS | CHAR | 4 | 0 |
| `HNWGK` | On/off switch for master contract messages | HNWGK | — | CHAR | 1 | 0 |
| `PUSH_GRP` | Update lower level contract - on/off | PUSH_GRP | — | CHAR | 1 | 0 |
| `ABRUF_PART` | Check partner authorizations | ABRUF_PART | — | CHAR | 1 | 0 |
| `RPART` | Payment card plan type | RPART | TFPLA | CHAR | 2 | 0 |
| `AKTFI` | Promo determination | AKTFI | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T683` | `KALSM`, `KALSU`, `KALLI`, `KALAU`, `KSKPF`, `KSPOS` |
| `TVFK` | `FKARV`, `FKARA`, `FKAIV` |
| `TFPLA` | `FPART`, `RPART` |
| `TOADV` | `OBJART_HIN`, `OBJART_VER` |
| `TVAK` | `AUARA`, `AUFAK` |
| `TVLK` | `LFARV`, `KORLI` |
| `TVLS` | `LIFSK`, `LIFSM` |
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
| `T685` | `KSCHL_KO` |
| `T691D` | `CMGRA` |
| `THIT` | `HITYP_PR` |
| `TJ20` | `STSMA` |
| `TTXG` | `TXTGR` |
| `TVAG` | `ABGRU_IN` |
| `TVFS` | `FAKSK` |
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
