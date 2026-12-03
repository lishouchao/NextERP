# MARA — SAP ECC 表结构

- **字段总数**: 207
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | — | CHAR | 18 | 0 |
| `ERSDA` | Created On | ERSDA | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `LAEDA` | Date of Last Change | LAEDA | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `VPSTA` | Maintenance status of complete material | VPSTA | — | CHAR | 15 | 0 |
| `PSTAT` | Maintenance status | PSTAT_D | — | CHAR | 15 | 0 |
| `LVORM` | Flag Material for Deletion at Client Level | LVOMA | — | CHAR | 1 | 0 |
| `MTART` | Material Type | MTART | T134 | CHAR | 4 | 0 |
| `MBRSH` | Industry sector | MBRSH | T137 | CHAR | 1 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `BISMT` | Old material number | BISMT | — | CHAR | 18 | 0 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `BSTME` | Purchase Order Unit of Measure | BSTME | T006 | UNIT | 3 | 0 |
| `ZEINR` | Document number (without document management system) | DZEINR | — | CHAR | 22 | 0 |
| `ZEIAR` | Document type (without Document Management system) | DZEIAR | — | CHAR | 3 | 0 |
| `ZEIVR` | Document version (without Document Management system) | DZEIVR | — | CHAR | 2 | 0 |
| `ZEIFO` | Page format of document (without Document Management system) | DZEIFO | — | CHAR | 4 | 0 |
| `AESZN` | Document change number (without document management system) | AESZN | — | CHAR | 6 | 0 |
| `BLATT` | Page number of document (without Document Management system) | BLATT | — | CHAR | 3 | 0 |
| `BLANZ` | Number of sheets (without Document Management system) | BLANZ | — | NUMC | 3 | 0 |
| `FERTH` | Production/inspection memo | FERTH | — | CHAR | 18 | 0 |
| `FORMT` | Page Format of Production Memo | FORMT | — | CHAR | 4 | 0 |
| `GROES` | Size/dimensions | GROES | — | CHAR | 32 | 0 |
| `WRKST` | Basic Material | WRKST | TWSPR | CHAR | 48 | 0 |
| `NORMT` | Industry Standard Description (such as ANSI or ISO) | NORMT | — | CHAR | 18 | 0 |
| `LABOR` | Laboratory/design office | LABOR | T024L | CHAR | 3 | 0 |
| `EKWSL` | Purchasing Value Key | EKWSL | T405 | CHAR | 4 | 0 |
| `BRGEW` | Gross Weight | BRGEW | — | QUAN | 13 | 3 |
| `NTGEW` | Net Weight | NTGEW | — | QUAN | 13 | 3 |
| `GEWEI` | Weight Unit | GEWEI | T006 | UNIT | 3 | 0 |
| `VOLUM` | Volume | VOLUM | — | QUAN | 13 | 3 |
| `VOLEH` | Volume unit | VOLEH | T006 | UNIT | 3 | 0 |
| `BEHVO` | Container requirements | BEHVO | T144 | CHAR | 2 | 0 |
| `RAUBE` | Storage conditions | RAUBE | T142 | CHAR | 2 | 0 |
| `TEMPB` | Temperature conditions indicator | TEMPB | T143 | CHAR | 2 | 0 |
| `DISST` | Low-Level Code | DISST | — | CHAR | 3 | 0 |
| `TRAGR` | Transportation Group | TRAGR | TTGR | CHAR | 4 | 0 |
| `STOFF` | Hazardous material number | STOFF | MGEF | CHAR | 18 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `KUNNR` | Competitor | WETTB | V_KNA1WETT | CHAR | 10 | 0 |
| `EANNR` | European Article Number (EAN) - obsolete!!!!! | EANNR | — | CHAR | 13 | 0 |
| `WESCH` | Quantity: Number of GR/GI slips to be printed | WESCH | — | QUAN | 13 | 3 |
| `BWVOR` | Procurement rule | BWVOR | T6WP1 | CHAR | 1 | 0 |
| `BWSCL` | Source of Supply | BWSCL | TMBW1 | CHAR | 1 | 0 |
| `SAISO` | Season Category | SAISO | T6WSP | CHAR | 4 | 0 |
| `ETIAR` | Label type | ETIAR | T6WP3 | CHAR | 2 | 0 |
| `ETIFO` | Label form | ETIFO | T6WP4 | CHAR | 2 | 0 |
| `ENTAR` | Deactivated | DUMMYENTAR | — | CHAR | 1 | 0 |
| `EAN11` | International Article Number (EAN/UPC) | EAN11 | — | CHAR | 18 | 0 |
| `NUMTP` | Category of International Article Number (EAN) | NUMTP | TNTP | CHAR | 2 | 0 |
| `LAENG` | Length | LAENG | — | QUAN | 13 | 3 |
| `BREIT` | Width | BREIT | — | QUAN | 13 | 3 |
| `HOEHE` | Height | HOEHE | — | QUAN | 13 | 3 |
| `MEABM` | Unit of Dimension for Length/Width/Height | MEABM | T006 | UNIT | 3 | 0 |
| `PRDHA` | Product hierarchy | PRODH_D | T179 | CHAR | 18 | 0 |
| `AEKLK` | Stock Transfer Net Change Costing | CK_AEKLK | — | CHAR | 1 | 0 |
| `CADKZ` | CAD Indicator | CADKZ | — | CHAR | 1 | 0 |
| `QMPUR` | QM in Procurement is Active | QMPUR | — | CHAR | 1 | 0 |
| `ERGEW` | Allowed packaging weight | ERGEW | — | QUAN | 13 | 3 |
| `ERGEI` | Unit of weight (allowed packaging weight) | ERGEI | T006 | UNIT | 3 | 0 |
| `ERVOL` | Allowed packaging volume | ERVOL | — | QUAN | 13 | 3 |
| `ERVOE` | Volume unit (allowed packaging volume) | ERVOE | T006 | UNIT | 3 | 0 |
| `GEWTO` | Excess Weight Tolerance for Handling unit | GEWTO | — | DEC | 3 | 1 |
| `VOLTO` | Excess Volume Tolerance of the Handling Unit | VOLTO | — | DEC | 3 | 1 |
| `VABME` | Variable Purchase Order Unit Active | VABME | — | CHAR | 1 | 0 |
| `KZREV` | Revision Level Has Been Assigned to the Material | KZREV | — | CHAR | 1 | 0 |
| `KZKFG` | Configurable Material | KZKFG | — | CHAR | 1 | 0 |
| `XCHPF` | Batch management requirement indicator | XCHPF | — | CHAR | 1 | 0 |
| `VHART` | Packaging Material Type | VHIART | TVTY | CHAR | 4 | 0 |
| `FUELG` | Maximum level (by volume) | FUELG | — | DEC | 3 | 0 |
| `STFAK` | Stacking factor | STFAK | — | INT2 | 5 | 0 |
| `MAGRV` | Material Group: Packaging Materials | MAGRV | TVEGR | CHAR | 4 | 0 |
| `BEGRU` | Authorization Group | BEGRU | — | CHAR | 4 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `LIQDT` | Deletion date | LIQDT | — | DATS | 8 | 0 |
| `SAISJ` | Season Year | SAISJ | — | CHAR | 4 | 0 |
| `PLGTP` | Price Band Category | PLGTP | TWPT | CHAR | 2 | 0 |
| `MLGUT` | Empties Bill of Material | W_MITLEERG | — | CHAR | 1 | 0 |
| `EXTWG` | External Material Group | EXTWG | TWEW | CHAR | 18 | 0 |
| `SATNR` | Cross-Plant Configurable Material | SATNR | MARA | CHAR | 18 | 0 |
| `ATTYP` | Material Category | ATTYP | — | CHAR | 2 | 0 |
| `KZKUP` | Indicator: Material can be co-product | KZKUPMAT | — | CHAR | 1 | 0 |
| `KZNFM` | Indicator: The material has a follow-up material | KZNFM | — | CHAR | 1 | 0 |
| `PMATA` | Pricing Reference Material | PMATN | MARA | CHAR | 18 | 0 |
| `MSTAE` | Cross-Plant Material Status | MSTAE | T141 | CHAR | 2 | 0 |
| `MSTAV` | Cross-distribution-chain material status | MSTAV | TVMS | CHAR | 2 | 0 |
| `MSTDE` | Date from which the cross-plant material status is valid | MSTDE | — | DATS | 8 | 0 |
| `MSTDV` | Date from which the X-distr.-chain material status is valid | MSTDV | — | DATS | 8 | 0 |
| `TAKLV` | Tax classification of the material | TAKLV | TSKM | CHAR | 1 | 0 |
| `RBNRM` | Catalog Profile | RBNR | T352B | CHAR | 9 | 0 |
| `MHDRZ` | Minimum Remaining Shelf Life | MHDRZ | — | DEC | 4 | 0 |
| `MHDHB` | Total shelf life | MHDHB | — | DEC | 4 | 0 |
| `MHDLP` | Storage percentage | MHDLP | — | DEC | 3 | 0 |
| `INHME` | Content unit | INHME | T006 | UNIT | 3 | 0 |
| `INHAL` | Net contents | INHAL | — | QUAN | 13 | 3 |
| `VPREH` | Comparison price unit | VPREH | — | DEC | 5 | 0 |
| `ETIAG` | IS-R Labeling: material grouping (deactivated in 4.0) | ETIAG | TWEA | CHAR | 18 | 0 |
| `INHBR` | Gross contents | INHBR | — | QUAN | 13 | 3 |
| `CMETH` | Quantity Conversion Method | OIB_CMETH | — | CHAR | 1 | 0 |
| `CUOBF` | Internal object number | CUOBM | — | NUMC | 18 | 0 |
| `KZUMW` | Environmentally Relevant | KZUMW | — | CHAR | 1 | 0 |
| `KOSCH` | Product allocation determination procedure | KOSCH | T190S | CHAR | 18 | 0 |
| `SPROF` | Pricing profile for variants | SPROF | — | CHAR | 1 | 0 |
| `NRFHG` | Material qualifies for discount in kind | NRFHG | — | CHAR | 1 | 0 |
| `MFRPN` | Manufacturer Part Number | MFRPN | — | CHAR | 40 | 0 |
| `MFRNR` | Number of a Manufacturer | MFRNR | LFA1 | CHAR | 10 | 0 |
| `BMATN` | Number of firm's own (internal) inventory-managed material | MPMAT | MARA | CHAR | 18 | 0 |
| `MPROF` | Manufacturer Part Profile | MPROF | TMPPF | CHAR | 4 | 0 |
| `KZWSM` | Units of measure usage | KZWSO | — | CHAR | 1 | 0 |
| `SAITY` | Rollout in a Season | SAITY | T6WSA | CHAR | 2 | 0 |
| `PROFL` | Dangerous Goods Indicator Profile | ADGE_PROFL | TDG41 | CHAR | 3 | 0 |
| `IHIVI` | Indicator: Highly Viscous | ADGE_IHIVI | — | CHAR | 1 | 0 |
| `ILOOS` | Indicator: In Bulk/Liquid | ADGE_ILOOS | — | CHAR | 1 | 0 |
| `SERLV` | Level of Explicitness for Serial Number | SERLV | — | CHAR | 1 | 0 |
| `KZGVH` | Packaging Material is Closed Packaging | KZGVH | — | CHAR | 1 | 0 |
| `XGCHP` | Indicator: Approved batch record required | XGCHP | — | CHAR | 1 | 0 |
| `KZEFF` | Assign effectivity parameter values/ override change numbers | CC_MTEFF | — | CHAR | 1 | 0 |
| `COMPL` | Material completion level | CSCP_COMP_LVL | TCSCP_COMP_LVL | NUMC | 2 | 0 |
| `IPRKZ` | Period Indicator for Shelf Life Expiration Date | DATTP | — | CHAR | 1 | 0 |
| `RDMHD` | Rounding rule for calculation of SLED | RDMHD | — | CHAR | 1 | 0 |
| `PRZUS` | Indicator: Product composition printed on packaging | PRZUS | — | CHAR | 1 | 0 |
| `MTPOS_MARA` | General item category group | MTPOS_MARA | TPTM | CHAR | 4 | 0 |
| `BFLME` | Generic Material with Logistical Variants | BFLME | — | CHAR | 1 | 0 |
| `MATFI` | Material Is Locked | MATFI | — | CHAR | 1 | 0 |
| `CMREL` | Relevant for Configuration Management | DE_CM_RELEVANCE_FLAG | — | CHAR | 1 | 0 |
| `BBTYP` | Assortment List Type | BBTYP | — | CHAR | 1 | 0 |
| `SLED_BBD` | Expiration Date | SLED_BBD | — | CHAR | 1 | 0 |
| `GTIN_VARIANT` | Global Trade Item Number Variant | GTIN_VARIANT | — | CHAR | 2 | 0 |
| `GENNR` | Material Number of the Generic Material in Prepack Materials | WSTR_SATNR_PP | MARA | CHAR | 18 | 0 |
| `RMATP` | Reference material for materials packed in same way | PL_RMATP | MARA | CHAR | 18 | 0 |
| `GDS_RELEVANT` | Indicator: Global Data Synchronization-Relevant | GDS_RELEVANT | — | CHAR | 1 | 0 |
| `WEORA` | Acceptance At Origin | WEORA | — | CHAR | 1 | 0 |
| `HUTYP_DFLT` | Standard HU Type | CIFHUTYPDF | THUTYP | CHAR | 4 | 0 |
| `PILFERABLE` | Pilferable | CIFPILFRBL | — | CHAR | 1 | 0 |
| `WHSTC` | Warehouse Storage Condition | CIFWHSTC | TWHSTC | CHAR | 2 | 0 |
| `WHMATGR` | Warehouse Material Group | CIFWHMATGR | TWHMATGR | CHAR | 4 | 0 |
| `HNDLCODE` | Handling Indicator | CIFHDLCODE | THNDLCD | CHAR | 4 | 0 |
| `HAZMAT` | Relevant for Hazardous Substances | CIFHAZMAT | — | CHAR | 1 | 0 |
| `HUTYP` | Handling Unit Type | CIFHUTYP | THUTYP | CHAR | 4 | 0 |
| `TARE_VAR` | Variable Tare Weight | CIFTAREVAR | — | CHAR | 1 | 0 |
| `MAXC` | Maximum Allowed Capacity of Packaging Material | CIFMAXC | — | DEC | 15 | 3 |
| `MAXC_TOL` | Overcapacity Tolerance of the Handling Unit | CIFMAXCTOL | — | DEC | 3 | 1 |
| `MAXL` | Maximum Packing Length of Packaging Material | CIFMAXL | — | QUAN | 15 | 3 |
| `MAXB` | Maximum Packing Width of Packaging Material | CIFMAXB | — | QUAN | 15 | 3 |
| `MAXH` | Maximum Packing Height of Packaging Material | CIFMAXH | — | QUAN | 15 | 3 |
| `MAXDIM_UOM` | Unit of Measure for Maximum Packing Length/Width/Height | CIFMAXDUOM | T006 | UNIT | 3 | 0 |
| `HERKL` | Country of origin of the material | HERKL | T005 | CHAR | 3 | 0 |
| `MFRGR` | Material freight group | MFRGR | TMFG | CHAR | 8 | 0 |
| `QQTIME` | Quarantine Period | CIFQQTIME | — | QUAN | 3 | 0 |
| `QQTIMEUOM` | Time Unit for Quarantine Period | CIFQQTIMEUOM | T006 | UNIT | 3 | 0 |
| `QGRP` | Quality Inspection Group | CIFQGRP | TQGRP | CHAR | 4 | 0 |
| `SERIAL` | Serial Number Profile | CIFSERIAL | TSERIAL | CHAR | 4 | 0 |
| `PS_SMARTFORM` | Form Name | CIFPSSFNAME | STXFADM | CHAR | 30 | 0 |
| `LOGUNIT` | EWM CW: Logistics Unit of Measure | CIFLOGUNIT | MARM | UNIT | 3 | 0 |
| `CWQREL` | EWM CW: Material Is a Catch Weight Material | CIFCWQREL | — | CHAR | 1 | 0 |
| `CWQPROC` | EWM CW: Catch Weight Profile for Entering CW Quantity | CIFCWQPROC | TCWQPROC | CHAR | 2 | 0 |
| `CWQTOLGR` | EWM-CW: Catch Weight Tolerance Group for EWM | CIFCWQTOLGR | TCWQTOLGR | CHAR | 9 | 0 |
| `ADPROF` | Adjustment Profile | CIFADPROF | TAPROF | CHAR | 3 | 0 |
| `IPMIPPRODUCT` | ID for an Intellectual Property (CRM Product) | CRM_PRODUCT_ID_IP | — | CHAR | 40 | 0 |
| `ALLOW_PMAT_IGNO` | Variant Price Allowed (for Material Master) | WPM_ALLOW_PMAT_IGNO_MAT | — | CHAR | 1 | 0 |
| `MEDIUM` | Medium | MEDIU | T372M | CHAR | 6 | 0 |
| `COMMODITY` | Physical Commodity | TBA_STOEFFCHEN | TBAC_PHYSCOMM | CHAR | 18 | 0 |
| `ANIMAL_ORIGIN` | Indicator: Contains Non-Textile Parts of Animal Origin | WRF_ANIMAL_ORIGIN_FLAG | — | CHAR | 1 | 0 |
| `TEXTILE_COMP_IND` | Indicator: New Textile Composition Function | WRF_TEXTL_COMP_IND | — | CHAR | 1 | 0 |
| `ANP` | ANP Code | J_1BANP | J_1BTANP | NUMC | 9 | 0 |
| `PACKCODE` | Packaging Code | CBUNE_PACODE | CCUNC121 | CHAR | 10 | 0 |
| `DG_PACK_STATUS` | Dangerous Goods Packaging Status | ADGE_DG_PACK_STATUS | TDG101 | CHAR | 10 | 0 |
| `MCOND` | Material Condition Management | DFPS_MCOND | — | CHAR | 1 | 0 |
| `RETDELC` | Return Code | DFPS_RETDELC | — | CHAR | 1 | 0 |
| `LOGLEV_RETO` | Return to Logistics Level | DFPS_LOGLEV_RETO | — | CHAR | 1 | 0 |
| `NSNID` | NATO Stock Number | DFPS_NSNID | — | CHAR | 9 | 0 |
| `ADSPC_SPC` | Spare Part Class Code | ADSPC_SPC | — | NUMC | 1 | 0 |
| `IMATN` | FFF class | IMATN | — | CHAR | 18 | 0 |
| `PICNUM` | Supersession chain number | PIC_PICNUM_SUS | — | CHAR | 18 | 0 |
| `BSTAT` | Creation Status - Seasonal Procurement | WRFBSTAT | WRFMATBSTAT | CHAR | 2 | 0 |
| `COLOR_ATINN` | Internal Charactieristic Number for Color Characteristics | WRF_COLOR_ATINN | — | NUMC | 10 | 0 |
| `SIZE1_ATINN` | Internal Char. Number for Characteristics for Main Sizes | WRF_SIZE1_ATINN | — | NUMC | 10 | 0 |
| `SIZE2_ATINN` | Internal Char. Number for Characteristics for Second Sizes | WRF_SIZE2_ATINN | — | NUMC | 10 | 0 |
| `COLOR` | Characteristic Value for Colors of Variants | WRF_COLOR | — | CHAR | 18 | 0 |
| `SIZE1` | Characteristic Value for Main Sizes of Variants | WRF_SIZE1 | — | CHAR | 18 | 0 |
| `SIZE2` | Characteristic Value for Second Size for Variants | WRF_SIZE2 | — | CHAR | 18 | 0 |
| `FREE_CHAR` | Characteristic Value for Evaluation Purposes | WRF_FREE_CHAR | — | CHAR | 18 | 0 |
| `CARE_CODE` | Care Codes (such as Washing Code, Ironing Code, etc.) | WRF_CARE_CODE | — | CHAR | 16 | 0 |
| `BRAND_ID` | Brand | WRF_BRAND_ID | WRF_BRANDS | CHAR | 4 | 0 |
| `FIBER_CODE1` | Fiber Code for Textiles (Component 1) | WRF_FIBER_CODE_1 | WRF_FIBER_CODES | CHAR | 3 | 0 |
| `FIBER_PART1` | Percentage Share of Fiber (Component 1) | WRF_FIBER_PART_1 | — | NUMC | 3 | 0 |
| `FIBER_CODE2` | Fiber Code for Textiles (Component 2) | WRF_FIBER_CODE_2 | WRF_FIBER_CODES | CHAR | 3 | 0 |
| `FIBER_PART2` | Percentage Share of Fiber (Component 2) | WRF_FIBER_PART_2 | — | NUMC | 3 | 0 |
| `FIBER_CODE3` | Fiber Code for Textiles (Component 3) | WRF_FIBER_CODE_3 | WRF_FIBER_CODES | CHAR | 3 | 0 |
| `FIBER_PART3` | Percentage Share of Fiber (Component 3) | WRF_FIBER_PART_3 | — | NUMC | 3 | 0 |
| `FIBER_CODE4` | Fiber Code for Textiles (Component 4) | WRF_FIBER_CODE_4 | WRF_FIBER_CODES | CHAR | 3 | 0 |
| `FIBER_PART4` | Percentage Share of Fiber (Component 4) | WRF_FIBER_PART_4 | — | NUMC | 3 | 0 |
| `FIBER_CODE5` | Fiber Code for Textiles (Component 5) | WRF_FIBER_CODE_5 | WRF_FIBER_CODES | CHAR | 3 | 0 |
| `FIBER_PART5` | Percentage Share of Fiber (Component 5) | WRF_FIBER_PART_5 | — | NUMC | 3 | 0 |
| `FASHGRD` | Fashion Grade | FASHGRD | T6WFG | CHAR | 4 | 0 |
| `COBJID` | Object ID | HROBJID | — | NUMC | 8 | 0 |
| `COTYPE` | Object Type | OTYPE | — | CHAR | 2 | 0 |
| `OIGROUPNAM` | TD product group | OIG_PCG | TOIGAP | CHAR | 8 | 0 |
| `OITRIND` | Transfer sign for plant-to-plant transfers | OIH_TRIND | — | CHAR | 1 | 0 |
| `OIHMTXGR` | Material tax group | OIH_J1B_MTXGR | OIH2M_J1B | CHAR | 4 | 0 |
| `ZFDB_NDC` | SMX: FDB National Drug Code (NDC) Stored Raw | ZFDB_NDC | — | CHAR | 11 | 0 |
| `ZSMX_CMATN` | SMX: Clinical System MedID | ZSMX_CMATN | — | CHAR | 18 | 0 |
| `ZSMX_FMLKZ` | SMX: Formulary Indicator | ZSMX_FMLKZ | — | CHAR | 1 | 0 |
| `ZSMX_KNSKZ` | SMX: Preservative Free Indicator | ZSMX_KNSKZ | — | CHAR | 1 | 0 |
| `ZSMX_VRTKZ` | SMX: On Contract Indicator | ZSMX_VRTKZ | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `BSTME`, `GEWEI`, `VOLEH`, `MEABM`, `ERGEI` 等 10 个 |
| `MARA` | `SATNR`, `PMATA`, `BMATN`, `GENNR`, `RMATP` |
| `WRF_FIBER_CODES` | `FIBER_CODE1`, `FIBER_CODE2`, `FIBER_CODE3`, `FIBER_CODE4`, `FIBER_CODE5` |
| `THUTYP` | `HUTYP_DFLT`, `HUTYP` |
| `CCUNC121` | `PACKCODE` |
| `J_1BTANP` | `ANP` |
| `LFA1` | `MFRNR` |
| `MARM` | `LOGUNIT` |
| `MGEF` | `STOFF` |
| `OIH2M_J1B` | `OIHMTXGR` |
| `STXFADM` | `PS_SMARTFORM` |
| `T000` | `MANDT` |
| `T005` | `HERKL` |
| `T023` | `MATKL` |
| `T024L` | `LABOR` |
| `T134` | `MTART` |
| `T137` | `MBRSH` |
| `T141` | `MSTAE` |
| `T142` | `RAUBE` |
| `T143` | `TEMPB` |
| `T144` | `BEHVO` |
| `T179` | `PRDHA` |
| `T190S` | `KOSCH` |
| `T352B` | `RBNRM` |
| `T372M` | `MEDIUM` |
| `T405` | `EKWSL` |
| `T6WFG` | `FASHGRD` |
| `T6WP1` | `BWVOR` |
| `T6WP3` | `ETIAR` |
| `T6WP4` | `ETIFO` |
| `T6WSA` | `SAITY` |
| `T6WSP` | `SAISO` |
| `TAPROF` | `ADPROF` |
| `TBAC_PHYSCOMM` | `COMMODITY` |
| `TCSCP_COMP_LVL` | `COMPL` |
| `TCWQPROC` | `CWQPROC` |
| `TCWQTOLGR` | `CWQTOLGR` |
| `TDG101` | `DG_PACK_STATUS` |
| `TDG41` | `PROFL` |
| `THNDLCD` | `HNDLCODE` |
| `TMBW1` | `BWSCL` |
| `TMFG` | `MFRGR` |
| `TMPPF` | `MPROF` |
| `TNTP` | `NUMTP` |
| `TOIGAP` | `OIGROUPNAM` |
| `TPTM` | `MTPOS_MARA` |
| `TQGRP` | `QGRP` |
| `TSERIAL` | `SERIAL` |
| `TSKM` | `TAKLV` |
| `TSPA` | `SPART` |
| `TTGR` | `TRAGR` |
| `TVEGR` | `MAGRV` |
| `TVMS` | `MSTAV` |
| `TVTY` | `VHART` |
| `TWEA` | `ETIAG` |
| `TWEW` | `EXTWG` |
| `TWHMATGR` | `WHMATGR` |
| `TWHSTC` | `WHSTC` |
| `TWPT` | `PLGTP` |
| `TWSPR` | `WRKST` |
