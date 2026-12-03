# MARC — SAP S/4HANA 表结构

> SAP table MARC has 3 primary key fields: MANDT,MATNR,WERKS.

- **字段总数**: 304
- **主键字段**: 3
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `WERKS` | Plant | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `PSTAT` | Maintenance status | CHAR | 15 | 0 | — | PSTAT_D |
|  | `LVORM` | Flag Material for Deletion at Plant Level | CHAR | 1 | 0 | — | LVOWK |
|  | `BWTTY` | Valuation Category | CHAR | 1 | 0 | T149C | BWTTY_D |
|  | `XCHAR` | Batch management indicator (internal) | CHAR | 1 | 0 | — | XCHAR |
|  | `MMSTA` | Plant-Specific Material Status | CHAR | 2 | 0 | T141 | MMSTA |
|  | `MMSTD` | Date from Which the Plant-Specific Material Status Is Valid | DATS | 8 | 0 | — | MMSTD |
|  | `MAABC` | ABC Indicator | CHAR | 1 | 0 | TMABC | MAABC |
|  | `KZKRI` | Indicator: Critical part | CHAR | 1 | 0 | — | KZKRI |
|  | `EKGRP` | Purchasing Group | CHAR | 3 | 0 | T024 | EKGRP |
|  | `AUSME` | Unit of issue | UNIT | 3 | 0 | T006 | AUSME |
|  | `DISPR` | Material: MRP profile | CHAR | 4 | 0 | MDIP | DISPR |
|  | `DISMM` | MRP Type | CHAR | 2 | 0 | T438A | DISMM |
|  | `DISPO` | MRP Controller | CHAR | 3 | 0 | T024D | DISPO |
|  | `KZDIE` | Indicator: MRP controller is buyer (deactivated) | CHAR | 1 | 0 | — | KZDIE |
|  | `PLIFZ` | Planned Delivery Time in Days | DEC | 3 | 0 | — | PLIFZ |
|  | `WEBAZ` | Goods receipt processing time in days | DEC | 3 | 0 | — | WEBAZ |
|  | `PERKZ` | Period Indicator | CHAR | 1 | 0 | — | PERKZ |
|  | `AUSSS` | Assembly scrap in percent | DEC | 5 | 2 | — | AUSSS |
|  | `DISLS` | Lot Sizing Procedure within Materials Planning | CHAR | 2 | 0 | T439A | DISLS |
|  | `BESKZ` | Procurement Type | CHAR | 1 | 0 | — | BESKZ |
|  | `SOBSL` | Special procurement type | CHAR | 2 | 0 | T460A | SOBSL |
|  | `MINBE` | Reorder Point | QUAN | 13 | 3 | — | MINBE |
|  | `EISBE` | Safety Stock | QUAN | 13 | 3 | — | EISBE |
|  | `BSTMI` | Minimum Lot Size | QUAN | 13 | 3 | — | BSTMI |
|  | `BSTMA` | Maximum Lot Size | QUAN | 13 | 3 | — | BSTMA |
|  | `BSTFE` | Fixed lot size | QUAN | 13 | 3 | — | BSTFE |
|  | `BSTRF` | Rounding value for purchase order quantity | QUAN | 13 | 3 | — | BSTRF |
|  | `MABST` | Maximum Stock Level | QUAN | 13 | 3 | — | MABST |
|  | `LOSFX` | Lot-Size-Independent Costs | CURR | 11 | 2 | — | LOSFX |
|  | `SBDKZ` | Dependent requirements ind. for individual and coll. reqmts | CHAR | 1 | 0 | — | SBDKZ |
|  | `LAGPR` | Storage Costs Percentage Code | CHAR | 1 | 0 | T439L | LAGPR |
|  | `ALTSL` | Method for Selecting Alternative Bills of Material | CHAR | 1 | 0 | — | ALTSL |
|  | `KZAUS` | Discontinuation indicator | CHAR | 1 | 0 | — | KZAUS |
|  | `AUSDT` | Effective-Out Date | DATS | 8 | 0 | — | AUSDT |
|  | `NFMAT` | Follow-Up Material | CHAR | 40 | 0 | MARA | NFMAT |
|  | `KZBED` | Indicator for Requirements Grouping | CHAR | 1 | 0 | — | KZBED |
|  | `MISKZ` | Mixed MRP indicator | CHAR | 1 | 0 | — | MISKZ |
|  | `FHORI` | Scheduling Margin Key for Floats | CHAR | 3 | 0 | T436A | FHORI |
|  | `PFREI` | Indicator: automatic fixing of planned orders | CHAR | 1 | 0 | — | PFREI |
|  | `FFREI` | Release indicator for production orders | CHAR | 1 | 0 | — | FFREI |
|  | `RGEKZ` | Indicator: Backflush | CHAR | 1 | 0 | — | RGEKM |
|  | `FEVOR` | Production Supervisor | CHAR | 3 | 0 | T024F | FEVOR |
|  | `BEARZ` | Processing time | DEC | 5 | 2 | — | BEARZ |
|  | `RUEZT` | Setup and teardown time | DEC | 5 | 2 | — | RUEZT |
|  | `TRANZ` | Interoperation time | DEC | 5 | 2 | — | TRANZ |
|  | `BASMG` | Base quantity | QUAN | 13 | 3 | — | BASMG |
|  | `DZEIT` | In-house production time | DEC | 3 | 0 | — | DZEIT |
|  | `MAXLZ` | Maximum Storage Period | DEC | 5 | 0 | — | MAXLZ |
|  | `LZEIH` | Unit for maximum storage period | UNIT | 3 | 0 | T006 | LZEIH |
|  | `KZPRO` | Indicator: withdrawal of stock from production bin | CHAR | 1 | 0 | — | KZPRO |
|  | `GPMKZ` | Indicator: Material Included in Rough-Cut Planning | CHAR | 1 | 0 | — | GPMKZ |
|  | `UEETO` | Overdelivery tolerance limit | DEC | 3 | 1 | — | UEETO |
|  | `UEETK` | Indicator: Unlimited Overdelivery Allowed | CHAR | 1 | 0 | — | UEETK |
|  | `UNETO` | Underdelivery tolerance limit | DEC | 3 | 1 | — | UNETO |
|  | `WZEIT` | Total replenishment lead time (in workdays) | DEC | 3 | 0 | — | WZEIT |
|  | `ATPKZ` | Replacement part | CHAR | 1 | 0 | — | ATPKZ |
|  | `VZUSL` | Surcharge factor for cost in percent | DEC | 5 | 2 | — | VZUSL |
|  | `HERBL` | State of manufacture | CHAR | 2 | 0 | — | HERBL |
|  | `INSMK` | Post to Inspection Stock | CHAR | 1 | 0 | — | INSMK_MAT |
|  | `SPROZ` | Sample for quality inspection (in %) (deactivated) | DEC | 3 | 1 | — | SPROZ |
|  | `QUAZT` | Quarantine period (deactivated) | DEC | 3 | 0 | — | QUAZT |
|  | `SSQSS` | Control Key for Quality Management in Procurement | CHAR | 8 | 0 | TQ08 | QSSPUR |
|  | `MPDAU` | Mean inspection duration (deactivated) | DEC | 5 | 0 | — | MPDAU |
|  | `KZPPV` | Indicator for inspection plan (deactivated) | CHAR | 1 | 0 | — | KZPPV |
|  | `KZDKZ` | Documentation required indicator | CHAR | 1 | 0 | — | KZDKZ |
|  | `WSTGH` | Active substance content (deactivated) | DEC | 9 | 0 | — | WSTGH |
|  | `PRFRQ` | Interval Until Next Recurring Inspection | DEC | 5 | 0 | — | PRFRQ |
|  | `NKMPR` | Date according to check sampling inspection (deactivated) | DATS | 8 | 0 | — | NKMPR |
|  | `UMLMC` | Stock in transfer (plant to plant) | QUAN | 13 | 3 | — | UMLME |
|  | `LADGR` | Loading Group | CHAR | 4 | 0 | TLGR | LADGR |
|  | `XCHPF` | Batch Management Requirement Indicator for Plant | CHAR | 1 | 0 | — | XCHPF_WERKS |
|  | `USEQU` | Quota arrangement usage | CHAR | 1 | 0 | TMQ2 | USEQU |
|  | `LGRAD` | Service level | DEC | 3 | 1 | — | LGRAD |
|  | `AUFTL` | Splitting Indicator | CHAR | 1 | 0 | T439P | AUFTL |
|  | `PLVAR` | Plan Version | CHAR | 2 | 0 | T778P | PLVAR |
|  | `OTYPE` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
|  | `OBJID` | Object ID | NUMC | 8 | 0 | — | OBJEKTID |
|  | `MTVFP` | Checking Group for Availability Check | CHAR | 2 | 0 | TMVF | MTVFP |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | T009 | PERIV |
|  | `KZKFK` | Indicator: take correction factors into account | CHAR | 1 | 0 | — | KZKFK |
|  | `VRVEZ` | Shipping setup time | DEC | 5 | 2 | — | VRVEZ |
|  | `VBAMG` | Base quantity for capacity planning in shipping | QUAN | 13 | 3 | — | VBAMG |
|  | `VBEAZ` | Shipping processing time | DEC | 5 | 2 | — | VBEAZ |
|  | `LIZYK` | Deactivated | CHAR | 4 | 0 | * | DUMMYLIZYK |
|  | `BWSCL` | Source of Supply | CHAR | 1 | 0 | TMBW1 | BWSCL |
|  | `KAUTB` | Indicator: "automatic purchase order allowed" | CHAR | 1 | 0 | — | KAUTB |
|  | `KORDB` | Indicator: Source list requirement | CHAR | 1 | 0 | — | KORDB |
|  | `STAWN` | Commodity Code | CHAR | 17 | 0 | * | STAWN |
|  | `HERKL` | Country/Region of Origin of Material (Non-Preferential Ori.) | CHAR | 3 | 0 | T005 | HERKL |
|  | `HERKR` | Region of Origin of Material (Non-Preferential Origin) | CHAR | 3 | 0 | T005S | HERKR |
|  | `EXPME` | Unit of measure for commodity code (foreign trade) | UNIT | 3 | 0 | * | EXPME |
|  | `MTVER` | Material Group for Intrastat | CHAR | 4 | 0 | TVFM | MTVER |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |
|  | `TRAME` | Stock in Transit | QUAN | 13 | 3 | — | TRAME |
|  | `MRPPP` | PPC Planning Calendar | CHAR | 3 | 0 | T439G | MRPPP |
|  | `SAUFT` | Indicator: Repetitive Manufacturing Allowed | CHAR | 1 | 0 | — | SA_SAUFT |
|  | `FXHOR` | Planning time fence | NUMC | 3 | 0 | — | FXHOR |
|  | `VRMOD` | Consumption mode | CHAR | 1 | 0 | — | VRMOD |
|  | `VINT1` | Consumption period: backward | NUMC | 3 | 0 | — | VINT1 |
|  | `VINT2` | Consumption period: forward | NUMC | 3 | 0 | — | VINT2 |
|  | `VERKZ` | Version Indicator | CHAR | 1 | 0 | — | CK_VERK1 |
|  | `STLAL` | Alternative BOM | CHAR | 2 | 0 | — | STALT |
|  | `STLAN` | BOM Usage | CHAR | 1 | 0 | T416 | STLAN |
|  | `PLNNR` | Key for Task List Group | CHAR | 8 | 0 | — | PLNNR |
|  | `APLAL` | Group Counter | CHAR | 2 | 0 | — | PLNAL |
|  | `LOSGR` | Lot Size for Product Costing | QUAN | 13 | 3 | — | CK_LOSGR |
|  | `SOBSK` | Special Procurement Type for Costing | CHAR | 2 | 0 | T460A | CK_SOBSL |
|  | `FRTME` | Production unit | UNIT | 3 | 0 | T006 | FRTME |
|  | `LGPRO` | Issue Storage Location | CHAR | 4 | 0 | T001L | LGPRO |
|  | `DISGR` | MRP Group | CHAR | 4 | 0 | T438M | DISGR |
|  | `KAUSF` | Component Scrap in Percent | DEC | 5 | 2 | — | KAUSF |
|  | `QZGTP` | Certificate Type | CHAR | 4 | 0 | TQ05 | QZGTYP |
|  | `QMATV` | Inspection Setup Exists for Material/Plant | CHAR | 1 | 0 | — | QMATV |
|  | `TAKZT` | Takt time | DEC | 3 | 0 | — | TAKZT |
|  | `RWPRO` | Range of coverage profile | CHAR | 3 | 0 | T438R | RWPRO |
|  | `COPAM` | Local field name for CO/PA link to SOP | CHAR | 10 | 0 | — | COPAM |
|  | `ABCIN` | Physical Inventory Indicator for Cycle Counting | CHAR | 1 | 0 | T159C | ABCIN |
|  | `AWSLS` | Variance Key | CHAR | 6 | 0 | TKV01 | AWSLS |
|  | `SERNP` | Serial Number Profile | CHAR | 4 | 0 | T377P | SERAIL |
|  | `CUOBJ` | Internal object number | NUMC | 18 | 0 | — | CUOBM |
|  | `STDPD` | Configurable material | CHAR | 40 | 0 | MARA | STDPD |
|  | `SFEPR` | Repetitive Manufacturing Profile | CHAR | 4 | 0 | T437S | SFEPR |
|  | `XMCNG` | Negative stocks allowed in plant | CHAR | 1 | 0 | — | XMCNG |
|  | `QSSYS` | Required QM System for Supplier | CHAR | 4 | 0 | TQ02 | QSSYS_SOLL |
|  | `LFRHY` | Planning Cycle | CHAR | 3 | 0 | T439G | LFRHY |
|  | `RDPRF` | Rounding Profile | CHAR | 4 | 0 | RDPR | RDPRF |
|  | `VRBMT` | Reference material for consumption | CHAR | 40 | 0 | MARA | VRBMT |
|  | `VRBWK` | Reference plant for consumption | CHAR | 4 | 0 | T001W | VRBWK |
|  | `VRBDT` | To date of the material to be copied for consumption | DATS | 8 | 0 | — | VRBDT |
|  | `VRBFK` | Multiplier for reference material for consumption | DEC | 4 | 2 | — | VRBFK |
|  | `AUTRU` | Reset Forecast Model Automatically | CHAR | 1 | 0 | — | AUTRU |
|  | `PREFE` | Customs Preference | CHAR | 1 | 0 | — | PREFE |
|  | `PRENC` | Exemption certificate: Indicator for legal control | CHAR | 1 | 0 | — | PRENC |
|  | `PRENO` | Exemption certificate number for legal control | CHAR | 8 | 0 | — | PRENN |
|  | `PREND` | Exemption certificate: Issue date of exemption certificate | DATS | 8 | 0 | — | PREND |
|  | `PRENE` | Indicator: Vendor declaration exists | CHAR | 1 | 0 | — | PRENE |
|  | `PRENG` | Validity date of vendor declaration | DATS | 8 | 0 | — | PRENG |
|  | `ITARK` | Indicator: Military goods | CHAR | 1 | 0 | — | ITARK |
|  | `SERVG` | IS-R service level | CHAR | 1 | 0 | TWSG | W_SERVGRD |
|  | `KZKUP` | Indicator: Material can be co-product | CHAR | 1 | 0 | — | KZKUPMAT |
|  | `STRGR` | Planning Strategy Group | CHAR | 2 | 0 | T461P | STRGR |
|  | `CUOBV` | Internal object number of configurable material for planning | NUMC | 18 | 0 | — | CUOBV |
|  | `LGFSB` | Default storage location for external procurement | CHAR | 4 | 0 | T001L | LGFSB |
|  | `SCHGT` | Indicator: bulk material | CHAR | 1 | 0 | — | SCHGT |
|  | `CCFIX` | CC indicator is fixed | CHAR | 1 | 0 | — | CCFIX |
|  | `EPRIO` | Stock determination group | CHAR | 4 | 0 | T434G | BF_GROUP |
|  | `QMATA` | Material Authorization Group for Activities in QM | CHAR | 6 | 0 | TQ01B | QMATAUTH |
|  | `RESVP` | Period of adjustment for planned independent requirements | DEC | 3 | 0 | — | RESVP |
|  | `PLNTY` | Task List Type | CHAR | 1 | 0 | TCA01 | PLNTY |
|  | `UOMGR` | Unit of Mearsure Group (Oil, Natural Gas,...) | CHAR | 3 | 0 | OIB06 | OIB_UOMGR |
|  | `UMRSL` | Conversion Group (Oil, Natural Gas,..) | CHAR | 4 | 0 | OIB01 | OIB_UMRSL |
|  | `ABFAC` | Air Bouyancy Factor | DEC | 2 | 1 | — | OIL_ABFAC |
|  | `SFCPF` | Production Scheduling Profile | CHAR | 6 | 0 | TCO43 | CO_PRODPRF |
|  | `SHFLG` | Safety time indicator (with or without safety time) | CHAR | 1 | 0 | — | SHFLG |
|  | `SHZET` | Safety Time (in Workdays) | NUMC | 2 | 0 | — | SHZET |
|  | `MDACH` | Action Control: Planned Order Processing | CHAR | 2 | 0 | T46AC | MDACH |
|  | `KZECH` | Determination of batch entry in the production/process order | CHAR | 1 | 0 | — | KZECH |
|  | `MEGRU` | Unit of Measure Group | CHAR | 4 | 0 | TWMEG | MEGRU |
|  | `MFRGR` | Material freight group | CHAR | 8 | 0 | TMFG | MFRGR |
|  | `SFTY_STK_METH` | MRP Safety Stock Method | CHAR | 2 | 0 | — | MRP_SSTOCK_METHOD |
|  | `PROFIL` | Name of Backflush Profile | CHAR | 4 | 0 | PPC_PROFILE | PPC_PROFILE_NAME |
|  | `VKUMC` | Stock transfer sales value (plant to plant) for VO material | CURR | 13 | 2 | — | VKUMC |
|  | `VKTRW` | Transit value at sales price for value-only material | CURR | 13 | 2 | — | VKTRW |
|  | `KZAGL` | Indicator: smooth promotion consumption | CHAR | 1 | 0 | — | KZAGL |
|  | `FVIDK` | Production Version To Be Costed | CHAR | 4 | 0 | * | CK_VERID |
|  | `FXPRU` | Fixed-Price Co-Product | CHAR | 1 | 0 | — | CK_FIXPRKU |
|  | `LOGGR` | Logistics handling group for workload calculation | CHAR | 4 | 0 | TLOG | LOGGR |
|  | `FPRFM` | Distribution profile of material in plant | CHAR | 3 | 0 | TMFPF | FPRFM |
|  | `GLGMG` | Tied Empties Stock | QUAN | 13 | 3 | — | GLGMG |
|  | `VKGLG` | Sales value of tied empties stock | CURR | 13 | 2 | — | VKGLG |
|  | `INDUS` | Material CFOP category | CHAR | 2 | 0 | — | J_1BINDUS3 |
|  | `MOWNR` | CAP: Number of CAP products list | CHAR | 12 | 0 | T618M | MOWNR |
|  | `MOGRU` | Common Agricultural Policy: CAP products group-Foreign Trade | CHAR | 6 | 0 | T618G | MOGRU |
|  | `CASNR` | CAS number for pharmaceutical products in foreign trade | CHAR | 15 | 0 | T610C | CASNR |
|  | `GPNUM` | Production statistics: PRODCOM number for foreign trade | CHAR | 9 | 0 | T609G | GPNUM |
|  | `STEUC` | Control code for consumption taxes in foreign trade | CHAR | 16 | 0 | T604F | STEUC |
|  | `FABKZ` | Indicator: Item Relevant to JIT Delivery Schedules | CHAR | 1 | 0 | — | FABKZ |
|  | `MATGR` | Group of Materials for Transition Matrix | CHAR | 20 | 0 | — | MATNRGROUP |
|  | `VSPVB` | Proposed Supply Area in Material Master Record | CHAR | 10 | 0 | PVBE | VSPVB |
|  | `DPLFS` | Fair share rule | CHAR | 2 | 0 | — | DPLFS |
|  | `DPLPU` | Indicator: push distribution | CHAR | 1 | 0 | — | DPLPU |
|  | `DPLHO` | Deployment horizon in days | DEC | 3 | 0 | — | DPLHO |
|  | `MINLS` | Minimum lot size for Supply Demand Match | QUAN | 13 | 3 | — | CSCP_MINLOTSIZE |
|  | `MAXLS` | Maximum lot size for Supply Demand Match | QUAN | 13 | 3 | — | CSCP_MAXLOTSIZE |
|  | `FIXLS` | Fixed lot size for Supply Demand Match | QUAN | 13 | 3 | — | CSCP_FIXLOTSIZE |
|  | `LTINC` | Lot size increment for  Supply Demand Match | QUAN | 13 | 3 | — | CSCP_LOTINCREMENT |
|  | `COMPL` | This field is no longer used | NUMC | 2 | 0 | TCSCP_COMP_LVL | CSCP_DUMMY |
|  | `CONVT` | Conversion types for production figures | CHAR | 2 | 0 | TCSCP_CONV_TYPE | CSCP_CONV_TYPE |
|  | `SHPRO` | Period Profile for Safety Time | CHAR | 3 | 0 | T438V | SHPRO |
|  | `AHDIS` | MRP relevancy for dependent requirements | CHAR | 1 | 0 | — | AHDIS |
|  | `DIBER` | Indicator: MRP area exists | CHAR | 1 | 0 | — | DIBER |
|  | `KZPSP` | Indicator for cross-project material | CHAR | 1 | 0 | — | KZPSP |
|  | `OCMPF` | Overall profile for order change management | CHAR | 6 | 0 | TCO48 | OCM_GPROFILE |
|  | `APOKZ` | Indicator: Is material relevant for APO | CHAR | 1 | 0 | — | APOKZ |
|  | `MCRUE` | MARDH rec. already exists for per. before last of MARD per. | CHAR | 1 | 0 | — | MCRUE |
|  | `LFMON` | Current period (posting period) | NUMC | 2 | 0 | — | LFMON |
|  | `LFGJA` | Fiscal Year of Current Period | NUMC | 4 | 0 | — | LFGJA |
|  | `EISLO` | Minimum Safety Stock | QUAN | 13 | 3 | — | EISLO |
|  | `NCOST` | Do Not Cost | CHAR | 1 | 0 | — | CK_NO_COSTING |
|  | `ROTATION_DATE` | Strategy for Putaway and Stock Removal | CHAR | 1 | 0 | — | ROTATION_DATE |
|  | `UCHKZ` | Indicator for Original Batch Management | CHAR | 1 | 0 | — | UCHKZ |
|  | `UCMAT` | Reference Material for Original Batches | CHAR | 40 | 0 | MARA | VBOB_OB_RFMAT |
|  | `EXCISE_TAX_RLVNCE` | Excise Tax Relevance Indicator | CHAR | 1 | 0 | — | CMD_PRD_EXCISE_TAX_RLVNCE |
|  | `BWESB` | Valuated Goods Receipt Blocked Stock | QUAN | 13 | 3 | — | BWESB |
|  | `SGT_COVS` | Segmentation Strategy | CHAR | 8 | 0 | SGT_COVS_T | SGT_COVS |
|  | `SGT_STATC` | Segmentation Status | CHAR | 1 | 0 | — | SGT_STATC |
|  | `SGT_SCOPE` | Segmentation Strategy Scope | CHAR | 1 | 0 | — | SGT_SCOPE |
|  | `SGT_MRPSI` | Sort Stock based on Segment | CHAR | 1 | 0 | — | SGT_SRT_STK |
|  | `SGT_PRCM` | Consumption Priority [Obsolete] | CHAR | 1 | 0 | — | SGT_PRCM |
|  | `SGT_CHINT` | Discrete Batch Number [Obsolete] | CHAR | 1 | 0 | — | SGT_CHINT |
|  | `SGT_STK_PRT` | Stock Protection Indicator [Obsolete] | CHAR | 1 | 0 | — | SGT_STK_PRT |
|  | `SGT_DEFSC` | Default Stock Segment value | CHAR | 40 | 0 | — | SGT_DEFSC |
|  | `SGT_MRP_ATP_STATUS` | ATP/MRP Status for Material and Segment [Obsolete] | CHAR | 2 | 0 | — | SGT_MRP_ATP_STATUS |
|  | `SGT_MMSTD` | Date from which the plant-spcific mat. status is valid [OBS] | DATS | 8 | 0 | — | SGT_MMSTD |
|  | `FSH_MG_ARUN_REQ` | Supply Assignment (ARun) | CHAR | 1 | 0 | — | FSH_MG_ARUN_REQ |
|  | `FSH_SEAIM` | Indicator: Season Active in Inventory Management | CHAR | 1 | 0 | — | FSH_SEAIM |
|  | `FSH_VAR_GROUP` | Variant Group | CHAR | 2 | 0 | — | FSH_VAR_GROUP |
|  | `FSH_KZECH` | Indicator: Batch Assignt. during TR to TO conv [OBSOLETE] | CHAR | 1 | 0 | — | FSH_KZECH |
|  | `FSH_CALENDAR_GROUP` | Calendar Group | CHAR | 4 | 0 | — | FSH_CALENDAR_GROUP |
|  | `ARUN_FIX_BATCH` | Assign Batches in Supply Assignment (ARun) | CHAR | 1 | 0 | — | ARUN_FIX_BATCH |
|  | `PPSKZ` | Indicator for Advanced Planning | CHAR | 1 | 0 | — | PPSKZ |
|  | `CONS_PROCG` | Consignment Control | CHAR | 1 | 0 | WRFT_CONS_PROCG | WRF_CONS_PROCG |
|  | `GI_PR_TIME` | Goods Issue Processing Time in Days | DEC | 3 | 0 | — | WRF_PSCD_WABAZ |
|  | `MULTIPLE_EKGRP` | Purchasing Across Purchasing Group | CHAR | 1 | 0 | — | WRF_POHF_OTHER_EKGRP_ALLOW |
|  | `REF_SCHEMA` | Reference Determination Schema | CHAR | 2 | 0 | WRF_REF_RFS | WRF_REF_SCHEMA |
|  | `MIN_TROC` | Minimum Target Range of Coverage | NUMC | 3 | 0 | — | WRF_FRE_TROC_MIN |
|  | `MAX_TROC` | Maximum Target Range of Coverage | NUMC | 3 | 0 | — | WRF_FRE_TROC_MAX |
|  | `TARGET_STOCK` | Target Stock | QUAN | 13 | 3 | — | WRF_FRE_TARGET_STOCK |
|  | `NF_FLAG` | Indicator: Material Contains NF Metals | CHAR | 1 | 0 | — | /NFM/NFMAT |
|  | `/CWM/UMLMC` | Stock in transfer (plant to plant) | QUAN | 13 | 3 | — | UMLME |
|  | `/CWM/TRAME` | Stock in Transit | QUAN | 13 | 3 | — | TRAME |
|  | `/CWM/BWESB` | Valuated Goods Receipt Blocked Stock | QUAN | 13 | 3 | — | BWESB |
|  | `SCM_MATLOCID_GUID16` | Internal Key for Product | RAW | 16 | 0 | — | /SCMB/MDL_MATID |
|  | `SCM_MATLOCID_GUID22` | Internal Number (UID) for Location Product | CHAR | 22 | 0 | — | /SAPAPO/MATLOCID |
|  | `SCM_GRPRT` | Goods Receipt Processing Time | DEC | 11 | 0 | — | /SAPAPO/GRPRT |
|  | `SCM_GIPRT` | Goods Issue Processing Time | DEC | 11 | 0 | — | /SAPAPO/GIPRT |
|  | `SCM_SCOST` | Product-Dependent Storage Costs | DEC | 13 | 3 | — | /SAPAPO/SCOST |
|  | `SCM_RELDT` | Replenishment Lead Time in Calendar Days | DEC | 3 | 0 | — | /SAPAPO/RELDT |
|  | `SCM_RRP_TYPE` | PP Planning Procedure | CHAR | 1 | 0 | — | /SAPAPO/PPS_PLANNING_TYPE |
|  | `SCM_HEUR_ID` | PPC Heuristics | CHAR | 12 | 0 | — | /SAPAPO/PROD_HEUR_ID |
|  | `SCM_PACKAGE_ID` | Planning Package to Which Product Belongs | CHAR | 12 | 0 | — | /SAPAPO/PROD_HEUR_PACKID |
|  | `SCM_SSPEN` | Penalty Costs for Safety Stock Violation | DEC | 13 | 3 | — | /SAPAPO/SSPEN |
|  | `SCM_GET_ALERTS` | Alert Relevance of Product | CHAR | 1 | 0 | — | /SAPAPO/GET_ALERTS_FOR_PROD |
|  | `SCM_RES_NET_NAME` | Resource Network | CHAR | 40 | 0 | — | /SAPAPO/RESNET_NETNAME |
|  | `SCM_CONHAP` | Handling Capacity Consumption in Unit of Measure (Gds Rcpt) | QUAN | 13 | 3 | — | /SAPAPO/SNPCONHAP |
|  | `SCM_HUNIT` | Unit of Measure: Handling Capacity in Goods Receipt | UNIT | 3 | 0 | * | /SAPAPO/HUNIT |
|  | `SCM_CONHAP_OUT` | Handling Capacity Consumption in Unit of Measure (Gds Issue) | QUAN | 13 | 3 | — | /SAPAPO/SNPCONHAP_OUT |
|  | `SCM_HUNIT_OUT` | Unit of Measure: Handling Capacity in Goods Issue | UNIT | 3 | 0 | * | /SAPAPO/HUNIT_OUT |
|  | `SCM_SHELF_LIFE_LOC` | Use Location-Dependent Shelf Life of Product when Planning | CHAR | 1 | 0 | — | /SAPAPO/SHELF_LIFE_LOC_FLAG |
|  | `SCM_SHELF_LIFE_DUR` | Location-Dependent Shelf Life | DEC | 11 | 0 | — | /SAPAPO/SHELF_LIFE_DUR_L |
|  | `SCM_MATURITY_DUR` | Location-Dependent Maturation Time | DEC | 11 | 0 | — | /SAPAPO/MATURITY_DUR_L |
|  | `SCM_SHLF_LFE_REQ_MIN` | Minimum Shelf Life Required: Location-Dependent | DEC | 11 | 0 | — | /SAPAPO/SHELF_LIFE_REQ_MIN_L |
|  | `SCM_SHLF_LFE_REQ_MAX` | Maximum Shelf Life Required: Location-Dependent | DEC | 11 | 0 | — | /SAPAPO/SHELF_LIFE_REQ_MAX_L |
|  | `SCM_LSUOM` | Unit of Measure of Lot Size | UNIT | 3 | 0 | T006 | /SAPAPO/LSUOM |
|  | `SCM_REORD_DUR` | Reorder Days' Supply (in Workdays) | DEC | 11 | 0 | — | /SAPAPO/REORD_DUR |
|  | `SCM_TARGET_DUR` | Target Days' Supply in Workdays | DEC | 11 | 0 | — | /SAPAPO/TARGET_DUR |
|  | `SCM_TSTRID` | Planning Calendar for Periodic Lot Sizing Procedure | CHAR | 10 | 0 | * | /SAPAPO/LOT_TSTRID |
|  | `SCM_STRA1` | Requirement Strategy | CHAR | 2 | 0 | — | /SAPAPO/STRA1 |
|  | `SCM_PEG_PAST_ALERT` | Alert threshold for delayed receipts | DEC | 11 | 0 | — | /SAPAPO/DM_PEGGING_PAST_ALERT |
|  | `SCM_PEG_FUTURE_ALERT` | Alert threshold for early receipts | DEC | 11 | 0 | — | /SAPAPO/DM_PEGGING_FUTUR_ALERT |
|  | `SCM_PEG_STRATEGY` | Pegging strategy for dynamic pegging | NUMC | 2 | 0 | — | /SAPAPO/PEG_STRATEGY |
|  | `SCM_PEG_WO_ALERT_FST` | Avoid Alerts in Pegging | CHAR | 1 | 0 | — | /SAPAPO/PEG_WO_ALERT_FIRST |
|  | `SCM_FIXPEG_PROD_SET` | Retain Fixed Pegging for Product on Document Change | CHAR | 1 | 0 | — | /SAPAPO/DM_FIXPEG_PROD_SETTING |
|  | `SCM_WHATBOM` | Plan Explosion | CHAR | 1 | 0 | — | /SAPAPO/WHATBOM |
|  | `SCM_RRP_SEL_GROUP` | Planning Group | CHAR | 2 | 0 | — | /SAPAPO/RRP_SEL_GROUP |
|  | `SCM_INTSRC_PROF` | Profile for Interactive Sourcing | CHAR | 10 | 0 | — | /SAPAPO/CDPS_INTSRC_PROF |
|  | `SCM_PRIO` | Priority of Product | INT1 | 3 | 0 | — | /SAPAPO/PRIO |
|  | `SCM_MIN_PASS_AMOUNT` | Minimum Passing Amount for Continuous I/O Pegging | QUAN | 15 | 3 | — | /SAPAPO/MIN_PASS_AMOUNT |
|  | `SCM_PROFID` | Conversion Rule | CHAR | 12 | 0 | — | /SAPAPO/PROF_EXEC_CHECK_P |
|  | `SCM_GES_MNG_USE` | Use/Consume Entire Quantity of a Receipt Element | CHAR | 1 | 0 | — | /SAPAPO/GES_MNG_USE |
|  | `SCM_GES_BST_USE` | Use/Consume Entire Quantity of a Stock Element | CHAR | 1 | 0 | — | /SAPAPO/GES_BST_USE |
|  | `ESPPFLG` | Usage in Extended Service Parts Planning | CHAR | 1 | 0 | — | ESPPFLG |
|  | `SCM_THRUPUT_TIME` | Throughput Time | DEC | 11 | 0 | — | /SAPAPO/THRUPUT_TIME |
|  | `SCM_TPOP` | Third-Party Order Processing | CHAR | 2 | 0 | — | /SAPAPO/TPOP |
|  | `SCM_SAFTY_V` | Safety Stock for Virtual Child Location | QUAN | 13 | 3 | — | SAFTYV |
|  | `SCM_PPSAFTYSTK` | Safety Stock at Parent Location | QUAN | 13 | 3 | — | PPSAFTYSTK |
|  | `SCM_PPSAFTYSTK_V` | Safety Stock of Parent Location Virtual Child Location | QUAN | 13 | 3 | — | PPSAFTYSTKV |
|  | `SCM_REPSAFTY` | Repair Safety Stock | QUAN | 13 | 3 | — | REPSAFTY |
|  | `SCM_REPSAFTY_V` | Repair Safety Stock for Virtual Child Location | QUAN | 13 | 3 | — | REPSAFTYV |
|  | `SCM_REORD_V` | Reorder Point for Virtual Child Location | QUAN | 13 | 3 | — | REORD_V |
|  | `SCM_MAXSTOCK_V` | Maximum Stock Level for Virtual Child Locations | QUAN | 13 | 3 | — | MAXSTOCK_V |
|  | `SCM_SCOST_PRCNT` | Cost Factor for Stockholding Costs | DEC | 3 | 2 | — | /SAPAPO/PERCENT_SCOST |
|  | `SCM_PROC_COST` | Procurement Costs for Product | DEC | 13 | 3 | — | /SAPAPO/PROC_COST |
|  | `SCM_NDCOSTWE` | Goods Receiving Costs | DEC | 13 | 3 | — | NDCOSTWE |
|  | `SCM_NDCOSTWA` | Goods Issue Costs | DEC | 13 | 3 | — | NDCOSTWA |
|  | `SCM_CONINP` | Consumption of Storage Capacity per Unit of Material | QUAN | 13 | 3 | — | /SAPAPO/SNPCONINP |
|  | `CONF_GMSYNC` | Synchronous Posting of Goods Issue | CHAR | 1 | 0 | — | /SAPAPO/PPC_GMSYNC |
|  | `SCM_IUNIT` | Unit of Measurement of Size | UNIT | 3 | 0 | * | /SAPAPO/UNIT |
|  | `SCM_SFT_LOCK` | Indicator for Safety Stock Override | CHAR | 1 | 0 | — | /SAPAPO/SFT_OVRRIDE |
|  | `DUMMY_PLNT_INCL_EEW_PS` | MD product plant extensible field element | CHAR | 1 | 0 | — | PLNT_INCL_EEW |
|  | `/SAPMP/TOLPRPL` | Percentage Tolerance Plus | DEC | 3 | 1 | — | /SAPMP/TOLPRPL |
|  | `/SAPMP/TOLPRMI` | Percentage Tolerance Minus | DEC | 3 | 1 | — | /SAPMP/TOLPRMI |
|  | `/STTPEC/SERVALID` | Serialization Valid From | DATS | 8 | 0 | — | /STTPEC/E_SERVALID |
|  | `/VSO/R_PKGRP` | Packing Group of the Material (VSO) | CHAR | 18 | 0 | /VSO/M_PKG | /VSO/M_PKGRP |
|  | `/VSO/R_LANE_NUM` | Line within the Automatic Picking Zone (VSO) | CHAR | 3 | 0 | — | /VSO/M_LANE_NUM |
|  | `/VSO/R_PAL_VEND` | Material No. of the Packaging Material of the Vendor (VSO) | CHAR | 40 | 0 | * | /VSO/R_MATNR_PAL_VEND |
|  | `/VSO/R_FORK_DIR` | Pick Packaging Materials only Lengthwise (VSO) | CHAR | 1 | 0 | — | /VSO/M_FORK_DIR |
|  | `IUID_RELEVANT` | IUID-Relevant | CHAR | 1 | 0 | — | IUID_RELEVANT |
|  | `IUID_TYPE` | Structure Type of UII | CHAR | 10 | 0 | TIUID_TYPE | IUID_TYPE |
|  | `UID_IEA` | External Allocation of UII | CHAR | 1 | 0 | — | UID_IEA |
|  | `DPCBT` | Single-Unit Batch Def. Value | CHAR | 1 | 0 | — | MILL_DPCBT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR`, `NFMAT`, `STDPD`, `VRBMT`, `UCMAT` |
| `T006` | `AUSME`, `LZEIH`, `FRTME`, `SCM_LSUOM` |
| `T001L` | `LGPRO`, `LGFSB` |
| `T001W` | `WERKS`, `VRBWK` |
| `T439G` | `MRPPP`, `LFRHY` |
| `T460A` | `SOBSL`, `SOBSK` |
| `/VSO/M_PKG` | `/VSO/R_PKGRP` |
| `MDIP` | `DISPR` |
| `OIB01` | `UMRSL` |
| `OIB06` | `UOMGR` |
| `PPC_PROFILE` | `PROFIL` |
| `PVBE` | `VSPVB` |
| `RDPR` | `RDPRF` |
| `SGT_COVS_T` | `SGT_COVS` |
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
| `T438V` | `SHPRO` |
| `T439A` | `DISLS` |
| `T439L` | `LAGPR` |
| `T439P` | `AUFTL` |
| `T461P` | `STRGR` |
| `T46AC` | `MDACH` |
| `T604F` | `STEUC` |
| `T609G` | `GPNUM` |
| `T610C` | `CASNR` |
| `T618G` | `MOGRU` |
| `T618M` | `MOWNR` |
| `T778O` | `OTYPE` |
| `T778P` | `PLVAR` |
| `TCA01` | `PLNTY` |
| `TCO43` | `SFCPF` |
| `TCO48` | `OCMPF` |
| `TCSCP_COMP_LVL` | `COMPL` |
| `TCSCP_CONV_TYPE` | `CONVT` |
| `TIUID_TYPE` | `IUID_TYPE` |
| `TKV01` | `AWSLS` |
| `TLGR` | `LADGR` |
| `TLOG` | `LOGGR` |
| `TMABC` | `MAABC` |
| `TMBW1` | `BWSCL` |
| `TMFG` | `MFRGR` |
| `TMFPF` | `FPRFM` |
| `TMQ2` | `USEQU` |
| `TMVF` | `MTVFP` |
| `TQ01B` | `QMATA` |
| `TQ02` | `QSSYS` |
| `TQ05` | `QZGTP` |
| `TQ08` | `SSQSS` |
| `TVFM` | `MTVER` |
| `TWMEG` | `MEGRU` |
| `TWSG` | `SERVG` |
| `WRFT_CONS_PROCG` | `CONS_PROCG` |
| `WRF_REF_RFS` | `REF_SCHEMA` |
