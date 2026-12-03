# LTAP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table LTAP.

- **字段总数**: 172
- **主键字段**: 4
- **所属模块**: WM 仓库管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 |
| 3 | `TANUM` | Transfer Order Number | NUMC | 10 |
| 4 | `TAPOS` | Transfer order item | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
| 🔑 | `TANUM` | Transfer Order Number | NUMC | 10 | 0 | — | TANUM |
| 🔑 | `TAPOS` | Transfer order item | NUMC | 4 | 0 | — | TAPOS |
|  | `TBPOS` | Transfer Requirement Item | NUMC | 4 | 0 | — | TBPOS |
|  | `POSNR` | Item number of the SD document | NUMC | 6 | 0 | — | POSNR |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `CHARG` | Batch Number | CHAR | 10 | 0 | — | CHARG_D |
|  | `BESTQ` | Stock Category in the Warehouse Management System | CHAR | 1 | 0 | — | BESTQ |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | T148 | SOBKZ |
|  | `SONUM` | Special Stock Number | CHAR | 16 | 0 | — | LVS_SONUM |
|  | `STOFF` | Hazardous material number | CHAR | 40 | 0 | — | STOFF |
|  | `MEINS` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `ALTME` | Alternative Unit of Measure for Stockkeeping Unit | UNIT | 3 | 0 | T006 | LRMEI |
|  | `UMREZ` | Numerator for Conversion to Base Units of Measure | DEC | 5 | 0 | — | UMREZ |
|  | `UMREN` | Denominator for conversion to base units of measure | DEC | 5 | 0 | — | UMREN |
|  | `LETYP` | Storage Unit Type | CHAR | 3 | 0 | T307 | LVS_LETYP |
|  | `KZFEH` | Indicator: pre-allocated stock | CHAR | 1 | 0 | — | LTAP_KZFEH |
|  | `LANUM` | Sequence number | NUMC | 3 | 0 | — | T310_LANUM |
|  | `KZQUI` | Indicator: confirmation required | CHAR | 1 | 0 | — | LTAP_KZQUI |
|  | `KZNKO` | Indicator: Execute Zero Stock Check | CHAR | 1 | 0 | — | LVS_KZNKO |
|  | `NULKO` | Status of zero stock check in transfer order item | NUMC | 1 | 0 | — | LTAP_NULKO |
|  | `KZINV` | Inventory indicators | CHAR | 2 | 0 | — | LTAP_KZINV |
|  | `IVNUM` | Number of system inventory record | CHAR | 10 | 0 | — | LVS_IVNUM |
|  | `PQUIT` | Indicator: confirmation complete | CHAR | 1 | 0 | — | LTAP_PQUIT |
|  | `QDATU` | Date of confirmation | DATS | 8 | 0 | — | LTAP_QDATU |
|  | `QZEIT` | Time of confirmation | TIMS | 6 | 0 | — | LTAP_QZEIT |
|  | `QNAME` | User name | CHAR | 12 | 0 | — | LTAP_QNAME |
|  | `BRGEW` | Gross weight of transfer order item | DEC | 11 | 3 | — | LTAP_BRGEW |
|  | `GEWEI` | Weight Unit | UNIT | 3 | 0 | — | GEWEI |
|  | `MBPOS` | Item in Material Document | NUMC | 4 | 0 | — | MBLPO |
|  | `WEMPF` | Goods Recipient | CHAR | 12 | 0 | — | WEMPF |
|  | `ABLAD` | Unloading Point | CHAR | 25 | 0 | — | ABLAD |
|  | `WDATU` | Date of Goods Receipt | DATS | 8 | 0 | — | LVS_WDATU |
|  | `WENUM` | Goods Receipt Number | CHAR | 10 | 0 | — | LVS_WENUM |
|  | `WEPOS` | Goods receipt item | NUMC | 4 | 0 | — | LVS_WEPOS |
|  | `ZEUGN` | Certificate Number | CHAR | 10 | 0 | — | LVS_ZEUGN |
|  | `LDEST` | Name of printer | CHAR | 4 | 0 | TSP03 | LVS_LDEST |
|  | `VORGA` | Transfer procedure | CHAR | 2 | 0 | — | LTAP_VORGA |
|  | `VLTYP` | Source Storage Type | CHAR | 3 | 0 | T301 | LTAP_VLTYP |
|  | `VLBER` | Source storage section | CHAR | 3 | 0 | T302 | LTAP_VLBER |
|  | `VLPLA` | Source Storage Bin | CHAR | 10 | 0 | — | LTAP_VLPLA |
|  | `VKDYN` | Indicator: dynamic storage bin | CHAR | 1 | 0 | — | LVS_KZDYN |
|  | `VPPOS` | Position in source storage bin | CHAR | 2 | 0 | — | LTAP_VPPOS |
|  | `VANZL` | Number of storage units to be transferred from bulk storage | DEC | 9 | 3 | — | LTAP_VANZL |
|  | `VANBR` | Indicator: partial pallet quantity exists | CHAR | 1 | 0 | — | LTAP_VANBR |
|  | `VSOLM` | Source target quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_VSOLM |
|  | `VISTM` | Source actual quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_VISTM |
|  | `VDIFM` | Difference in source storage bin in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_VDIFM |
|  | `VSOLA` | Source target quantity in alternate unit | QUAN | 13 | 3 | — | LTAP_VSOLA |
|  | `VISTA` | Source actual quantity in alternative unit of measure | QUAN | 13 | 3 | — | LTAP_VISTA |
|  | `VDIFA` | Difference in source storage bin in alternative unit | QUAN | 13 | 3 | — | LTAP_VDIFA |
|  | `VLQNR` | Quant | NUMC | 10 | 0 | — | LVS_LQNUM |
|  | `VAPPC` | Ind.: Pass on source item to APPC interface | CHAR | 1 | 0 | — | LTAP_VAPPC |
|  | `NLTYP` | Destination Storage Type | CHAR | 3 | 0 | T301 | LTAP_NLTYP |
|  | `NLBER` | Destination storage section | CHAR | 3 | 0 | T302 | LTAP_NLBER |
|  | `NLPLA` | Destination Storage Bin | CHAR | 10 | 0 | — | LTAP_NLPLA |
|  | `NKDYN` | Indicator: dynamic storage bin | CHAR | 1 | 0 | — | LVS_KZDYN |
|  | `NPPOS` | Position in destination storage bin | CHAR | 2 | 0 | — | LTAP_NPPOS |
|  | `NANZL` | Number of storage units to be transferred to bulk storage | DEC | 9 | 3 | — | LTAP_NANZL |
|  | `NANBR` | Indicator: partial pallet quantity exists | CHAR | 1 | 0 | — | LTAP_NANBR |
|  | `NSOLM` | Destination target quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_NSOLM |
|  | `NISTM` | Destination actual quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_NISTM |
|  | `NDIFM` | Destination difference quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_NDIFM |
|  | `NSOLA` | Destination target quantity in alternative unit | QUAN | 13 | 3 | — | LTAP_NSOLA |
|  | `NISTA` | Actual destination quantity in alternative unit | QUAN | 13 | 3 | — | LTAP_NISTA |
|  | `NDIFA` | Destination difference qty. in alternative unit | QUAN | 13 | 3 | — | LTAP_NDIFA |
|  | `NLQNR` | Quant | NUMC | 10 | 0 | — | LVS_LQNUM |
|  | `NAPPC` | Indicator: pass on destination item to APPC interface | CHAR | 1 | 0 | — | LTAP_NAPPC |
|  | `RLTYP` | Return storage type | CHAR | 3 | 0 | T301 | LTAP_RLTYP |
|  | `RLBER` | Return storage area | CHAR | 3 | 0 | T302 | LTAP_RLBER |
|  | `RLPLA` | Return storage bin | CHAR | 10 | 0 | — | LTAP_RLPLA |
|  | `RPPOS` | Position in return storage bin | CHAR | 2 | 0 | — | LTAP_RPPOS |
|  | `RSOLM` | Return target quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_RSOLM |
|  | `RISTM` | Actual returned quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_RISTM |
|  | `RDIFM` | Return difference quantity in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_RDIFM |
|  | `RSOLA` | Return target quantity in alternative unit | QUAN | 13 | 3 | — | LTAP_RSOLA |
|  | `RISTA` | Actual return quantity in alternate unit of measure | QUAN | 13 | 3 | — | LTAP_RISTA |
|  | `RDIFA` | Return difference quantity in alternative unit | QUAN | 13 | 3 | — | LTAP_RDIFA |
|  | `RLQNR` | Quant | NUMC | 10 | 0 | — | LVS_LQNUM |
|  | `RAPPC` | Indicator: pass on return item to APPC interface | CHAR | 1 | 0 | — | LTAP_RAPPC |
|  | `DLTYP` | Difference storage type | CHAR | 3 | 0 | — | LTAP_DLTYP |
|  | `DLPLA` | Difference storage bin | CHAR | 10 | 0 | — | LTAP_DLPLA |
|  | `DLQNR` | Difference quant | NUMC | 10 | 0 | — | LTAP_DLQNR |
|  | `DMENG` | Quantity of difference posting in stockkeeping unit | QUAN | 13 | 3 | — | LTAP_DMENG |
|  | `DMENA` | Difference quantity in alternate unit of measure | QUAN | 13 | 3 | — | LTAP_DMENA |
|  | `KZDIF` | Difference indicator | CHAR | 1 | 0 | T336 | LVS_KZDIF |
|  | `MAKTX` | Material Description | CHAR | 40 | 0 | — | MAKTX |
|  | `DRUCK` | Indicator: transfer order item is printed | CHAR | 1 | 0 | — | LVS_DRUCK |
|  | `VLENR` | Source storage unit number | CHAR | 20 | 0 | LEIN | LTAP_VLENR |
|  | `NLENR` | Destination storage unit number | CHAR | 20 | 0 | LEIN | LTAP_NLENR |
|  | `DLENR` | Number of storage unit for difference quantities | CHAR | 20 | 0 | LEIN | LTAP_DLENR |
|  | `VLEST` | Status of source storage unit | CHAR | 1 | 0 | — | LTAP_VLEST |
|  | `NLEST` | Status of destination storage unit | CHAR | 1 | 0 | — | LTAP_NLEST |
|  | `LELAS` | Indicator: print storage unit contents | CHAR | 1 | 0 | — | LTAP_LELAS |
|  | `HOMVE` | Indicator: stock removal of a total, homogenous storage unit | CHAR | 1 | 0 | — | LTAP_HOMVE |
|  | `POSTY` | Type of transfer order item | CHAR | 1 | 0 | — | LTAP_POSTY |
|  | `ORPOS` | TO item from which current TO item was generated | NUMC | 4 | 0 | — | LTAP_ORPOS |
|  | `VSUMM` | Level of totals information SOURCE | CHAR | 1 | 0 | — | LTAP_VSUMM |
|  | `VBLCH` | Blocks with mixed batches SOURCE | CHAR | 1 | 0 | — | LTAP_VBLCH |
|  | `NSUMM` | Level of totals information DEST. | CHAR | 1 | 0 | — | LTAP_NSUMM |
|  | `NBLCH` | Blocks with mixed batches DEST | CHAR | 1 | 0 | — | LTAP_NBLCH |
|  | `RSPOS` | Item Number of Reservation / Dependent Requirements | NUMC | 4 | 0 | — | RSPOS |
|  | `VFDAT` | Shelf Life Expiration or Best-Before Date | DATS | 8 | 0 | — | VFDAT |
|  | `VKAPV` | Capacity usage of transferred material | DEC | 11 | 3 | — | LTAP_VKAPV |
|  | `VKAPA` | Capacity check for source storage type | CHAR | 1 | 0 | — | LTAP_VKAPA |
|  | `NKAPA` | Capacity check for destination storage type | CHAR | 1 | 0 | — | LTAP_NKAPA |
|  | `RKAPA` | Capacity check return storage type | CHAR | 1 | 0 | — | LTAP_RKAPA |
|  | `KZSUB` | Indicator: pass on TO item to subsystem | CHAR | 1 | 0 | — | LTAP_KZSUB |
|  | `QPLOS` | Inspection Lot Number | NUMC | 12 | 0 | — | QPLOS |
|  | `QPLOA` | Inspection Lot on Which the Usage Decision is Based | NUMC | 12 | 0 | — | QPLOA |
|  | `KZSTI` | Indicator: transfer of insp.sample | CHAR | 1 | 0 | — | LTAP_KZSTI |
|  | `RSART` | Record type | CHAR | 1 | 0 | — | RSART |
|  | `KZECH` | Indicator: Confirm Batch to PP | CHAR | 1 | 0 | — | LVS_KZECH |
|  | `KOBER` | Picking Area | CHAR | 3 | 0 | — | KOBER |
|  | `LGORT` | Storage location | CHAR | 4 | 0 | T001L | LGORT_D |
|  | `SOLPO` | Planned proc.time in transfer order item | QUAN | 13 | 3 | — | LTAP_SOLPO |
|  | `ZEIEI` | Time unit for performance data | UNIT | 3 | 0 | T006 | LVS_ZEIEI |
|  | `L2SKR` | Relevance for 2-step picking | CHAR | 1 | 0 | — | LVS_2SKREL |
|  | `VOLUM` | Volume | QUAN | 13 | 3 | — | VOLUM |
|  | `VOLEH` | Volume unit | UNIT | 3 | 0 | — | VOLEH |
|  | `KZBEF` | Indicator Inventory Management active | CHAR | 1 | 0 | — | LVS_KZBEF |
|  | `IMREL` | Trigger posting in Inventory Management | CHAR | 1 | 0 | — | LVS_IMREL |
|  | `NWIRM` | Transferred ingredient qty | QUAN | 13 | 3 | — | LTAP_NWIRM |
|  | `WIRME` | Active ingredient unit of measure | UNIT | 3 | 0 | T006 | LTAP_WIRME |
|  | `NPLEI` | Dest.stor.bin changeable during confirmation | CHAR | 1 | 0 | — | LVS_NPLEI |
|  | `KBNKZ` | Kanban Indicator | CHAR | 1 | 0 | — | KBNKZ |
|  | `STOAN` | Cancellation req. for TO item (currently only from Kanban) | CHAR | 1 | 0 | — | LVS_STOAN |
|  | `KGVNQ` | Indicator: Separate confirmation possible | CHAR | 1 | 0 | — | LVS_KGVNQ |
|  | `PVQUI` | Indicator: Material pick has been confirmed | CHAR | 1 | 0 | — | LTAP_PVQUI |
|  | `EDATU` | Date of Pick Confirmation (First Step) | DATS | 8 | 0 | — | LTAP_EDATU |
|  | `EZEIT` | Time of Pick Confirmation (First Step) | TIMS | 6 | 0 | — | LTAP_EZEIT |
|  | `ENAME` | User Name in Pick Confirmation (First Step) | CHAR | 12 | 0 | — | LTAP_ENAME |
|  | `KZFME` | ID: Leading unit of measure for completing a transaction | CHAR | 1 | 0 | — | KZFME |
|  | `QUSUB` | Confirmation ind.: Two-step confirmation for external system | CHAR | 1 | 0 | — | LTAP_QUSUB |
|  | `FHUTA` | Flag: Transfer order item is HU TO item | CHAR | 1 | 0 | — | LTAP_FHUTA |
|  | `VNEST` | Indicates whether the source storage unit is a nested HU | CHAR | 1 | 0 | — | VLEIN_NEST |
|  | `VHILM` | Packaging Materials | CHAR | 40 | 0 | — | VHILM |
|  | `VDUMM` | Indicator: Source SU is pseudo SU (only HUs) | CHAR | 1 | 0 | — | LTAP_VDUMM |
|  | `NDUMM` | Indicator: Destination SU is pseudo SU (only HUs) | CHAR | 1 | 0 | — | LTAP_NDUMM |
|  | `VSERI` | Indicator: Source SU is a HU with serial numbers | CHAR | 1 | 0 | — | LTAP_VSERI |
|  | `HUPIK` | Indicator: source HU suggested as pick HU at confirmation | CHAR | 1 | 0 | — | LTAP_HUPIK |
|  | `NXIDV` | External Handling Unit Identification | CHAR | 20 | 0 | — | EXIDV |
|  | `NOLIS` | Flag: Do not update whse controlling during TO creation | CHAR | 1 | 0 | — | LTAP_NOLIS |
|  | `NPIPO` | Flag: Do not transfer SU to pick point (for SU block stor.) | CHAR | 1 | 0 | — | LTAP_NPIPO |
|  | `PIPAR` | Assignment of TO item to handling unit is required | CHAR | 1 | 0 | — | LTAP_PIPAR |
|  | `PCKPF` | Packing Control | CHAR | 1 | 0 | — | PCKPF |
|  | `KZTRM` | TRM Interface Active | CHAR | 1 | 0 | — | LTAP_KZTRM |
|  | `PASSD` | Confirmation Data Transferred To Delivery | CHAR | 1 | 0 | — | LTAP_PASSD |
|  | `VBELN` | Delivery | CHAR | 10 | 0 | — | VBELN_VL |
|  | `KZXDK` | Cross dock interface | CHAR | 1 | 0 | — | LTAP_KZXDK |
|  | `KZVAS` | Value added service interface | CHAR | 1 | 0 | — | LTAP_KZVAS |
|  | `FROM_INSP_GUID` | Inspection GUID | RAW | 16 | 0 | — | MSR_INSP_GUID |
|  | `TO_INSP_GUID` | Inspection GUID | RAW | 16 | 0 | — | MSR_INSP_GUID |
|  | `DIFF_INSP_GUID` | Inspection GUID | RAW | 16 | 0 | — | MSR_INSP_GUID |
|  | `RETURN_INSP_GUID` | Inspection GUID | RAW | 16 | 0 | — | MSR_INSP_GUID |
|  | `/CWM/IND_CATCH` | Control Indicator for Entry of Parallel Quantity in TO | CHAR | 1 | 0 | — | /CWM/IND_CATCH |
|  | `/CWM/ACT_QTY` | Parallel Quantity of Transfer Order Item | QUAN | 13 | 3 | — | /CWM/ACT_QTY |
|  | `/CWM/ACT_UOM` | Unit of Measure of Parallel Quantity of Transfer Order Item | UNIT | 3 | 0 | T006 | /CWM/ACT_UOM |
|  | `/CWM/TGT_QTY` | Target Parallel Quantity of Transfer Order Item | QUAN | 13 | 3 | — | /CWM/TGT_QTY |
|  | `/CWM/TGT_UOM` | Unit of Measure for Target PQ for Transfer Order Item | UNIT | 3 | 0 | T006 | /CWM/TGT_UOM |
|  | `/CWM/HU_NEW_QTY` | New Parallel Quantity of HU Item | QUAN | 13 | 3 | — | /CWM/HU_NEW_QTY |
|  | `/CWM/HU_OLD_QTY` | Old Parallel Quantity of HU Item | QUAN | 13 | 3 | — | /CWM/HU_OLD_QTY |
|  | `/CWM/VEMEH` | Parallel Unit of Measure | UNIT | 3 | 0 | * | /CWM/VEMEH |
|  | `/CWM/XCWMAT` | Material Is Activated for CW | CHAR | 1 | 0 | — | /CWM/XCWMAT |
|  | `/CWM/MEINS` | Parallel Unit of Measure | UNIT | 3 | 0 | * | /CWM/MEINS |
|  | `/CWM/IND_DELUPD` | Indicator: Update Parallel Quantity in Delivery | CHAR | 1 | 0 | — | /CWM/IND_DELUPD |
|  | `DCNUM` | Cross-Docking Decision Number | NUMC | 14 | 0 | — | LXDCK_DCNUM |
|  | `ZRSTG` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `TOVAS` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `SGT_SCAT` | Stock Segment | CHAR | 40 | 0 | — | SGT_SCAT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `ALTME`, `ZEIEI`, `WIRME`, `/CWM/ACT_UOM`, `/CWM/TGT_UOM` |
| `LEIN` | `VLENR`, `NLENR`, `DLENR` |
| `T301` | `VLTYP`, `NLTYP`, `RLTYP` |
| `T302` | `VLBER`, `NLBER`, `RLBER` |
| `MARA` | `MATNR` |
| `T001L` | `LGORT` |
| `T001W` | `WERKS` |
| `T148` | `SOBKZ` |
| `T300` | `LGNUM` |
| `T307` | `LETYP` |
| `T336` | `KZDIF` |
| `TSP03` | `LDEST` |
