# VBEP — SAP ECC 表结构

- **字段总数**: 61
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Sales Document | VBELN_VA | VBUK | CHAR | 10 | 0 |
| `POSNR` | Sales Document Item | POSNR_VA | VBUP | NUMC | 6 | 0 |
| `ETENR` | Delivery Schedule Line Number | ETENR | — | NUMC | 4 | 0 |
| `ETTYP` | Schedule line category | ETTYP | TVEP | CHAR | 2 | 0 |
| `LFREL` | Item is relevant for delivery | LFREL | — | CHAR | 1 | 0 |
| `EDATU` | Schedule line date | EDATU | — | DATS | 8 | 0 |
| `EZEIT` | Arrival time | EZEIT_VBEP | — | TIMS | 6 | 0 |
| `WMENG` | Order quantity in sales units | WMENG | — | QUAN | 13 | 3 |
| `BMENG` | Confirmed Quantity | BMENG | — | QUAN | 13 | 3 |
| `VRKME` | Sales unit | VRKME | T006 | UNIT | 3 | 0 |
| `LMENG` | Required quantity for mat.management in stockkeeping units | LMENG | — | QUAN | 13 | 3 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `BDDAT` | Requirement date (deadline for procurement) | BDDAT | — | DATS | 8 | 0 |
| `BDART` | Requirement type | BDART | — | CHAR | 2 | 0 |
| `PLART` | Planning type | PLART | — | CHAR | 1 | 0 |
| `VBELE` | Business document number | VBELE | VBUK | CHAR | 10 | 0 |
| `POSNE` | Business item number | POSNE | VBUP | NUMC | 6 | 0 |
| `ETENE` | Schedule line | ETENE | VBEP | NUMC | 4 | 0 |
| `RSDAT` | Earliest possible reservation date | RSDAT | — | DATS | 8 | 0 |
| `IDNNR` | Maintenance request | IDNNR | — | NUMC | 10 | 0 |
| `BANFN` | Purchase Requisition Number | BANFN | — | CHAR | 10 | 0 |
| `BSART` | Order Type (Purchasing) | BSART | T161 | CHAR | 4 | 0 |
| `BSTYP` | Purchasing Document Category | BSTYP | — | CHAR | 1 | 0 |
| `WEPOS` | Confirmation status of schedule line (incl.ALE) | WEPOS_A | — | CHAR | 1 | 0 |
| `REPOS` | Invoice Receipt Indicator | REPOS | — | CHAR | 1 | 0 |
| `LRGDT` | Return date for returnable packaging | LRGDT | — | DATS | 8 | 0 |
| `PRGRS` | Date type (day, week, month, interval) | PRGRS | — | CHAR | 1 | 0 |
| `TDDAT` | Transportation Planning Date | TDDAT_D | — | DATS | 8 | 0 |
| `MBDAT` | Material Staging/Availability Date | MBDAT | — | DATS | 8 | 0 |
| `LDDAT` | Loading Date | LDDAT | — | DATS | 8 | 0 |
| `WADAT` | Goods Issue Date | WADAT | — | DATS | 8 | 0 |
| `CMENG` | Corrected quantity in sales unit | CMENG | — | QUAN | 13 | 3 |
| `LIFSP` | Schedule line blocked for delivery | LIFSP_EP | TVLS | CHAR | 2 | 0 |
| `GRSTR` | Group definition of structure data | GRSTR | — | NUMC | 3 | 0 |
| `ABART` | Release type | ABART | — | CHAR | 1 | 0 |
| `ABRUF` | Forecast Delivery schedule number | ABRUF | — | NUMC | 10 | 0 |
| `ROMS1` | Committed quantity | DCQNT | — | QUAN | 13 | 3 |
| `ROMS2` | Size 2 | ROMS2 | — | QUAN | 13 | 3 |
| `ROMS3` | Size 3 | ROMS3 | — | QUAN | 13 | 3 |
| `ROMEI` | Unit of measure for sizes 1 to 3 | ROMEI | T006 | UNIT | 3 | 0 |
| `RFORM` | Formula key | RFORM | — | CHAR | 2 | 0 |
| `UMVKZ` | Numerator (factor) for conversion of sales quantity into SKU | UMVKZ | — | DEC | 5 | 0 |
| `UMVKN` | Denominator (Divisor) for Conversion of Sales Qty into SKU | UMVKN | — | DEC | 5 | 0 |
| `VERFP` | Availability confirmed automatically | VERFP_MAS | — | CHAR | 1 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `BNFPO` | Item Number of Purchase Requisition | BNFPO | EBAN | NUMC | 5 | 0 |
| `ETART` | Schedule line type EDI | EDI_ETTYP | TVET | CHAR | 1 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `PLNUM` | Planned order number | PLNUM | PLAF | CHAR | 10 | 0 |
| `SERNR` | BOM explosion number | SERNR | SNUM | CHAR | 8 | 0 |
| `AESKD` | Customer Engineering Change Status | AESKD | — | CHAR | 17 | 0 |
| `ABGES` | Guaranteed (factor between 0 and 1) | ABGES_CM | — | FLTP | 16 | 16 |
| `MBUHR` | Material Staging Time (Local, Relating to a Plant) | MBUHR | — | TIMS | 6 | 0 |
| `TDUHR` | Transp. Planning Time (Local, Relating to a Shipping Point) | TDUHR | — | TIMS | 6 | 0 |
| `LDUHR` | Loading Time (Local Time Relating to a Shipping Point) | LDUHR | — | TIMS | 6 | 0 |
| `WAUHR` | Time of Goods Issue (Local, Relating to a Plant) | WAUHR | — | TIMS | 6 | 0 |
| `AULWE` | Route Schedule | AULWE | VALW | CHAR | 10 | 0 |
| `HANDOVERDATE` | Handover Date at the Handover Location | HANDOVER_DATE | — | DATS | 8 | 0 |
| `HANDOVERTIME` | Handover time at the handover location | HANDOVER_TIME | — | TIMS | 6 | 0 |
| `MBDAT_DRS` | Material Availability Date Third-Party Order Planning | MBDAT_DRS | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `VRKME`, `MEINS`, `ROMEI` |
| `VBUK` | `VBELN`, `VBELE` |
| `VBUP` | `POSNR`, `POSNE` |
| `AUFK` | `AUFNR` |
| `EBAN` | `BNFPO` |
| `PLAF` | `PLNUM` |
| `SNUM` | `SERNR` |
| `T000` | `MANDT` |
| `T156` | `BWART` |
| `T161` | `BSART` |
| `TVEP` | `ETTYP` |
| `TVET` | `ETART` |
| `TVLS` | `LIFSP` |
| `VALW` | `AULWE` |
| `VBEP` | `ETENE` |
