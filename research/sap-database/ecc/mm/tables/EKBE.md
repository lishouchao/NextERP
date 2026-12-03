# EKBE — SAP ECC 表结构

- **字段总数**: 86
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | EBELP | EKPO | NUMC | 5 | 0 |
| `ZEKKN` | Sequential Number of Account Assignment | DZEKKN | — | NUMC | 2 | 0 |
| `VGABE` | Transaction/event type, purchase order history | VGABE | — | CHAR | 1 | 0 |
| `GJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `BELNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `BUZEI` | Item in Material Document | MBLPO | — | NUMC | 4 | 0 |
| `BEWTP` | PO history category | BEWTP | T163B | CHAR | 1 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `MENGE` | Quantity | MENGE_D | — | QUAN | 13 | 3 |
| `BPMNG` | Quantity in purchase order price unit | MENGE_BPR | — | QUAN | 13 | 3 |
| `DMBTR` | Amount in Local Currency | DMBTR | — | CURR | 13 | 2 |
| `WRBTR` | Amount in document currency | WRBTR | — | CURR | 13 | 2 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `AREWR` | GR/IR account clearing value in local currency | AREWR | — | CURR | 13 | 2 |
| `WESBS` | Goods Receipt Blocked Stock in Order Unit | WESBS | — | QUAN | 13 | 3 |
| `BPWES` | Quantity in GR blocked stock in order price unit | BPWES | — | QUAN | 13 | 3 |
| `SHKZG` | Debit/Credit Indicator | SHKZG | — | CHAR | 1 | 0 |
| `BWTAR` | Valuation Type | BWTAR_D | T149D | CHAR | 10 | 0 |
| `ELIKZ` | "Delivery Completed" Indicator | ELIKZ | — | CHAR | 1 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `LFGJA` | Fiscal Year of a Reference Document | LFBJA | — | NUMC | 4 | 0 |
| `LFBNR` | Document No. of a Reference Document | LFBNR | — | CHAR | 10 | 0 |
| `LFPOS` | Item of a Reference Document | LFPOS | — | NUMC | 4 | 0 |
| `GRUND` | Reason for Movement | MB_GRBEW | T157D | NUMC | 4 | 0 |
| `CPUDT` | Day On Which Accounting Document Was Entered | CPUDT | — | DATS | 8 | 0 |
| `CPUTM` | Time of Entry | CPUTM | — | TIMS | 6 | 0 |
| `REEWR` | Invoice Value Entered (in Local Currency) | REEWR | — | CURR | 13 | 2 |
| `EVERE` | Compliance with Shipping Instructions | EVERE | T027C | CHAR | 2 | 0 |
| `REFWR` | Invoice value in foreign currency | REFWR | — | CURR | 13 | 2 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `XWSBR` | Reversal of GR allowed for GR-based IV despite invoice | XWSBR | — | CHAR | 1 | 0 |
| `ETENS` | Sequential Number of Vendor Confirmation | ETENS | — | NUMC | 4 | 0 |
| `KNUMV` | Number of the document condition | KNUMV | — | CHAR | 10 | 0 |
| `MWSKZ` | Tax on sales/purchases code | MWSKZ | — | CHAR | 2 | 0 |
| `LSMNG` | Quantity in Unit of Measure from Delivery Note | LSMNG | — | QUAN | 13 | 3 |
| `LSMEH` | Unit of Measure From Delivery Note | LSMEH | T006 | UNIT | 3 | 0 |
| `EMATN` | Material Number | EMATNR | MARA | CHAR | 18 | 0 |
| `AREWW` | Clearing value on GR/IR clearing account (transac. currency) | AREWW | — | CURR | 13 | 2 |
| `HSWAE` | Local currency key | HSWAE | TCURC | CUKY | 5 | 0 |
| `BAMNG` | Quantity | MENGE_D | — | QUAN | 13 | 3 |
| `CHARG` | Batch Number | CHARG_D | — | CHAR | 10 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `XWOFF` | Calculation of val. open | XWOFF | — | CHAR | 1 | 0 |
| `XUNPL` | Unplanned Account Assignment from Invoice Verification | XUNPL | — | CHAR | 1 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `SRVPOS` | Service number | SRVPOS | — | CHAR | 18 | 0 |
| `PACKNO` | Package Number of Service | PACKNO_EKBE | — | NUMC | 10 | 0 |
| `INTROW` | Line Number of Service | INTROW_EKBE | — | NUMC | 10 | 0 |
| `BEKKN` | Number of PO Account Assignment | BEKKN | — | NUMC | 2 | 0 |
| `LEMIN` | Returns Indicator | SRVRET | — | CHAR | 1 | 0 |
| `AREWB` | Clearing Value on GR/IR Account in PO Currency | AREWB | — | CURR | 13 | 2 |
| `REWRB` | Invoice Amount in PO Currency | REWRB | — | CURR | 13 | 2 |
| `SAPRL` | SAP Release | SAPRL | — | CHAR | 4 | 0 |
| `MENGE_POP` | Quantity | MENGE_D | — | QUAN | 13 | 3 |
| `BPMNG_POP` | Quantity in purchase order price unit | MENGE_BPR | — | QUAN | 13 | 3 |
| `DMBTR_POP` | Amount in Local Currency | DMBTR | — | CURR | 13 | 2 |
| `WRBTR_POP` | Amount in document currency | WRBTR | — | CURR | 13 | 2 |
| `WESBB` | Valuated Goods Receipt Blocked Stock in Order Unit | WESBB | — | QUAN | 13 | 3 |
| `BPWEB` | Quantity in Valuated GR Blocked Stock in Order Price Unit | BPWEB | — | QUAN | 13 | 3 |
| `WEORA` | Acceptance At Origin | WEORA | — | CHAR | 1 | 0 |
| `AREWR_POP` | GR/IR account clearing value in local currency | AREWR | — | CURR | 13 | 2 |
| `KUDIF` | Exchange Rate Difference Amount | KUDIF | — | CURR | 13 | 2 |
| `RETAMT_FC` | Retention Amount in Document Currency | RET_AMT_FC | — | CURR | 13 | 2 |
| `RETAMT_LC` | Retention Amount in Company Code Currency | RET_AMT_LC | — | CURR | 13 | 2 |
| `RETAMTP_FC` | Posted Retention Amount in Document Currency | RET_AMT_POST_FC | — | CURR | 13 | 2 |
| `RETAMTP_LC` | Posted Security Retention Amount in Company Code Currency | RET_AMT_POST_LC | — | CURR | 13 | 2 |
| `XMACC` | Multiple Account Assignment | XMACC | — | CHAR | 1 | 0 |
| `WKURS` | Exchange Rate | WKURS | — | DEC | 9 | 5 |
| `INV_ITEM_ORIGIN` | Origin of an Invoice Item | INV_ITM_ORIGIN | — | CHAR | 1 | 0 |
| `VBELN_ST` | Delivery | VBELN_VL | — | CHAR | 10 | 0 |
| `VBELP_ST` | Delivery Item | POSNR_VL | — | NUMC | 6 | 0 |
| `FRBNR` | Number of Bill of Lading at Time of Goods Receipt | FRBNR1 | — | CHAR | 16 | 0 |
| `OIA_IPMVAT` | VAT on internally-posted material | OIA_IPMVAT | — | CHAR | 1 | 0 |
| `OIVATH` | Amount in Local Currency | DMBTR | — | CURR | 13 | 2 |
| `OIVATF` | Amount in document currency | WRBTR | — | CURR | 13 | 2 |
| `OIIMATV` | Internal material value | OIA_IMATV | — | CURR | 13 | 2 |
| `OIMATCYC` | Invoicing cycle for purchase material costs | OIA_MATCYC | — | NUMC | 1 | 0 |
| `OITAXVAL` | Excise duty value in material inventory account | OIH_TAXVAL | — | CURR | 13 | 2 |
| `OITAXCON` | Excise duty tax from pricing conditions | OIH_TAXCON | — | CURR | 13 | 2 |
| `OIEDCL` | Excise duty clearing value | OIH_EDCL | — | CURR | 13 | 2 |
| `ET_UPD` | Procedure for Updating the Schedule Line Quantity | ET_UPD1 | — | CHAR | 1 | 0 |
| `J_SC_DIE_COMP_F` | Depreciation completion flag | /SAPNEA/J_SC_DIE_COMP_F | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR`, `EMATN` |
| `TCURC` | `WAERS`, `HSWAE` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T006` | `LSMEH` |
| `T027C` | `EVERE` |
| `T149D` | `BWTAR` |
| `T156` | `BWART` |
| `T157D` | `GRUND` |
| `T163B` | `BEWTP` |
