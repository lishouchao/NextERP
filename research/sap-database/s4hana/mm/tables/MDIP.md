# MDIP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MDIP.

- **字段总数**: 63
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DISPR` | Material: MRP profile | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DISPR` | Material: MRP profile | CHAR | 4 | 0 | — | DISPR |
|  | `DISMM` | MRP Type | CHAR | 2 | 0 | T438A | DISMM |
|  | `DISPO` | MRP Controller | CHAR | 3 | 0 | T024D | DISPO |
|  | `KZDIE` | Indicator: MRP controller is buyer (deactivated) | CHAR | 1 | 0 | — | KZDIE |
|  | `MAABC` | ABC Indicator | CHAR | 1 | 0 | TMABC | MAABC |
|  | `PLIFZ` | Planned Delivery Time in Days | DEC | 3 | 0 | — | PLIFZ |
|  | `DZEIT` | In-house production time | DEC | 3 | 0 | — | DZEIT |
|  | `FHORI` | Scheduling Margin Key for Floats | CHAR | 3 | 0 | T436A | FHORI |
|  | `SBDKZ` | Dependent requirements ind. for individual and coll. reqmts | CHAR | 1 | 0 | — | SBDKZ |
|  | `KZBED` | Indicator for Requirements Grouping | CHAR | 1 | 0 | — | KZBED |
|  | `EISBE` | Safety Stock | QUAN | 13 | 3 | — | EISBE |
|  | `MINBE` | Reorder Point | QUAN | 13 | 3 | — | MINBE |
|  | `DISLS` | Lot Sizing Procedure within Materials Planning | CHAR | 2 | 0 | T439A | DISLS |
|  | `BSTRF` | Rounding value for purchase order quantity | QUAN | 13 | 3 | — | BSTRF |
|  | `BSTMI` | Minimum Lot Size | QUAN | 13 | 3 | — | BSTMI |
|  | `BSTMA` | Maximum Lot Size | QUAN | 13 | 3 | — | BSTMA |
|  | `BSTFE` | Fixed lot size | QUAN | 13 | 3 | — | BSTFE |
|  | `MABST` | Maximum Stock Level | QUAN | 13 | 3 | — | MABST |
|  | `AUSSS` | Assembly scrap in percent | DEC | 5 | 2 | — | AUSSS |
|  | `LOSFX` | Lot-Size-Independent Costs | CURR | 11 | 2 | — | LOSFX |
|  | `LAGPR` | Storage Costs Percentage Code | CHAR | 1 | 0 | T439L | LAGPR |
|  | `AUFTL` | Splitting Indicator | CHAR | 1 | 0 | T439P | AUFTL |
|  | `LGRAD` | Service level | DEC | 3 | 1 | — | LGRAD |
|  | `WEBAZ` | Goods receipt processing time in days | DEC | 3 | 0 | — | WEBAZ |
|  | `USEQU` | Quota arrangement usage | CHAR | 1 | 0 | TMQ2 | USEQU |
|  | `PERKZ` | Period Indicator | CHAR | 1 | 0 | — | PERKZ |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | T009 | PERIV |
|  | `EKGRP` | Purchasing Group | CHAR | 3 | 0 | T024 | EKGRP |
|  | `MRPPP` | PPC Planning Calendar | CHAR | 3 | 0 | T439G | MRPPP |
|  | `SAUFT` | Indicator: Repetitive Manufacturing Allowed | CHAR | 1 | 0 | — | SA_SAUFT |
|  | `SFEPR` | Repetitive Manufacturing Profile | CHAR | 4 | 0 | T437S | SFEPR |
|  | `FXHOR` | Planning time fence | NUMC | 3 | 0 | — | FXHOR |
|  | `VRMOD` | Consumption mode | CHAR | 1 | 0 | — | VRMOD |
|  | `VINT1` | Consumption period: backward | NUMC | 3 | 0 | — | VINT1 |
|  | `VINT2` | Consumption period: forward | NUMC | 3 | 0 | — | VINT2 |
|  | `DISGR` | MRP Group | CHAR | 4 | 0 | T438M | DISGR |
|  | `KAUSF` | Component Scrap in Percent | DEC | 5 | 2 | — | KAUSF |
|  | `ALTSL` | Method for Selecting Alternative Bills of Material | CHAR | 1 | 0 | — | ALTSL |
|  | `MISKZ` | Mixed MRP indicator | CHAR | 1 | 0 | — | MISKZ |
|  | `WZEIT` | Total replenishment lead time (in workdays) | DEC | 3 | 0 | — | WZEIT |
|  | `VPMAT` | Planning material | CHAR | 40 | 0 | MARA | VPMAT |
|  | `VPWRK` | Planning plant | CHAR | 4 | 0 | MARC | VPWRK |
|  | `VPREF` | Conv. factor f. plng material | CHAR | 10 | 0 | — | VPREF |
|  | `TAKZT` | Takt time | DEC | 3 | 0 | — | TAKZT |
|  | `RWPRO` | Range of coverage profile | CHAR | 3 | 0 | T438R | RWPRO |
|  | `LFRHY` | Planning Cycle | CHAR | 3 | 0 | T439G | LFRHY |
|  | `RDPRF` | Rounding Profile | CHAR | 4 | 0 | RDPR | RDPRF |
|  | `STRGR` | Planning Strategy Group | CHAR | 2 | 0 | T461P | STRGR |
|  | `SOBSL` | Special procurement type | CHAR | 2 | 0 | T460A | SOBSL |
|  | `RGEKZ` | Indicator: Backflush | CHAR | 1 | 0 | — | RGEKM |
|  | `SCHGT` | Indicator: bulk material | CHAR | 1 | 0 | — | SCHGT |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `SHFLG` | Safety time indicator (with or without safety time) | CHAR | 1 | 0 | — | SHFLG |
|  | `SHZET` | Safety Time (in Workdays) | NUMC | 2 | 0 | — | SHZET |
|  | `MDACH` | Action Control: Planned Order Processing | CHAR | 2 | 0 | T46AC | MDACH |
|  | `LGPRO` | Issue Storage Location | CHAR | 4 | 0 | T001L | LGPRO |
|  | `MTVFP` | Checking Group for Availability Check | CHAR | 2 | 0 | TMVF | MTVFP |
|  | `BESKZ` | Procurement Type | CHAR | 1 | 0 | — | BESKZ |
|  | `KZECH` | Determination of batch entry in the production/process order | CHAR | 1 | 0 | — | KZECH |
|  | `EISLO` | Minimum Safety Stock | QUAN | 13 | 3 | — | EISLO |
|  | `PLIFZX` | Consider Planned Delivery Time of the MRP Area | CHAR | 1 | 0 | — | MD_PLIFZ_DB |
|  | `LGFSB` | Default storage location for external procurement | CHAR | 4 | 0 | T001L | LGFSB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001L` | `LGPRO`, `LGFSB` |
| `T439G` | `MRPPP`, `LFRHY` |
| `MARA` | `VPMAT` |
| `MARC` | `VPWRK` |
| `RDPR` | `RDPRF` |
| `T000` | `MANDT` |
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
