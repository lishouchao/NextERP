# LIPS — SAP ECC 表结构

- **字段总数**: 100
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Delivery | VBELN_VL | VBUK | CHAR | 10 | 0 |
| `POSNR` | Delivery Item | POSNR_VL | VBUP | NUMC | 6 | 0 |
| `PSTYV` | Delivery item category | PSTYV_VL | TVPT | CHAR | 4 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERZET` | Entry time | ERZET | — | TIMS | 6 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `MATWA` | Material entered | MATWA | MARA | CHAR | 18 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCHA | CHAR | 10 | 0 |
| `LICHN` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `KDMAT` | Material belonging to the customer | KDMAT | — | CHAR | 35 | 0 |
| `PRODH` | Product hierarchy | PRODH_D | T179 | CHAR | 18 | 0 |
| `LFIMG` | Actual quantity delivered (in sales units) | LFIMG | — | QUAN | 13 | 3 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `VRKME` | Sales unit | VRKME | T006 | UNIT | 3 | 0 |
| `UMVKZ` | Numerator (factor) for conversion of sales quantity into SKU | UMVKZ | — | DEC | 5 | 0 |
| `UMVKN` | Denominator (Divisor) for Conversion of Sales Qty into SKU | UMVKN | — | DEC | 5 | 0 |
| `NTGEW` | Net weight | NTGEW_15 | — | QUAN | 15 | 3 |
| `BRGEW` | Gross weight | BRGEW_15 | — | QUAN | 15 | 3 |
| `GEWEI` | Weight Unit | GEWEI | T006 | UNIT | 3 | 0 |
| `VOLUM` | Volume | VOLUM_15 | — | QUAN | 15 | 3 |
| `VOLEH` | Volume unit | VOLEH | T006 | UNIT | 3 | 0 |
| `KZTLF` | Partial delivery at item level | KZTLF | — | CHAR | 1 | 0 |
| `UEBTK` | Indicator: Unlimited Overdelivery Allowed | UEBTK | — | CHAR | 1 | 0 |
| `UEBTO` | Overdelivery Tolerance Limit | UEBTO | — | DEC | 3 | 1 |
| `UNTTO` | Underdelivery Tolerance Limit | UNTTO | — | DEC | 3 | 1 |
| `CHSPL` | Batch split allowed | CHSPL | — | CHAR | 1 | 0 |
| `FAKSP` | Block | FAKSP | TVFS | CHAR | 2 | 0 |
| `MBDAT` | Material Staging/Availability Date | MBDAT | — | DATS | 8 | 0 |
| `LGMNG` | Actual quantity delivered in stockkeeping units | LGMNG | — | QUAN | 13 | 3 |
| `ARKTX` | Short text for sales order item | ARKTX | — | CHAR | 40 | 0 |
| `LGPBE` | Storage Bin | LGPBE | — | CHAR | 10 | 0 |
| `VBELV` | Originating document | VBELV | VBUK | CHAR | 10 | 0 |
| `POSNV` | Originating item | POSNV | VBUP | NUMC | 6 | 0 |
| `VBTYV` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `VGSYS` | Logical System in the Preceding Document | VGLOGSYS | TBDLS | CHAR | 10 | 0 |
| `VGBEL` | Document number of the reference document | VGBEL | VBUK | CHAR | 10 | 0 |
| `VGPOS` | Item number of the reference item | VGPOS | VBUP | NUMC | 6 | 0 |
| `UPFLU` | Update indicator for delivery document flow | UPFLL | — | CHAR | 1 | 0 |
| `UEPOS` | Higher-level item in bill of material structures | UEPOS | VBUP | NUMC | 6 | 0 |
| `FKREL` | Relevant for Billing | FKREL | — | CHAR | 1 | 0 |
| `LADGR` | Loading Group | LADGR | TLGR | CHAR | 4 | 0 |
| `TRAGR` | Transportation Group | TRAGR | TTGR | CHAR | 4 | 0 |
| `KOMKZ` | Indicator for picking control | KOMKZ | — | CHAR | 1 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `LISPL` | Split to warehouse number required | LNSPL_LIPS | — | CHAR | 1 | 0 |
| `LGTYP` | Storage Type | LGTYP | T301 | CHAR | 3 | 0 |
| `LGPLA` | Storage Bin | LGPLA | LAGP | CHAR | 10 | 0 |
| `BWTEX` | Indicator: Separate valuation | BWTEX | — | CHAR | 1 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `BWLVS` | Movement Type for Warehouse Management | BWLVS | T333 | NUMC | 3 | 0 |
| `KZDLG` | Indicator: dynamic storage bin in warehouse management | LVS_KZDLG | — | CHAR | 1 | 0 |
| `BDART` | Requirement type | BDART | — | CHAR | 2 | 0 |
| `PLART` | Planning type | PLART | — | CHAR | 1 | 0 |
| `MTART` | Material Type | MTART | T134 | CHAR | 4 | 0 |
| `XCHPF` | Batch management requirement indicator | XCHPF | — | CHAR | 1 | 0 |
| `XCHAR` | Batch management indicator (internal) | XCHAR | — | CHAR | 1 | 0 |
| `VGREF` | Preceding document has resulted from reference | VGREF | — | CHAR | 1 | 0 |
| `POSAR` | Item type | POSAR | — | CHAR | 1 | 0 |
| `BWTAR` | Valuation Type | BWTAR_D | T149D | CHAR | 10 | 0 |
| `SUMBD` | Summing up of requirements | SUMBD | — | CHAR | 1 | 0 |
| `MTVFP` | Checking Group for Availability Check | MTVFP | TMVF | CHAR | 2 | 0 |
| `EANNR` | European Article Number (EAN) - obsolete!!!!! | EANNR | — | CHAR | 13 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVBUR | CHAR | 4 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVKGR | CHAR | 3 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `GRKOR` | Delivery group (items are delivered together) | GRKOR | — | NUMC | 3 | 0 |
| `FMENG` | Quantity is Fixed | FMENG | — | CHAR | 1 | 0 |
| `ANTLF` | Maximum Number of Partial Deliveries Allowed Per Item | ANTLF | — | DEC | 1 | 0 |
| `VBEAF` | Fixed shipping processing time in days (= setup time) | VBEAF | — | DEC | 5 | 2 |
| `VBEAV` | Variable shipping processing time in days | VBEAV | — | DEC | 5 | 2 |
| `STAFO` | Update group for statistics update | STAFO | — | CHAR | 6 | 0 |
| `WAVWR` | Cost in document currency | WAVWR | — | CURR | 13 | 2 |
| `KZWI1` | Subtotal 1 from pricing procedure for condition | KZWI1 | — | CURR | 13 | 2 |
| `KZWI2` | Subtotal 2 from pricing procedure for condition | KZWI2 | — | CURR | 13 | 2 |
| `KZWI3` | Subtotal 3 from pricing procedure for condition | KZWI3 | — | CURR | 13 | 2 |
| `KZWI4` | Subtotal 4 from pricing procedure for condition | KZWI4 | — | CURR | 13 | 2 |
| `KZWI5` | Subtotal 5 from pricing procedure for condition | KZWI5 | — | CURR | 13 | 2 |
| `KZWI6` | Subtotal 6 from pricing procedure for condition | KZWI6 | — | CURR | 13 | 2 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | T148 | CHAR | 1 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `EAN11` | International Article Number (EAN/UPC) | EAN11 | — | CHAR | 18 | 0 |
| `KVGR1` | Customer group 1 | KVGR1 | TVV1 | CHAR | 3 | 0 |
| `KVGR2` | Customer group 2 | KVGR2 | TVV2 | CHAR | 3 | 0 |
| `KVGR3` | Customer group 3 | KVGR3 | TVV3 | CHAR | 3 | 0 |
| `KVGR4` | Customer group 4 | KVGR4 | TVV4 | CHAR | 3 | 0 |
| `KVGR5` | Customer group 5 | KVGR5 | TVV5 | CHAR | 3 | 0 |
| `MVGR1` | Material group 1 | MVGR1 | TVM1 | CHAR | 3 | 0 |
| `MVGR2` | Material group 2 | MVGR2 | TVM2 | CHAR | 3 | 0 |
| `MVGR3` | Material group 3 | MVGR3 | TVM3 | CHAR | 3 | 0 |
| `MVGR4` | Material group 4 | MVGR4 | TVM4 | CHAR | 3 | 0 |
| `MVGR5` | Material group 5 | MVGR5 | TVM5 | CHAR | 3 | 0 |
| `VPZUO` | Allocation Indicator | VPZUO | — | CHAR | 1 | 0 |
| `VGTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `VRKME`, `GEWEI`, `VOLEH` |
| `VBUP` | `POSNR`, `POSNV`, `VGPOS`, `UEPOS` |
| `VBUK` | `VBELN`, `VBELV`, `VGBEL` |
| `MARA` | `MATNR`, `MATWA` |
| `LAGP` | `LGPLA` |
| `MCHA` | `CHARG` |
| `T000` | `MANDT` |
| `T001L` | `LGORT` |
| `T001W` | `WERKS` |
| `T023` | `MATKL` |
| `T134` | `MTART` |
| `T148` | `SOBKZ` |
| `T149D` | `BWTAR` |
| `T156` | `BWART` |
| `T179` | `PRODH` |
| `T300` | `LGNUM` |
| `T301` | `LGTYP` |
| `T333` | `BWLVS` |
| `TBDLS` | `VGSYS` |
| `TGSB` | `GSBER` |
| `TLGR` | `LADGR` |
| `TMVF` | `MTVFP` |
| `TSPA` | `SPART` |
| `TTGR` | `TRAGR` |
| `TVBUR` | `VKBUR` |
| `TVFS` | `FAKSP` |
| `TVKGR` | `VKGRP` |
| `TVM1` | `MVGR1` |
| `TVM2` | `MVGR2` |
| `TVM3` | `MVGR3` |
| `TVM4` | `MVGR4` |
| `TVM5` | `MVGR5` |
| `TVPT` | `PSTYV` |
| `TVTW` | `VTWEG` |
| `TVV1` | `KVGR1` |
| `TVV2` | `KVGR2` |
| `TVV3` | `KVGR3` |
| `TVV4` | `KVGR4` |
| `TVV5` | `KVGR5` |
