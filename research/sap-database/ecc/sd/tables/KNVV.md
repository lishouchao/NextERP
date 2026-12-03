# KNVV — SAP ECC 表结构

- **字段总数**: 85
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `BEGRU` | Authorization Group | BEGRU | — | CHAR | 4 | 0 |
| `LOEVM` | Deletion flag for customer (sales level) | LOEVM_V | — | CHAR | 1 | 0 |
| `VERSG` | Customer Statistics Group | STGKU | TVSD | CHAR | 1 | 0 |
| `AUFSD` | Customer order block (sales area) | AUFSD_V | TVAST | CHAR | 2 | 0 |
| `KALKS` | Pricing procedure assigned to this customer | KALKS | TVKD | CHAR | 1 | 0 |
| `KDGRP` | Customer group | KDGRP | T151 | CHAR | 2 | 0 |
| `BZIRK` | Sales district | BZIRK | T171 | CHAR | 6 | 0 |
| `KONDA` | Price group (customer) | KONDA | T188 | CHAR | 2 | 0 |
| `PLTYP` | Price list type | PLTYP | T189 | CHAR | 2 | 0 |
| `AWAHR` | Order probability of the item | AWAHR | — | NUMC | 3 | 0 |
| `INCO1` | Incoterms (Part 1) | INCO1 | TINC | CHAR | 3 | 0 |
| `INCO2` | Incoterms (Part 2) | INCO2 | — | CHAR | 28 | 0 |
| `LIFSD` | Customer delivery block (sales area) | LIFSD_V | TVLS | CHAR | 2 | 0 |
| `AUTLF` | Complete delivery defined for each sales order? | AUTLF | — | CHAR | 1 | 0 |
| `ANTLF` | Maximum Number of Partial Deliveries Allowed Per Item | ANTLF | — | DEC | 1 | 0 |
| `KZTLF` | Partial delivery at item level | KZTLF | — | CHAR | 1 | 0 |
| `KZAZU` | Order Combination Indicator | KZAZU_D | — | CHAR | 1 | 0 |
| `CHSPL` | Batch split allowed | CHSPL | — | CHAR | 1 | 0 |
| `LPRIO` | Delivery Priority | LPRIO | TPRIO | NUMC | 2 | 0 |
| `EIKTO` | Shipper's (Our) Account Number at the Customer or Vendor | EIKTO | — | CHAR | 12 | 0 |
| `VSBED` | Shipping Conditions | VSBED | TVSB | CHAR | 2 | 0 |
| `FAKSD` | Billing block for customer (sales and distribution) | FAKSD_V | TVFS | CHAR | 2 | 0 |
| `MRNKZ` | Manual invoice maintenance | MRNKZ | — | CHAR | 1 | 0 |
| `PERFK` | Invoice dates (calendar identification) | PERFK | TFACD | CHAR | 2 | 0 |
| `PERRL` | Invoice list schedule (calendar identification) | PERRL | TFACD | CHAR | 2 | 0 |
| `KVAKZ` | Cost estimate indicator (inactive) | KVAKZ | — | CHAR | 1 | 0 |
| `KVAWT` | Value limit for cost estimate (inactive) | KVAWT | — | CURR | 13 | 2 |
| `WAERS` | Currency | WAERS_V02D | TCURC | CUKY | 5 | 0 |
| `KLABC` | Customer classification (ABC analysis) | KLABC | — | CHAR | 2 | 0 |
| `KTGRD` | Account assignment group for this customer | KTGRD | TVKT | CHAR | 2 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `VWERK` | Delivering Plant (Own or External) | DWERK_EXT | TVKWZ | CHAR | 4 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVBVK | CHAR | 3 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVBUR | CHAR | 4 | 0 |
| `VSORT` | Item proposal | VSORT | VBUK | CHAR | 10 | 0 |
| `KVGR1` | Customer group 1 | KVGR1 | TVV1 | CHAR | 3 | 0 |
| `KVGR2` | Customer group 2 | KVGR2 | TVV2 | CHAR | 3 | 0 |
| `KVGR3` | Customer group 3 | KVGR3 | TVV3 | CHAR | 3 | 0 |
| `KVGR4` | Customer group 4 | KVGR4 | TVV4 | CHAR | 3 | 0 |
| `KVGR5` | Customer group 5 | KVGR5 | TVV5 | CHAR | 3 | 0 |
| `BOKRE` | Indicator: Customer Is Rebate-Relevant | BOKRE | — | CHAR | 1 | 0 |
| `BOIDT` | Start of validity per.for the rebate index for the customer | BOIDT | — | DATS | 8 | 0 |
| `KURST` | Exchange Rate Type | KURST | TCURV | CHAR | 4 | 0 |
| `PRFRE` | Relevant for price determination ID | PRFRE | — | CHAR | 1 | 0 |
| `PRAT1` | ID for product attribute 1 | KUAT1 | — | CHAR | 1 | 0 |
| `PRAT2` | ID for product attribute 2 | KUAT2 | — | CHAR | 1 | 0 |
| `PRAT3` | ID for product attribute 3 | KUAT3 | — | CHAR | 1 | 0 |
| `PRAT4` | ID for product attribute 4 | KUAT4 | — | CHAR | 1 | 0 |
| `PRAT5` | ID for product attribute 5 | KUAT5 | — | CHAR | 1 | 0 |
| `PRAT6` | ID for product attribute 6 | KUAT6 | — | CHAR | 1 | 0 |
| `PRAT7` | ID for product attribute 7 | KUAT7 | — | CHAR | 1 | 0 |
| `PRAT8` | ID for product attribute 8 | KUAT8 | — | CHAR | 1 | 0 |
| `PRAT9` | ID for product attribute 9 | KUAT9 | — | CHAR | 1 | 0 |
| `PRATA` | ID for product attribute 10 | KUATA | — | CHAR | 1 | 0 |
| `KABSS` | Customer payment guarantee procedure | KABSSCH_CM | T691P | CHAR | 4 | 0 |
| `KKBER` | Credit control area | KKBER | T014 | CHAR | 4 | 0 |
| `CASSD` | Sales block for customer (sales area) | CASSD_V | — | CHAR | 2 | 0 |
| `RDOFF` | Switch off rounding? | RDOFF | — | CHAR | 1 | 0 |
| `AGREL` | Indicator: Relevant for agency business | AGREL | — | CHAR | 1 | 0 |
| `MEGRU` | Unit of Measure Group | MEGRU | TWMEG | CHAR | 4 | 0 |
| `UEBTO` | Overdelivery Tolerance Limit | UEBTO | — | DEC | 3 | 1 |
| `UNTTO` | Underdelivery Tolerance Limit | UNTTO | — | DEC | 3 | 1 |
| `UEBTK` | Unlimited overdelivery allowed | UEBTK_V | — | CHAR | 1 | 0 |
| `PVKSM` | Customer procedure for product proposal | PVKSM | TPVD | CHAR | 2 | 0 |
| `PODKZ` | Relevant for POD processing | PODKZ | — | CHAR | 1 | 0 |
| `PODTG` | Timeframe for Confirmation of POD | PODTG | — | DEC | 11 | 0 |
| `BLIND` | Index Structure Active for Subsequent Settlement (in AB) | BLIND_SD | — | CHAR | 1 | 0 |
| `CARRIER_NOTIF` | Carrier is to be notified | /SPE/CARRIER_NOTIF | — | CHAR | 1 | 0 |
| `OIC_MOT` | IS-OIL MAP external details mode of transport | OIC_MOT | TVTR | CHAR | 2 | 0 |
| `OILASTOR` | Last order number | OID_LASTOR | — | CHAR | 10 | 0 |
| `OIC_HOBIND` | Head office / branch indicator | OIC_HOBIND | — | CHAR | 1 | 0 |
| `OIABTNR` | Contact person department | ABTNR_PA | TSAB | CHAR | 4 | 0 |
| `OIPAFKT` | Contact person function | PAFKT | TPFK | CHAR | 2 | 0 |
| `OIGROUPNAM` | TD:customer compatibility group | OIG_CCG | TOIGBC | CHAR | 8 | 0 |
| `OIHANTYP` | Excise Duty Handling Type | OIH_HANTYP | OIH5 | CHAR | 2 | 0 |
| `OIINEX` | Code for internal or external excise duty rate determination | OIH_INEX | OIH16 | CHAR | 2 | 0 |
| `OIPFLIC` | IS-OIL partner function for tax exemption license | OIH_PFLIC | TPAR | CHAR | 2 | 0 |
| `OIHCGROUP` | Customer tax group | OIH_J1B_CTXGR | OIH2C_J1B | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFACD` | `PERFK`, `PERRL` |
| `KNA1` | `KUNNR` |
| `OIH16` | `OIINEX` |
| `OIH2C_J1B` | `OIHCGROUP` |
| `OIH5` | `OIHANTYP` |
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
| `TOIGBC` | `OIGROUPNAM` |
| `TPAR` | `OIPFLIC` |
| `TPFK` | `OIPAFKT` |
| `TPRIO` | `LPRIO` |
| `TPVD` | `PVKSM` |
| `TSAB` | `OIABTNR` |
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
| `TVTR` | `OIC_MOT` |
| `TVTW` | `VTWEG` |
| `TVV1` | `KVGR1` |
| `TVV2` | `KVGR2` |
| `TVV3` | `KVGR3` |
| `TVV4` | `KVGR4` |
| `TVV5` | `KVGR5` |
| `TWMEG` | `MEGRU` |
| `VBUK` | `VSORT` |
