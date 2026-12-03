# VBAK — SAP ECC 表结构

- **字段总数**: 96
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Sales Document | VBELN_VA | VBUK | CHAR | 10 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERZET` | Entry time | ERZET | — | TIMS | 6 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ANGDT` | Quotation/Inquiry is valid from | ANGDT_V | — | DATS | 8 | 0 |
| `BNDDT` | Date until which bid/quotation is binding (valid-to date) | BNDDT | — | DATS | 8 | 0 |
| `AUDAT` | Document Date (Date Received/Sent) | AUDAT | — | DATS | 8 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `TRVOG` | Transaction group | TRVOG | — | CHAR | 1 | 0 |
| `AUART` | Sales Document Type | AUART | TVAK | CHAR | 4 | 0 |
| `AUGRU` | Order reason (reason for the business transaction) | AUGRU | TVAU | CHAR | 3 | 0 |
| `GWLDT` | Warranty Date | GWLDT | — | DATS | 8 | 0 |
| `SUBMI` | Collective number (SD) | SUBMI_SD | — | CHAR | 10 | 0 |
| `LIFSK` | Delivery block (document header) | LIFSK | TVLS | CHAR | 2 | 0 |
| `FAKSK` | Billing block in SD document | FAKSK | TVFS | CHAR | 2 | 0 |
| `NETWR` | Net Value of the Sales Order in Document Currency | NETWR_AK | — | CURR | 15 | 2 |
| `WAERK` | SD Document Currency | WAERK | TCURC | CUKY | 5 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVKOV | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TVTA | CHAR | 2 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVBVK | CHAR | 3 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVKBZ | CHAR | 4 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `GSKST` | Business area from cost center | GSKST | TGSB | CHAR | 4 | 0 |
| `GUEBG` | Valid-from date (outline agreements, product proposals) | GUEBG | — | DATS | 8 | 0 |
| `GUEEN` | Valid-to date (outline agreements, product proposals) | GUEEN | — | DATS | 8 | 0 |
| `KNUMV` | Number of the document condition | KNUMV | — | CHAR | 10 | 0 |
| `VDATU` | Requested delivery date | EDATU_VBAK | — | DATS | 8 | 0 |
| `VPRGR` | Proposed date type | PRGRS_VBAK | — | CHAR | 1 | 0 |
| `AUTLF` | Complete delivery defined for each sales order? | AUTLF | — | CHAR | 1 | 0 |
| `VBKLA` | Original system with release and transaction control | VBKLA | — | CHAR | 9 | 0 |
| `VBKLT` | SD document indicator | VBKLT | — | CHAR | 1 | 0 |
| `KALSM` | Sales and Distribution: Pricing Procedure in Pricing | KALSMASD | T683 | CHAR | 6 | 0 |
| `VSBED` | Shipping Conditions | VSBED | TVSB | CHAR | 2 | 0 |
| `FKARA` | Proposed billing type for an order-related billing document | FKARA | TVFK | CHAR | 4 | 0 |
| `AWAHR` | Sales probability | AWAHR_AK | — | NUMC | 3 | 0 |
| `KTEXT` | Search term for product proposal | KTEXT_V | — | CHAR | 40 | 0 |
| `BSTNK` | Customer purchase order number | BSTNK | — | CHAR | 20 | 0 |
| `BSARK` | Customer purchase order type | BSARK | T176 | CHAR | 4 | 0 |
| `BSTDK` | Customer purchase order date | BSTDK | — | DATS | 8 | 0 |
| `BSTZD` | Purchase order number supplement | BSTZD | — | CHAR | 4 | 0 |
| `IHREZ` | Your Reference | IHREZ | — | CHAR | 12 | 0 |
| `BNAME` | Name of orderer | BNAME_V | — | CHAR | 35 | 0 |
| `TELF1` | Telephone Number | TELF1_VP | — | CHAR | 16 | 0 |
| `MAHZA` | Number of contacts from the customer | MAHZA | — | DEC | 3 | 0 |
| `MAHDT` | Last customer contact date | MAHDT | — | DATS | 8 | 0 |
| `KUNNR` | Sold-to party | KUNAG | KNA1 | CHAR | 10 | 0 |
| `KOSTL` | Cost Center | KOSTL | — | CHAR | 10 | 0 |
| `STAFO` | Update group for statistics update | STAFO | — | CHAR | 6 | 0 |
| `STWAE` | Statistics currency | STWAE | TCURC | CUKY | 5 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `KVGR1` | Customer group 1 | KVGR1 | TVV1 | CHAR | 3 | 0 |
| `KVGR2` | Customer group 2 | KVGR2 | TVV2 | CHAR | 3 | 0 |
| `KVGR3` | Customer group 3 | KVGR3 | TVV3 | CHAR | 3 | 0 |
| `KVGR4` | Customer group 4 | KVGR4 | TVV4 | CHAR | 3 | 0 |
| `KVGR5` | Customer group 5 | KVGR5 | TVV5 | CHAR | 3 | 0 |
| `KNUMA` | Agreement (various conditions grouped together) | KNUMA | KONA | CHAR | 10 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `PS_PSP_PNR` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | PRPS | NUMC | 8 | 0 |
| `KURST` | Exchange Rate Type | KURST | TCURV | CHAR | 4 | 0 |
| `KKBER` | Credit control area | KKBER | T014 | CHAR | 4 | 0 |
| `KNKLI` | Customer's account number with credit limit reference | KNKLI | KNA1 | CHAR | 10 | 0 |
| `GRUPP` | Customer Credit Group | GRUPP_CM | — | CHAR | 4 | 0 |
| `SBGRP` | Credit representative group for credit management | SBGRP_CM | T024B | CHAR | 3 | 0 |
| `CTLPC` | Credit management: Risk category | CTLPC_CM | T691A | CHAR | 3 | 0 |
| `CMWAE` | Currency key of credit control area | WAERS_CM | TCURC | CUKY | 5 | 0 |
| `CMFRE` | Release date of the document determined by credit management | CMFRE | — | DATS | 8 | 0 |
| `CMNUP` | Date of next credit check of document | CMNUP | — | DATS | 8 | 0 |
| `CMNGV` | Next date | CMNGV | — | DATS | 8 | 0 |
| `AMTBL` | Released credit value of the document | AMTBL_CM | — | CURR | 15 | 2 |
| `HITYP_PR` | Hierarchy type for pricing | HITYP_PR | THIT | CHAR | 1 | 0 |
| `ABRVW` | Usage Indicator | ABRVW | TVLV | CHAR | 3 | 0 |
| `ABDIS` | MRP for delivery schedule types | ABDIS | — | CHAR | 1 | 0 |
| `VGBEL` | Document number of the reference document | VGBEL | VBUK | CHAR | 10 | 0 |
| `OBJNR` | Object number at header level | OBJKO | ONR00 | CHAR | 22 | 0 |
| `BUKRS_VF` | Company code to be billed | BUKRS_VF | T001 | CHAR | 4 | 0 |
| `TAXK1` | Alternative tax classification | TAXK1_AK | — | CHAR | 1 | 0 |
| `TAXK2` | Tax classification 2 for customer | TAXK2 | — | CHAR | 1 | 0 |
| `TAXK3` | Tax classification 3 for customer | TAXK3 | — | CHAR | 1 | 0 |
| `TAXK4` | Tax Classification 4 Customer | TAXK4 | — | CHAR | 1 | 0 |
| `TAXK5` | Tax classification 5 for customer | TAXK5 | — | CHAR | 1 | 0 |
| `TAXK6` | Tax classification 6 for customer | TAXK6 | — | CHAR | 1 | 0 |
| `TAXK7` | Tax classification 7 for customer | TAXK7 | — | CHAR | 1 | 0 |
| `TAXK8` | Tax classification 8 for customer | TAXK8 | — | CHAR | 1 | 0 |
| `TAXK9` | Tax classification 9 for customer | TAXK9 | — | CHAR | 1 | 0 |
| `XBLNR` | Reference Document Number | XBLNR_V1 | — | CHAR | 16 | 0 |
| `ZUONR` | Assignment number | ORDNR_V | — | CHAR | 18 | 0 |
| `VGTYP` | Document category of preceding SD document | VBTYP_V | — | CHAR | 1 | 0 |
| `KALSM_CH` | Search procedure for batch determination | KALSMA_CH | T683 | CHAR | 6 | 0 |
| `AGRZR` | Accrual period for order-related billing docs.to be accrued | AGRZR | — | NUMC | 2 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `QMNUM` | Notification No | QMNUM | QMEL | CHAR | 12 | 0 |
| `VBELN_GRP` | Mster contract number | VBELN_GRP | — | CHAR | 10 | 0 |
| `SCHEME_GRP` | Referencing requirement: Procedure | SCHEME_GRP | TVGRPS | CHAR | 4 | 0 |
| `ABRUF_PART` | Check partner authorizations | ABRUF_PART | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURC` | `WAERK`, `STWAE`, `CMWAE` |
| `KNA1` | `KUNNR`, `KNKLI` |
| `T683` | `KALSM`, `KALSM_CH` |
| `TGSB` | `GSBER`, `GSKST` |
| `VBUK` | `VBELN`, `VGBEL` |
| `AUFK` | `AUFNR` |
| `KONA` | `KNUMA` |
| `ONR00` | `OBJNR` |
| `PRPS` | `PS_PSP_PNR` |
| `QMEL` | `QMNUM` |
| `T000` | `MANDT` |
| `T001` | `BUKRS_VF` |
| `T014` | `KKBER` |
| `T024B` | `SBGRP` |
| `T176` | `BSARK` |
| `T691A` | `CTLPC` |
| `TCURV` | `KURST` |
| `THIT` | `HITYP_PR` |
| `TKA01` | `KOKRS` |
| `TVAK` | `AUART` |
| `TVAU` | `AUGRU` |
| `TVBVK` | `VKGRP` |
| `TVFK` | `FKARA` |
| `TVFS` | `FAKSK` |
| `TVGRPS` | `SCHEME_GRP` |
| `TVKBZ` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
| `TVLS` | `LIFSK` |
| `TVLV` | `ABRVW` |
| `TVSB` | `VSBED` |
| `TVTA` | `SPART` |
| `TVV1` | `KVGR1` |
| `TVV2` | `KVGR2` |
| `TVV3` | `KVGR3` |
| `TVV4` | `KVGR4` |
| `TVV5` | `KVGR5` |
