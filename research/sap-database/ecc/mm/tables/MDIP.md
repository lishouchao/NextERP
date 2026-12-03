# MDIP — SAP ECC 表结构

- **字段总数**: 62
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `DISPR` | Material: MRP profile | DISPR | — | CHAR | 4 | 0 |
| `DISMM` | MRP Type | DISMM | T438A | CHAR | 2 | 0 |
| `DISPO` | MRP Controller (Materials Planner) | DISPO | T024D | CHAR | 3 | 0 |
| `KZDIE` | Indicator: MRP controller is buyer (deactivated) | KZDIE | — | CHAR | 1 | 0 |
| `MAABC` | ABC Indicator | MAABC | TMABC | CHAR | 1 | 0 |
| `PLIFZ` | Planned Delivery Time in Days | PLIFZ | — | DEC | 3 | 0 |
| `DZEIT` | In-house production time | DZEIT | — | DEC | 3 | 0 |
| `FHORI` | Scheduling Margin Key for Floats | FHORI | T436A | CHAR | 3 | 0 |
| `SBDKZ` | Dependent requirements ind. for individual and coll. reqmts | SBDKZ | — | CHAR | 1 | 0 |
| `KZBED` | Indicator for Requirements Grouping | KZBED | — | CHAR | 1 | 0 |
| `EISBE` | Safety Stock | EISBE | — | QUAN | 13 | 3 |
| `MINBE` | Reorder Point | MINBE | — | QUAN | 13 | 3 |
| `DISLS` | Lot size (materials planning) | DISLS | T439A | CHAR | 2 | 0 |
| `BSTRF` | Rounding value for purchase order quantity | BSTRF | — | QUAN | 13 | 3 |
| `BSTMI` | Minimum Lot Size | BSTMI | — | QUAN | 13 | 3 |
| `BSTMA` | Maximum Lot Size | BSTMA | — | QUAN | 13 | 3 |
| `BSTFE` | Fixed lot size | BSTFE | — | QUAN | 13 | 3 |
| `MABST` | Maximum stock level | MABST | — | QUAN | 13 | 3 |
| `AUSSS` | Assembly scrap in percent | AUSSS | — | DEC | 5 | 2 |
| `LOSFX` | Ordering costs | LOSFX | — | CURR | 11 | 2 |
| `LAGPR` | Storage costs indicator | LAGPR | T439L | CHAR | 1 | 0 |
| `AUFTL` | Splitting Indicator | AUFTL | T439P | CHAR | 1 | 0 |
| `LGRAD` | Service level | LGRAD | — | DEC | 3 | 1 |
| `WEBAZ` | Goods Receipt Processing Time in Days | WEBAZ | — | DEC | 3 | 0 |
| `USEQU` | Quota arrangement usage | USEQU | TMQ2 | CHAR | 1 | 0 |
| `PERKZ` | Period Indicator | PERKZ | — | CHAR | 1 | 0 |
| `PERIV` | Fiscal Year Variant | PERIV | T009 | CHAR | 2 | 0 |
| `EKGRP` | Purchasing Group | EKGRP | T024 | CHAR | 3 | 0 |
| `MRPPP` | PPC planning calendar | MRPPP | T439G | CHAR | 3 | 0 |
| `SAUFT` | Ind.: Repetitive mfg allowed | SA_SAUFT | — | CHAR | 1 | 0 |
| `SFEPR` | Repetitive manufacturing profile | SFEPR | T437S | CHAR | 4 | 0 |
| `FXHOR` | Planning time fence | FXHOR | — | NUMC | 3 | 0 |
| `VRMOD` | Consumption mode | VRMOD | — | CHAR | 1 | 0 |
| `VINT1` | Consumption period: backward | VINT1 | — | NUMC | 3 | 0 |
| `VINT2` | Consumption period: forward | VINT2 | — | NUMC | 3 | 0 |
| `DISGR` | MRP Group | DISGR | T438M | CHAR | 4 | 0 |
| `KAUSF` | Component scrap in percent | KAUSF | — | DEC | 5 | 2 |
| `ALTSL` | Method for Selecting Alternative Bills of Material | ALTSL | — | CHAR | 1 | 0 |
| `MISKZ` | Mixed MRP indicator | MISKZ | — | CHAR | 1 | 0 |
| `WZEIT` | Total replenishment lead time (in workdays) | WZEIT | — | DEC | 3 | 0 |
| `VPMAT` | Planning material | VPMAT | MARA | CHAR | 18 | 0 |
| `VPWRK` | Planning plant | VPWRK | MARC | CHAR | 4 | 0 |
| `VPREF` | Conv. factor f. plng material | VPREF | — | CHAR | 10 | 0 |
| `TAKZT` | Takt time | TAKZT | — | DEC | 3 | 0 |
| `RWPRO` | Range of coverage profile | RWPRO | T438R | CHAR | 3 | 0 |
| `LFRHY` | Planning cycle | LFRHY | T439G | CHAR | 3 | 0 |
| `RDPRF` | Rounding Profile | RDPRF | RDPR | CHAR | 4 | 0 |
| `STRGR` | Planning strategy group | STRGR | T461P | CHAR | 2 | 0 |
| `SOBSL` | Special procurement type | SOBSL | T460A | CHAR | 2 | 0 |
| `RGEKZ` | Indicator: Backflush | RGEKM | — | CHAR | 1 | 0 |
| `SCHGT` | Indicator: Bulk Material | SCHGT | — | CHAR | 1 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `SHFLG` | Safety time indicator (with or without safety time) | SHFLG | — | CHAR | 1 | 0 |
| `SHZET` | Safety time (in workdays) | SHZET | — | NUMC | 2 | 0 |
| `MDACH` | Action control: planned order processing | MDACH | T46AC | CHAR | 2 | 0 |
| `LGPRO` | Issue Storage Location | LGPRO | T001L | CHAR | 4 | 0 |
| `MTVFP` | Checking Group for Availability Check | MTVFP | TMVF | CHAR | 2 | 0 |
| `BESKZ` | Procurement Type | BESKZ | — | CHAR | 1 | 0 |
| `KZECH` | Determination of batch entry in the production/process order | KZECH | — | CHAR | 1 | 0 |
| `EISLO` | Minimum Safety Stock | EISLO | — | QUAN | 13 | 3 |
| `PLIFZX` | Consider Planned Delivery Time of the MRP Area | MD_PLIFZ_DB | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T439G` | `MRPPP`, `LFRHY` |
| `MARA` | `VPMAT` |
| `MARC` | `VPWRK` |
| `RDPR` | `RDPRF` |
| `T000` | `MANDT` |
| `T001L` | `LGPRO` |
| `T009` | `PERIV` |
| `T024` | `EKGRP` |
| `T024D` | `DISPO` |
| `T436A` | `FHORI` |
| `T437S` | `SFEPR` |
| `T438A` | `DISMM` |
| `T438M` | `DISGR` |
| `T438R` | `RWPRO` |
| `T439A` | `DISLS` |
| `T439L` | `LAGPR` |
| `T439P` | `AUFTL` |
| `T460A` | `SOBSL` |
| `T461P` | `STRGR` |
| `T46AC` | `MDACH` |
| `TCURC` | `WAERS` |
| `TMABC` | `MAABC` |
| `TMQ2` | `USEQU` |
| `TMVF` | `MTVFP` |
