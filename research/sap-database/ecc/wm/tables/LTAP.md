# LTAP — SAP ECC 表结构

- **字段总数**: 131
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `TANUM` | Transfer Order Number | TANUM | — | NUMC | 10 | 0 |
| `TAPOS` | Transfer order item | TAPOS | — | NUMC | 4 | 0 |
| `TBPOS` | Transfer Requirement Item | TBPOS | — | NUMC | 4 | 0 |
| `POSNR` | Item number of the SD document | POSNR | — | NUMC | 6 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `CHARG` | Batch Number | CHARG_D | — | CHAR | 10 | 0 |
| `BESTQ` | Stock Category in the Warehouse Management System | BESTQ | — | CHAR | 1 | 0 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | T148 | CHAR | 1 | 0 |
| `SONUM` | Special Stock Number | LVS_SONUM | — | CHAR | 16 | 0 |
| `STOFF` | Hazardous material number | STOFF | — | CHAR | 18 | 0 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `ALTME` | Alternative Unit of Measure for Stockkeeping Unit | LRMEI | T006 | UNIT | 3 | 0 |
| `UMREZ` | Numerator for Conversion to Base Units of Measure | UMREZ | — | DEC | 5 | 0 |
| `UMREN` | Denominator for conversion to base units of measure | UMREN | — | DEC | 5 | 0 |
| `LETYP` | Storage Unit Type | LVS_LETYP | T307 | CHAR | 3 | 0 |
| `KZFEH` | Indicator: pre-allocated stock | LTAP_KZFEH | — | CHAR | 1 | 0 |
| `LANUM` | Sequence number | T310_LANUM | — | NUMC | 3 | 0 |
| `KZQUI` | Indicator: confirmation required | LTAP_KZQUI | — | CHAR | 1 | 0 |
| `KZNKO` | Indicator: Execute Zero Stock Check | LVS_KZNKO | — | CHAR | 1 | 0 |
| `NULKO` | Status of zero stock check in transfer order item | LTAP_NULKO | — | NUMC | 1 | 0 |
| `KZINV` | Inventory indicators | LTAP_KZINV | — | CHAR | 2 | 0 |
| `IVNUM` | Number of system inventory record | LVS_IVNUM | — | CHAR | 10 | 0 |
| `PQUIT` | Indicator: confirmation complete | LTAP_PQUIT | — | CHAR | 1 | 0 |
| `QDATU` | Date of confirmation | LTAP_QDATU | — | DATS | 8 | 0 |
| `QZEIT` | Time of confirmation | LTAP_QZEIT | — | TIMS | 6 | 0 |
| `QNAME` | User name | LTAP_QNAME | — | CHAR | 12 | 0 |
| `BRGEW` | Gross weight of transfer order item | LTAP_BRGEW | — | DEC | 11 | 3 |
| `GEWEI` | Weight Unit | GEWEI | — | UNIT | 3 | 0 |
| `MBPOS` | Item in Material Document | MBLPO | — | NUMC | 4 | 0 |
| `WEMPF` | Goods Recipient/Ship-To Party | WEMPF | — | CHAR | 12 | 0 |
| `ABLAD` | Unloading Point | ABLAD | — | CHAR | 25 | 0 |
| `WDATU` | Date of Goods Receipt | LVS_WDATU | — | DATS | 8 | 0 |
| `WENUM` | Goods Receipt Number | LVS_WENUM | — | CHAR | 10 | 0 |
| `WEPOS` | Goods receipt item | LVS_WEPOS | — | NUMC | 4 | 0 |
| `ZEUGN` | Certificate Number | LVS_ZEUGN | — | CHAR | 10 | 0 |
| `LDEST` | Name of printer | LVS_LDEST | TSP03 | CHAR | 4 | 0 |
| `VORGA` | Transfer procedure | LTAP_VORGA | — | CHAR | 2 | 0 |
| `VLTYP` | Source Storage Type | LTAP_VLTYP | T301 | CHAR | 3 | 0 |
| `VLBER` | Source storage section | LTAP_VLBER | T302 | CHAR | 3 | 0 |
| `VLPLA` | Source Storage Bin | LTAP_VLPLA | — | CHAR | 10 | 0 |
| `VKDYN` | Indicator: dynamic storage bin | LVS_KZDYN | — | CHAR | 1 | 0 |
| `VPPOS` | Position in source storage bin | LTAP_VPPOS | — | CHAR | 2 | 0 |
| `VANZL` | Number of storage units to be transferred from bulk storage | LTAP_VANZL | — | DEC | 9 | 3 |
| `VANBR` | Indicator: partial pallet quantity exists | LTAP_VANBR | — | CHAR | 1 | 0 |
| `VSOLM` | Source target quantity in stockkeeping unit | LTAP_VSOLM | — | QUAN | 13 | 3 |
| `VISTM` | Source actual quantity in stockkeeping unit | LTAP_VISTM | — | QUAN | 13 | 3 |
| `VDIFM` | Difference in source storage bin in stockkeeping unit | LTAP_VDIFM | — | QUAN | 13 | 3 |
| `VSOLA` | Source target quantity in alternate unit | LTAP_VSOLA | — | QUAN | 13 | 3 |
| `VISTA` | Source actual quantity in alternative unit of measure | LTAP_VISTA | — | QUAN | 13 | 3 |
| `VDIFA` | Difference in source storage bin in alternative unit | LTAP_VDIFA | — | QUAN | 13 | 3 |
| `VLQNR` | Quant | LVS_LQNUM | — | NUMC | 10 | 0 |
| `VAPPC` | Ind.: Pass on source item to APPC interface | LTAP_VAPPC | — | CHAR | 1 | 0 |
| `NLTYP` | Destination Storage Type | LTAP_NLTYP | T301 | CHAR | 3 | 0 |
| `NLBER` | Destination storage section | LTAP_NLBER | T302 | CHAR | 3 | 0 |
| `NLPLA` | Destination Storage Bin | LTAP_NLPLA | — | CHAR | 10 | 0 |
| `NKDYN` | Indicator: dynamic storage bin | LVS_KZDYN | — | CHAR | 1 | 0 |
| `NPPOS` | Position in destination storage bin | LTAP_NPPOS | — | CHAR | 2 | 0 |
| `NANZL` | Number of storage units to be transferred to bulk storage | LTAP_NANZL | — | DEC | 9 | 3 |
| `NANBR` | Indicator: partial pallet quantity exists | LTAP_NANBR | — | CHAR | 1 | 0 |
| `NSOLM` | Destination target quantity in stockkeeping unit | LTAP_NSOLM | — | QUAN | 13 | 3 |
| `NISTM` | Destination actual quantity in stockkeeping unit | LTAP_NISTM | — | QUAN | 13 | 3 |
| `NDIFM` | Destination difference quantity in stockkeeping unit | LTAP_NDIFM | — | QUAN | 13 | 3 |
| `NSOLA` | Destination target quantity in alternative unit | LTAP_NSOLA | — | QUAN | 13 | 3 |
| `NISTA` | Actual destination quantity in alternative unit | LTAP_NISTA | — | QUAN | 13 | 3 |
| `NDIFA` | Destination difference qty. in alternative unit | LTAP_NDIFA | — | QUAN | 13 | 3 |
| `NLQNR` | Quant | LVS_LQNUM | — | NUMC | 10 | 0 |
| `NAPPC` | Indicator: pass on destination item to APPC interface | LTAP_NAPPC | — | CHAR | 1 | 0 |
| `RLTYP` | Return storage type | LTAP_RLTYP | T301 | CHAR | 3 | 0 |
| `RLBER` | Return storage area | LTAP_RLBER | T302 | CHAR | 3 | 0 |
| `RLPLA` | Return storage bin | LTAP_RLPLA | — | CHAR | 10 | 0 |
| `RPPOS` | Position in return storage bin | LTAP_RPPOS | — | CHAR | 2 | 0 |
| `RSOLM` | Return target quantity in stockkeeping unit | LTAP_RSOLM | — | QUAN | 13 | 3 |
| `RISTM` | Actual returned quantity in stockkeeping unit | LTAP_RISTM | — | QUAN | 13 | 3 |
| `RDIFM` | Return difference quantity in stockkeeping unit | LTAP_RDIFM | — | QUAN | 13 | 3 |
| `RSOLA` | Return target quantity in alternative unit | LTAP_RSOLA | — | QUAN | 13 | 3 |
| `RISTA` | Actual return quantity in alternate unit of measure | LTAP_RISTA | — | QUAN | 13 | 3 |
| `RDIFA` | Return difference quantity in alternative unit | LTAP_RDIFA | — | QUAN | 13 | 3 |
| `RLQNR` | Quant | LVS_LQNUM | — | NUMC | 10 | 0 |
| `RAPPC` | Indicator: pass on return item to APPC interface | LTAP_RAPPC | — | CHAR | 1 | 0 |
| `DLTYP` | Difference storage type | LTAP_DLTYP | — | CHAR | 3 | 0 |
| `DLPLA` | Difference storage bin | LTAP_DLPLA | — | CHAR | 10 | 0 |
| `DLQNR` | Difference quant | LTAP_DLQNR | — | NUMC | 10 | 0 |
| `DMENG` | Quantity of difference posting in stockkeeping unit | LTAP_DMENG | — | QUAN | 13 | 3 |
| `DMENA` | Difference quantity in alternate unit of measure | LTAP_DMENA | — | QUAN | 13 | 3 |
| `KZDIF` | Difference indicator | LVS_KZDIF | T336 | CHAR | 1 | 0 |
| `MAKTX` | Material Description (Short Text) | MAKTX | — | CHAR | 40 | 0 |
| `DRUCK` | Indicator: transfer order item is printed | LVS_DRUCK | — | CHAR | 1 | 0 |
| `VLENR` | Source storage unit number | LTAP_VLENR | LEIN | CHAR | 20 | 0 |
| `NLENR` | Destination storage unit number | LTAP_NLENR | LEIN | CHAR | 20 | 0 |
| `DLENR` | Number of storage unit for difference quantities | LTAP_DLENR | LEIN | CHAR | 20 | 0 |
| `VLEST` | Status of source storage unit | LTAP_VLEST | — | CHAR | 1 | 0 |
| `NLEST` | Status of destination storage unit | LTAP_NLEST | — | CHAR | 1 | 0 |
| `LELAS` | Indicator: print storage unit contents | LTAP_LELAS | — | CHAR | 1 | 0 |
| `HOMVE` | Indicator: stock removal of a total, homogenous storage unit | LTAP_HOMVE | — | CHAR | 1 | 0 |
| `POSTY` | Type of transfer order item | LTAP_POSTY | — | CHAR | 1 | 0 |
| `ORPOS` | TO item from which current TO item was generated | LTAP_ORPOS | — | NUMC | 4 | 0 |
| `VSUMM` | Level of totals information SOURCE | LTAP_VSUMM | — | CHAR | 1 | 0 |
| `VBLCH` | Blocks with mixed batches SOURCE | LTAP_VBLCH | — | CHAR | 1 | 0 |
| `NSUMM` | Level of totals information DEST. | LTAP_NSUMM | — | CHAR | 1 | 0 |
| `NBLCH` | Blocks with mixed batches DEST | LTAP_NBLCH | — | CHAR | 1 | 0 |
| `RSPOS` | Item Number of Reservation/Dependent Requirement | RSPOS | — | NUMC | 4 | 0 |
| `VFDAT` | Shelf Life Expiration or Best-Before Date | VFDAT | — | DATS | 8 | 0 |
| `VKAPV` | Capacity usage of transferred material | LTAP_VKAPV | — | DEC | 11 | 3 |
| `VKAPA` | Capacity check for source storage type | LTAP_VKAPA | — | CHAR | 1 | 0 |
| `NKAPA` | Capacity check for destination storage type | LTAP_NKAPA | — | CHAR | 1 | 0 |
| `RKAPA` | Capacity check return storage type | LTAP_RKAPA | — | CHAR | 1 | 0 |
| `KZSUB` | Indicator: pass on TO item to subsystem | LTAP_KZSUB | — | CHAR | 1 | 0 |
| `QPLOS` | Inspection Lot Number | QPLOS | — | NUMC | 12 | 0 |
| `QPLOA` | Inspection Lot on Which the Usage Decision is Based | QPLOA | — | NUMC | 12 | 0 |
| `KZSTI` | Indicator: transfer of insp.sample | LTAP_KZSTI | — | CHAR | 1 | 0 |
| `RSART` | Record type | RSART | — | CHAR | 1 | 0 |
| `KZECH` | Indicator: Confirm Batch to PP | LVS_KZECH | — | CHAR | 1 | 0 |
| `KOBER` | Picking Area | KOBER | — | CHAR | 3 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `SOLPO` | Planned proc.time in transfer order item | LTAP_SOLPO | — | QUAN | 13 | 3 |
| `ZEIEI` | Time unit for performance data | LVS_ZEIEI | T006 | UNIT | 3 | 0 |
| `L2SKR` | Relevance for 2-step picking | LVS_2SKREL | — | CHAR | 1 | 0 |
| `VOLUM` | Volume | VOLUM | — | QUAN | 13 | 3 |
| `VOLEH` | Volume unit | VOLEH | — | UNIT | 3 | 0 |
| `KZBEF` | Indicator Inventory Management active | LVS_KZBEF | — | CHAR | 1 | 0 |
| `IMREL` | Trigger posting in Inventory Management | LVS_IMREL | — | CHAR | 1 | 0 |
| `NWIRM` | Transferred ingredient qty | LTAP_NWIRM | — | QUAN | 13 | 3 |
| `WIRME` | Active ingredient unit of measure | LTAP_WIRME | T006 | UNIT | 3 | 0 |
| `NPLEI` | Dest.stor.bin changeable during confirmation | LVS_NPLEI | — | CHAR | 1 | 0 |
| `KBNKZ` | Kanban Indicator | KBNKZ | — | CHAR | 1 | 0 |
| `STOAN` | Cancellation req. for TO item (currently only from Kanban) | LVS_STOAN | — | CHAR | 1 | 0 |
| `KGVNQ` | Indicator: Separate confirmation possible | LVS_KGVNQ | — | CHAR | 1 | 0 |
| `PVQUI` | Indicator: Material pick has been confirmed | LTAP_PVQUI | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `ALTME`, `ZEIEI`, `WIRME` |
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
