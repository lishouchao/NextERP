# EKET — SAP ECC 表结构

- **字段总数**: 70
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | EBELP | EKPO | NUMC | 5 | 0 |
| `ETENR` | Delivery Schedule Line Counter | EETEN | — | NUMC | 4 | 0 |
| `EINDT` | Item Delivery Date | EINDT | — | DATS | 8 | 0 |
| `SLFDT` | Statistics-Relevant Delivery Date | SLFDT | — | DATS | 8 | 0 |
| `LPEIN` | Category of Delivery Date | LPEIN | — | CHAR | 1 | 0 |
| `MENGE` | Scheduled Quantity | ETMEN | — | QUAN | 13 | 3 |
| `AMENG` | Previous Quantity (Delivery Schedule Lines) | VOMNG | — | QUAN | 13 | 3 |
| `WEMNG` | Quantity of Goods Received | WEEMG | — | QUAN | 13 | 3 |
| `WAMNG` | Issued Quantity | WAMNG | — | QUAN | 13 | 3 |
| `UZEIT` | Delivery Date Time-Spot | LZEIT | — | TIMS | 6 | 0 |
| `BANFN` | Purchase Requisition Number | BANFN | — | CHAR | 10 | 0 |
| `BNFPO` | Item Number of Purchase Requisition | BNFPO | EBAN | NUMC | 5 | 0 |
| `ESTKZ` | Creation Indicator (Purchase Requisition/Schedule Lines) | ESTKZ | — | CHAR | 1 | 0 |
| `QUNUM` | Number of Quota Arrangement | QUNUM | — | CHAR | 10 | 0 |
| `QUPOS` | Quota Arrangement Item | QUPOS | — | NUMC | 3 | 0 |
| `MAHNZ` | No. of Reminders/Expediters for Schedule Line | MAHNZE | — | DEC | 3 | 0 |
| `BEDAT` | Order date of schedule line | ETBDT | — | DATS | 8 | 0 |
| `RSNUM` | Number of Reservation/Dependent Requirement | RSNUM | — | NUMC | 10 | 0 |
| `SERNR` | BOM explosion number | SERNR | — | CHAR | 8 | 0 |
| `FIXKZ` | Schedule Line is "Fixed" | ETFIX | — | CHAR | 1 | 0 |
| `GLMNG` | Quantity Delivered (Stock Transfer) | GLMNG | — | QUAN | 13 | 3 |
| `DABMG` | Quantity Reduced (MRP) | DABMG | — | QUAN | 13 | 3 |
| `CHARG` | Batch Number | CHARG_D | — | CHAR | 10 | 0 |
| `LICHA` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `CHKOM` | Components | CHKOM | — | CHAR | 1 | 0 |
| `VERID` | Production Version | VERID | — | CHAR | 4 | 0 |
| `ABART` | Scheduling agreement release type | MEABART | — | CHAR | 1 | 0 |
| `MNG02` | Committed Quantity | MNG06 | — | QUAN | 13 | 3 |
| `DAT01` | Committed Date | DAT05 | — | DATS | 8 | 0 |
| `ALTDT` | Previous delivery date | ALTDT | — | DATS | 8 | 0 |
| `AULWE` | Route Schedule | AULWE | VALW | CHAR | 10 | 0 |
| `MBDAT` | Material Staging/Availability Date | MBDAT | — | DATS | 8 | 0 |
| `MBUHR` | Material Staging Time (Local, Relating to a Plant) | MBUHR | — | TIMS | 6 | 0 |
| `LDDAT` | Loading Date | LDDAT | — | DATS | 8 | 0 |
| `LDUHR` | Loading Time (Local Time Relating to a Shipping Point) | LDUHR | — | TIMS | 6 | 0 |
| `TDDAT` | Transportation Planning Date | TDDAT_D | — | DATS | 8 | 0 |
| `TDUHR` | Transp. Planning Time (Local, Relating to a Shipping Point) | TDUHR | — | TIMS | 6 | 0 |
| `WADAT` | Goods Issue Date | WADAT | — | DATS | 8 | 0 |
| `WAUHR` | Time of Goods Issue (Local, Relating to a Plant) | WAUHR | — | TIMS | 6 | 0 |
| `ELDAT` | Goods Receipt End Date | ELDAT | — | DATS | 8 | 0 |
| `ELUHR` | Goods Receipt End Time (Local, Relating to a Plant) | ELUHR | — | TIMS | 6 | 0 |
| `ANZSN` | Number of serial numbers | ANZSN | — | INT4 | 10 | 0 |
| `NODISP` | Ind: Reserv. not applicable to MRP;Purc. req. not created | NODISP | — | CHAR | 1 | 0 |
| `GEO_ROUTE` | Description of a Geographical Route | /SPE/DE_ROUTE_ID | — | CHAR | 10 | 0 |
| `ROUTE_GTS` | Route Code for SAP Global Trade Services | /SPE/DE_ROUTE_GTS_CODE | — | CHAR | 10 | 0 |
| `GTS_IND` | Goods Traffic Type | /SPE/DE_LEG_GTS_CODE | — | CHAR | 2 | 0 |
| `TSP` | Forwarding agent | SPDNR | — | CHAR | 10 | 0 |
| `CD_LOCNO` | Location number in APO | APOLOCNO | — | CHAR | 20 | 0 |
| `CD_LOCTYPE` | APO location type | APOLOCTYPE | — | CHAR | 4 | 0 |
| `HANDOVERDATE` | Handover Date at the Handover Location | HANDOVER_DATE | — | DATS | 8 | 0 |
| `HANDOVERTIME` | Handover time at the handover location | HANDOVER_TIME | — | TIMS | 6 | 0 |
| `KEY_ID` | Unique Number of Budget | WRF_BUDG_KEY_ID | — | NUMC | 16 | 0 |
| `OTB_VALUE` | Required Budget | WRF_POTB_VALUE | — | CURR | 17 | 2 |
| `OTB_CURR` | OTB Currency | WRF_POTB_CURRENCY | — | CUKY | 5 | 0 |
| `OTB_RES_VALUE` | Reserved Budget for OTB-Relevant Purchasing Document | WRF_POTB_RES_VALUE | — | CURR | 17 | 2 |
| `OTB_SPEC_VALUE` | Special Release Budget | WRF_POTB_SPECIAL_VALUE | — | CURR | 17 | 2 |
| `SPR_RSN_PROFILE` | Reason Profile for OTB Special Release | WRF_POTB_SPR_RSN_PROFILE | — | CHAR | 4 | 0 |
| `BUDG_TYPE` | Budget Type | WRF_BUDG_TYPE | — | CHAR | 2 | 0 |
| `OTB_STATUS` | OTB Check Status | WRF_POTB_STATUS | — | CHAR | 1 | 0 |
| `OTB_REASON` | Reason Indicator for OTB Check Status | WRF_POTB_STATUS_REASON | — | CHAR | 3 | 0 |
| `CHECK_TYPE` | Type of OTB Check | WRF_BUDG_OTB_CHECK | — | CHAR | 1 | 0 |
| `DL_ID` | Date Line ID (GUID) | WRF_PSCD_DL_ID | — | CHAR | 22 | 0 |
| `HANDOVER_DATE` | Transfer Date | WRF_PSCD_HANDOVER_DATE | — | DATS | 8 | 0 |
| `NO_SCEM` | Purchase Order Not Transferred to SCEM | WRF_PSCD_NO_SCEM | — | CHAR | 1 | 0 |
| `DNG_DATE` | Creation Date of Reminder Message Record | WRF_PCTR_DNG_DATE | — | DATS | 8 | 0 |
| `DNG_TIME` | Creation Time of Reminder Message Record | WRF_PCTR_DNG_TIME | — | TIMS | 6 | 0 |
| `CNCL_ANCMNT_DONE` | Cancellation Threat Made | WRF_PCTR_CNCL_ANCMT_DONE | — | CHAR | 1 | 0 |
| `DATESHIFT_NUMBER` | Number of Current Date Shifts | WRF_PCTR_DATESHIFT_NUMBER | — | DEC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `EBAN` | `BNFPO` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `T000` | `MANDT` |
| `VALW` | `AULWE` |
