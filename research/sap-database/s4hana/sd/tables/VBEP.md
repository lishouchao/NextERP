# VBEP — SAP S/4HANA 表结构

> SAP table VBEP has 4 primary key fields: MANDT,VBELN,POSNR,ETENR.

- **字段总数**: 82
- **主键字段**: 4
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VBELN` | Sales Document | CHAR | 10 |
| 3 | `POSNR` | Sales Document Item | NUMC | 6 |
| 4 | `ETENR` | Schedule Line Number | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VBELN` | Sales Document | CHAR | 10 | 0 | — | VBELN_VA |
| 🔑 | `POSNR` | Sales Document Item | NUMC | 6 | 0 | — | POSNR_VA |
| 🔑 | `ETENR` | Schedule Line Number | NUMC | 4 | 0 | — | ETENR |
|  | `ETTYP` | Schedule line category | CHAR | 2 | 0 | TVEP | ETTYP |
|  | `LFREL` | Item is relevant for delivery | CHAR | 1 | 0 | — | LFREL |
|  | `EDATU` | Schedule line date | DATS | 8 | 0 | — | EDATU |
|  | `EZEIT` | Arrival time | TIMS | 6 | 0 | — | EZEIT_VBEP |
|  | `WMENG` | Order Quantity in Sales Units | QUAN | 13 | 3 | — | WMENG |
|  | `BMENG` | Confirmed Quantity | QUAN | 13 | 3 | — | BMENG |
|  | `VRKME` | Sales unit | UNIT | 3 | 0 | T006 | VRKME |
|  | `LMENG` | Required quantity for mat.management in stockkeeping units | QUAN | 13 | 3 | — | LMENG |
|  | `MEINS` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `BDDAT` | Requirement date (deadline for procurement) | DATS | 8 | 0 | — | BDDAT |
|  | `BDART` | Requirement type | CHAR | 2 | 0 | — | BDART |
|  | `PLART` | Planning type | CHAR | 1 | 0 | — | PLART |
|  | `VBELE` | Business document number | CHAR | 10 | 0 | — | VBELE |
|  | `POSNE` | Business item number | NUMC | 6 | 0 | — | POSNE |
|  | `ETENE` | Schedule line | NUMC | 4 | 0 | VBEP | ETENE |
|  | `RSDAT` | Earliest possible reservation date | DATS | 8 | 0 | — | RSDAT |
|  | `IDNNR` | Maintenance request | NUMC | 10 | 0 | — | IDNNR |
|  | `BANFN` | Purchase Requisition Number | CHAR | 10 | 0 | — | BANFN |
|  | `BSART` | Order Type (Purchasing) | CHAR | 4 | 0 | T161 | BSART |
|  | `BSTYP` | Purchasing Document Category | CHAR | 1 | 0 | — | BSTYP |
|  | `WEPOS` | Confirmation status of schedule line (incl.ALE) | CHAR | 1 | 0 | — | WEPOS_A |
|  | `REPOS` | Invoice receipt indicator | CHAR | 1 | 0 | — | REPOS |
|  | `LRGDT` | Return date for returnable packaging | DATS | 8 | 0 | — | LRGDT |
|  | `PRGRS` | Date type (day, week, month, interval) | CHAR | 1 | 0 | — | PRGRS |
|  | `TDDAT` | Transportation Planning Date | DATS | 8 | 0 | — | TDDAT_D |
|  | `MBDAT` | Material Staging/Availability Date | DATS | 8 | 0 | — | MBDAT |
|  | `LDDAT` | Loading Date | DATS | 8 | 0 | — | LDDAT |
|  | `WADAT` | Goods Issue Date | DATS | 8 | 0 | — | WADAT |
|  | `CMENG` | Corrected quantity in sales unit | QUAN | 13 | 3 | — | CMENG |
|  | `LIFSP` | Schedule Line Blocked for Delivery | CHAR | 2 | 0 | TVLS | LIFSP_EP |
|  | `GRSTR` | Group definition of structure data | NUMC | 3 | 0 | — | GRSTR |
|  | `ABART` | Release type | CHAR | 1 | 0 | — | ABART |
|  | `ABRUF` | Forecast Delivery schedule number | NUMC | 10 | 0 | — | ABRUF |
|  | `ROMS1` | Committed quantity | QUAN | 13 | 3 | — | DCQNT |
|  | `ROMS2` | Size 2 | QUAN | 13 | 3 | — | ROMS2 |
|  | `ROMS3` | Size 3 | QUAN | 13 | 3 | — | ROMS3 |
|  | `ROMEI` | Unit of measure for sizes 1 to 3 | UNIT | 3 | 0 | T006 | ROMEI |
|  | `RFORM` | Formula Key for Variable-Size Items | CHAR | 2 | 0 | — | RFORM |
|  | `UMVKZ` | Numerator (factor) for conversion of sales quantity into SKU | DEC | 5 | 0 | — | UMVKZ |
|  | `UMVKN` | Denominator (divisor) for conversion of sales Qty into SKU | DEC | 5 | 0 | — | UMVKN |
|  | `VERFP` | Availability confirmed automatically | CHAR | 1 | 0 | — | VERFP_MAS |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `BNFPO` | Item number of purchase requisition | NUMC | 5 | 0 | EBAN | BNFPO |
|  | `ETART` | Schedule line type EDI | CHAR | 1 | 0 | TVET | EDI_ETTYP |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `PLNUM` | Planned Order | CHAR | 10 | 0 | PLAF | PLNUM |
|  | `SERNR` | BOM explosion number | CHAR | 8 | 0 | SNUM | SERNR |
|  | `AESKD` | Customer Engineering Change Status | CHAR | 17 | 0 | — | AESKD |
|  | `ABGES` | Guaranteed (factor between 0 and 1) | FLTP | 16 | 16 | — | ABGES_CM |
|  | `MBUHR` | Material Staging Time (Local, Relating to a Plant) | TIMS | 6 | 0 | — | MBUHR |
|  | `TDUHR` | Transp. Planning Time (Local, Relating to a Shipping Point) | TIMS | 6 | 0 | — | TDUHR |
|  | `LDUHR` | Loading Time (Local Time Relating to a Shipping Point) | TIMS | 6 | 0 | — | LDUHR |
|  | `WAUHR` | Time of Goods Issue (Local, Relating to a Plant) | TIMS | 6 | 0 | — | WAUHR |
|  | `AULWE` | Route Schedule | CHAR | 10 | 0 | VALW | AULWE |
|  | `HANDOVERDATE` | Handover Date at the Handover Location | DATS | 8 | 0 | — | HANDOVER_DATE |
|  | `HANDOVERTIME` | Handover time at the handover location | TIMS | 6 | 0 | — | HANDOVER_TIME |
|  | `DELIVERY_DATE_TYPE_RULE` | Delivery Date Rule | CHAR | 1 | 0 | — | SD_DELIVERY_DATE_TYPE_RULE |
|  | `DLVQTY_BU` | Delivered Quantity | QUAN | 13 | 3 | — | DLVQTY |
|  | `DLVQTY_SU` | Delivered Quantity | QUAN | 13 | 3 | — | DLVQTY |
|  | `OCDQTY_BU` | Open Confirmed Delivery Quantity | QUAN | 13 | 3 | — | OCDQTY |
|  | `OCDQTY_SU` | Open Confirmed Delivery Quantity | QUAN | 13 | 3 | — | OCDQTY |
|  | `ORDQTY_BU` | Open requested Delivery Quantity | QUAN | 13 | 3 | — | ORDQTY |
|  | `ORDQTY_SU` | Open requested Delivery Quantity | QUAN | 13 | 3 | — | ORDQTY |
|  | `CREA_DLVDATE` | Delivery Creation Date | DATS | 8 | 0 | — | LEDAT |
|  | `REQ_DLVDATE` | Schedule line date | DATS | 8 | 0 | — | EDATU |
|  | `BEDAR` | Requirements class | CHAR | 3 | 0 | — | BEDAR |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `WAERK` | SD Document Currency | CUKY | 5 | 0 | — | WAERK |
|  | `ODN_AMOUNT` | Open Delivery Net Amount (in Sales Document Currency) | CURR | 15 | 2 | — | TDD_ODN_AMOUNT |
|  | `HANDLE` | GUID in 'RAW' format | RAW | 16 | 0 | — | GUID_16 |
|  | `LCCST` | Legal Control Status | CHAR | 1 | 0 | — | TDD_LCCST |
|  | `RRQQTY_BU` | Requested Requirement Quantity in Base Unit | QUAN | 15 | 3 | — | TDD_RRQQTY_BU |
|  | `CRQQTY_BU` | Confirmed Requirement Quantity in Base Unit | QUAN | 15 | 3 | — | TDD_CRQQTY_BU |
|  | `DUMMY_SLSDOCSCHEDL_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |
|  | `FSH_RALLOC_QTY` | ARun Requirement Allocated Quantity | QUAN | 13 | 3 | — | FSH_RALLOC_QTY |
|  | `FSH_OS_ID` | Order Scheduling Group ID | NUMC | 4 | 0 | — | FSH_OS_ID |
|  | `FSH_PQR_RC` | Rejection Code for Partial Quantity Rejection | CHAR | 2 | 0 | — | FSH_PQR_RC |
|  | `MBDAT_DRS` | Material Availability Date Third-Party Order Planning | DATS | 8 | 0 | — | MBDAT_DRS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `VRKME`, `MEINS`, `ROMEI` |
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
