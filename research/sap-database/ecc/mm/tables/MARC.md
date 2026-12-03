# MARC — SAP ECC 表结构

- **字段总数**: 153
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PSTAT` | Maintenance status | PSTAT_D | — | CHAR | 15 | 0 |
| `LVORM` | Flag Material for Deletion at Plant Level | LVOWK | — | CHAR | 1 | 0 |
| `BWTTY` | Valuation Category | BWTTY_D | T149C | CHAR | 1 | 0 |
| `XCHAR` | Batch management indicator (internal) | XCHAR | — | CHAR | 1 | 0 |
| `MMSTA` | Plant-Specific Material Status | MMSTA | T141 | CHAR | 2 | 0 |
| `MMSTD` | Date from which the plant-specific material status is valid | MMSTD | — | DATS | 8 | 0 |
| `MAABC` | ABC Indicator | MAABC | TMABC | CHAR | 1 | 0 |
| `KZKRI` | Indicator: Critical part | KZKRI | — | CHAR | 1 | 0 |
| `EKGRP` | Purchasing Group | EKGRP | T024 | CHAR | 3 | 0 |
| `AUSME` | Unit of issue | AUSME | T006 | UNIT | 3 | 0 |
| `DISPR` | Material: MRP profile | DISPR | MDIP | CHAR | 4 | 0 |
| `DISMM` | MRP Type | DISMM | T438A | CHAR | 2 | 0 |
| `DISPO` | MRP Controller (Materials Planner) | DISPO | T024D | CHAR | 3 | 0 |
| `KZDIE` | Indicator: MRP controller is buyer (deactivated) | KZDIE | — | CHAR | 1 | 0 |
| `PLIFZ` | Planned Delivery Time in Days | PLIFZ | — | DEC | 3 | 0 |
| `WEBAZ` | Goods Receipt Processing Time in Days | WEBAZ | — | DEC | 3 | 0 |
| `PERKZ` | Period Indicator | PERKZ | — | CHAR | 1 | 0 |
| `AUSSS` | Assembly scrap in percent | AUSSS | — | DEC | 5 | 2 |
| `DISLS` | Lot size (materials planning) | DISLS | T439A | CHAR | 2 | 0 |
| `BESKZ` | Procurement Type | BESKZ | — | CHAR | 1 | 0 |
| `SOBSL` | Special procurement type | SOBSL | T460A | CHAR | 2 | 0 |
| `MINBE` | Reorder Point | MINBE | — | QUAN | 13 | 3 |
| `EISBE` | Safety Stock | EISBE | — | QUAN | 13 | 3 |
| `BSTMI` | Minimum Lot Size | BSTMI | — | QUAN | 13 | 3 |
| `BSTMA` | Maximum Lot Size | BSTMA | — | QUAN | 13 | 3 |
| `BSTFE` | Fixed lot size | BSTFE | — | QUAN | 13 | 3 |
| `BSTRF` | Rounding value for purchase order quantity | BSTRF | — | QUAN | 13 | 3 |
| `MABST` | Maximum stock level | MABST | — | QUAN | 13 | 3 |
| `LOSFX` | Ordering costs | LOSFX | — | CURR | 11 | 2 |
| `SBDKZ` | Dependent requirements ind. for individual and coll. reqmts | SBDKZ | — | CHAR | 1 | 0 |
| `LAGPR` | Storage costs indicator | LAGPR | T439L | CHAR | 1 | 0 |
| `ALTSL` | Method for Selecting Alternative Bills of Material | ALTSL | — | CHAR | 1 | 0 |
| `KZAUS` | Discontinuation indicator | KZAUS | — | CHAR | 1 | 0 |
| `AUSDT` | Effective-Out Date | AUSDT | — | DATS | 8 | 0 |
| `NFMAT` | Follow-Up Material | NFMAT | MARA | CHAR | 18 | 0 |
| `KZBED` | Indicator for Requirements Grouping | KZBED | — | CHAR | 1 | 0 |
| `MISKZ` | Mixed MRP indicator | MISKZ | — | CHAR | 1 | 0 |
| `FHORI` | Scheduling Margin Key for Floats | FHORI | T436A | CHAR | 3 | 0 |
| `PFREI` | Indicator: automatic fixing of planned orders | PFREI | — | CHAR | 1 | 0 |
| `FFREI` | Release indicator for production orders | FFREI | — | CHAR | 1 | 0 |
| `RGEKZ` | Indicator: Backflush | RGEKM | — | CHAR | 1 | 0 |
| `FEVOR` | Production Supervisor | FEVOR | T024F | CHAR | 3 | 0 |
| `BEARZ` | Processing time | BEARZ | — | DEC | 5 | 2 |
| `RUEZT` | Setup and teardown time | RUEZT | — | DEC | 5 | 2 |
| `TRANZ` | Interoperation time | TRANZ | — | DEC | 5 | 2 |
| `BASMG` | Base quantity | BASMG | — | QUAN | 13 | 3 |
| `DZEIT` | In-house production time | DZEIT | — | DEC | 3 | 0 |
| `MAXLZ` | Maximum Storage Period | MAXLZ | — | DEC | 5 | 0 |
| `LZEIH` | Unit for maximum storage period | LZEIH | T006 | UNIT | 3 | 0 |
| `KZPRO` | Indicator: withdrawal of stock from production bin | KZPRO | — | CHAR | 1 | 0 |
| `GPMKZ` | Indicator: Material Included in Rough-Cut Planning | GPMKZ | — | CHAR | 1 | 0 |
| `UEETO` | Overdelivery tolerance limit | UEETO | — | DEC | 3 | 1 |
| `UEETK` | Indicator: Unlimited Overdelivery Allowed | UEETK | — | CHAR | 1 | 0 |
| `UNETO` | Underdelivery tolerance limit | UNETO | — | DEC | 3 | 1 |
| `WZEIT` | Total replenishment lead time (in workdays) | WZEIT | — | DEC | 3 | 0 |
| `ATPKZ` | Replacement part | ATPKZ | — | CHAR | 1 | 0 |
| `VZUSL` | Surcharge factor for cost in percent | VZUSL | — | DEC | 5 | 2 |
| `HERBL` | State of manufacture | HERBL | — | CHAR | 2 | 0 |
| `INSMK` | Post to Inspection Stock | INSMK_MAT | — | CHAR | 1 | 0 |
| `SPROZ` | Sample for quality inspection (in %) (deactivated) | SPROZ | — | DEC | 3 | 1 |
| `QUAZT` | Quarantine period (deactivated) | QUAZT | — | DEC | 3 | 0 |
| `SSQSS` | Control Key for Quality Management in Procurement | QSSPUR | TQ08 | CHAR | 8 | 0 |
| `MPDAU` | Mean inspection duration (deactivated) | MPDAU | — | DEC | 5 | 0 |
| `KZPPV` | Indicator for inspection plan (deactivated) | KZPPV | — | CHAR | 1 | 0 |
| `KZDKZ` | Documentation required indicator | KZDKZ | — | CHAR | 1 | 0 |
| `WSTGH` | Active substance content (deactivated) | WSTGH | — | DEC | 9 | 0 |
| `PRFRQ` | Interval until next recurring inspection | PRFRQ | — | DEC | 5 | 0 |
| `NKMPR` | Date according to check sampling inspection (deactivated) | NKMPR | — | DATS | 8 | 0 |
| `UMLMC` | Stock in Transfer (Plant to Plant) | UMLME | — | QUAN | 13 | 3 |
| `LADGR` | Loading Group | LADGR | TLGR | CHAR | 4 | 0 |
| `XCHPF` | Batch management requirement indicator | XCHPF | — | CHAR | 1 | 0 |
| `USEQU` | Quota arrangement usage | USEQU | TMQ2 | CHAR | 1 | 0 |
| `LGRAD` | Service level | LGRAD | — | DEC | 3 | 1 |
| `AUFTL` | Splitting Indicator | AUFTL | T439P | CHAR | 1 | 0 |
| `PLVAR` | Plan Version | PLVAR | T778P | CHAR | 2 | 0 |
| `OTYPE` | Object Type | OTYPE | T778O | CHAR | 2 | 0 |
| `OBJID` | Object ID | OBJEKTID | — | NUMC | 8 | 0 |
| `MTVFP` | Checking Group for Availability Check | MTVFP | TMVF | CHAR | 2 | 0 |
| `PERIV` | Fiscal Year Variant | PERIV | T009 | CHAR | 2 | 0 |
| `KZKFK` | Indicator: take correction factors into account | KZKFK | — | CHAR | 1 | 0 |
| `VRVEZ` | Shipping setup time | VRVEZ | — | DEC | 5 | 2 |
| `VBAMG` | Base quantity for capacity planning in shipping | VBAMG | — | QUAN | 13 | 3 |
| `VBEAZ` | Shipping processing time | VBEAZ | — | DEC | 5 | 2 |
| `LIZYK` | Deactivated | DUMMYLIZYK | — | CHAR | 4 | 0 |
| `BWSCL` | Source of Supply | BWSCL | TMBW1 | CHAR | 1 | 0 |
| `KAUTB` | Indicator: "automatic purchase order allowed" | KAUTB | — | CHAR | 1 | 0 |
| `KORDB` | Indicator: Source list requirement | KORDB | — | CHAR | 1 | 0 |
| `STAWN` | Commodity Code/Import Code Number for Foreign Trade | STAWN | T604 | CHAR | 17 | 0 |
| `HERKL` | Country of origin of the material | HERKL | T005 | CHAR | 3 | 0 |
| `HERKR` | Region of origin of material (non-preferential origin) | HERKR | T005S | CHAR | 3 | 0 |
| `EXPME` | Unit of measure for commodity code (foreign trade) | EXPME | T006 | UNIT | 3 | 0 |
| `MTVER` | Export/import material group | MTVER | TVFM | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `TRAME` | Stock in Transit | TRAME | — | QUAN | 13 | 3 |
| `MRPPP` | PPC planning calendar | MRPPP | T439G | CHAR | 3 | 0 |
| `SAUFT` | Ind.: Repetitive mfg allowed | SA_SAUFT | — | CHAR | 1 | 0 |
| `FXHOR` | Planning time fence | FXHOR | — | NUMC | 3 | 0 |
| `VRMOD` | Consumption mode | VRMOD | — | CHAR | 1 | 0 |
| `VINT1` | Consumption period: backward | VINT1 | — | NUMC | 3 | 0 |
| `VINT2` | Consumption period: forward | VINT2 | — | NUMC | 3 | 0 |
| `VERKZ` | Version Indicator | CK_VERK1 | — | CHAR | 1 | 0 |
| `STLAL` | Alternative BOM | STALT | — | CHAR | 2 | 0 |
| `STLAN` | BOM Usage | STLAN | T416 | CHAR | 1 | 0 |
| `PLNNR` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `APLAL` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `LOSGR` | Lot Size for Product Costing | CK_LOSGR | — | QUAN | 13 | 3 |
| `SOBSK` | Special Procurement Type for Costing | CK_SOBSL | T460A | CHAR | 2 | 0 |
| `FRTME` | Production unit | FRTME | T006 | UNIT | 3 | 0 |
| `LGPRO` | Issue Storage Location | LGPRO | T001L | CHAR | 4 | 0 |
| `DISGR` | MRP Group | DISGR | T438M | CHAR | 4 | 0 |
| `KAUSF` | Component scrap in percent | KAUSF | — | DEC | 5 | 2 |
| `QZGTP` | Certificate Type | QZGTYP | TQ05 | CHAR | 4 | 0 |
| `QMATV` | Inspection Setup Exists for Material/Plant | QMATV | — | CHAR | 1 | 0 |
| `TAKZT` | Takt time | TAKZT | — | DEC | 3 | 0 |
| `RWPRO` | Range of coverage profile | RWPRO | T438R | CHAR | 3 | 0 |
| `COPAM` | Local field name for CO/PA link to SOP | COPAM | — | CHAR | 10 | 0 |
| `ABCIN` | Physical inventory indicator for cycle counting | ABCIN | T159C | CHAR | 1 | 0 |
| `AWSLS` | Variance Key | AWSLS | TKV01 | CHAR | 6 | 0 |
| `SERNP` | Serial Number Profile | SERAIL | T377P | CHAR | 4 | 0 |
| `CUOBJ` | Internal object number | CUOBM | — | NUMC | 18 | 0 |
| `STDPD` | Configurable material | STDPD | MARA | CHAR | 18 | 0 |
| `SFEPR` | Repetitive manufacturing profile | SFEPR | T437S | CHAR | 4 | 0 |
| `XMCNG` | Negative stocks allowed in plant | XMCNG | — | CHAR | 1 | 0 |
| `QSSYS` | Required QM System for Vendor | QSSYS_SOLL | TQ02 | CHAR | 4 | 0 |
| `LFRHY` | Planning cycle | LFRHY | T439G | CHAR | 3 | 0 |
| `RDPRF` | Rounding Profile | RDPRF | RDPR | CHAR | 4 | 0 |
| `VRBMT` | Reference material for consumption | VRBMT | MARA | CHAR | 18 | 0 |
| `VRBWK` | Reference plant for consumption | VRBWK | T001W | CHAR | 4 | 0 |
| `VRBDT` | To date of the material to be copied for consumption | VRBDT | — | DATS | 8 | 0 |
| `VRBFK` | Multiplier for reference material for consumption | VRBFK | — | DEC | 4 | 2 |
| `AUTRU` | Reset Forecast Model Automatically | AUTRU | — | CHAR | 1 | 0 |
| `PREFE` | Preference indicator in export/import | PREFE | — | CHAR | 1 | 0 |
| `PRENC` | Exemption certificate: Indicator for legal control | PRENC | — | CHAR | 1 | 0 |
| `PRENO` | Exemption certificate number for legal control | PRENN | — | CHAR | 8 | 0 |
| `PREND` | Exemption certificate: Issue date of exemption certificate | PREND | — | DATS | 8 | 0 |
| `PRENE` | Indicator: Vendor declaration exists | PRENE | — | CHAR | 1 | 0 |
| `PRENG` | Validity date of vendor declaration | PRENG | — | DATS | 8 | 0 |
| `ITARK` | Indicator: Military goods | ITARK | — | CHAR | 1 | 0 |
| `SERVG` | IS-R service level | W_SERVGRD | TWSG | CHAR | 1 | 0 |
| `KZKUP` | Indicator: Material can be co-product | KZKUPMAT | — | CHAR | 1 | 0 |
| `STRGR` | Planning strategy group | STRGR | T461P | CHAR | 2 | 0 |
| `CUOBV` | Internal object number of configurable material for planning | CUOBV | — | NUMC | 18 | 0 |
| `LGFSB` | Default storage location for external procurement | LGFSB | T001L | CHAR | 4 | 0 |
| `SCHGT` | Indicator: Bulk Material | SCHGT | — | CHAR | 1 | 0 |
| `CCFIX` | CC indicator is fixed | CCFIX | — | CHAR | 1 | 0 |
| `EPRIO` | Stock determination group | BF_GROUP | T434G | CHAR | 4 | 0 |
| `QMATA` | Material Authorization Group for Activities in QM | QMATAUTH | TQ01B | CHAR | 6 | 0 |
| `RESVP` | Period of adjustment for planned independent requirements | RESVP | — | DEC | 3 | 0 |
| `PLNTY` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `UOMGR` | Unit of Mearsure Group (Oil, Natural Gas,...) | OIB_UOMGR | OIB06 | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR`, `NFMAT`, `STDPD`, `VRBMT` |
| `T006` | `AUSME`, `LZEIH`, `EXPME`, `FRTME` |
| `T001L` | `LGPRO`, `LGFSB` |
| `T001W` | `WERKS`, `VRBWK` |
| `T439G` | `MRPPP`, `LFRHY` |
| `T460A` | `SOBSL`, `SOBSK` |
| `MDIP` | `DISPR` |
| `OIB06` | `UOMGR` |
| `RDPR` | `RDPRF` |
| `T000` | `MANDT` |
| `T005` | `HERKL` |
| `T005S` | `HERKR` |
| `T009` | `PERIV` |
| `T024` | `EKGRP` |
| `T024D` | `DISPO` |
| `T024F` | `FEVOR` |
| `T141` | `MMSTA` |
| `T149C` | `BWTTY` |
| `T159C` | `ABCIN` |
| `T377P` | `SERNP` |
| `T416` | `STLAN` |
| `T434G` | `EPRIO` |
| `T436A` | `FHORI` |
| `T437S` | `SFEPR` |
| `T438A` | `DISMM` |
| `T438M` | `DISGR` |
| `T438R` | `RWPRO` |
| `T439A` | `DISLS` |
| `T439L` | `LAGPR` |
| `T439P` | `AUFTL` |
| `T461P` | `STRGR` |
| `T604` | `STAWN` |
| `T778O` | `OTYPE` |
| `T778P` | `PLVAR` |
| `TCA01` | `PLNTY` |
| `TKV01` | `AWSLS` |
| `TLGR` | `LADGR` |
| `TMABC` | `MAABC` |
| `TMBW1` | `BWSCL` |
| `TMQ2` | `USEQU` |
| `TMVF` | `MTVFP` |
| `TQ01B` | `QMATA` |
| `TQ02` | `QSSYS` |
| `TQ05` | `QZGTP` |
| `TQ08` | `SSQSS` |
| `TVFM` | `MTVER` |
| `TWSG` | `SERVG` |
