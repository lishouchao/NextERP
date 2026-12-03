# MKPF — SAP ECC 表结构

- **字段总数**: 35
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MBLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `MJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `VGART` | Transaction/Event Type | VGART | T158V | CHAR | 2 | 0 |
| `BLART` | Document Type | BLART | T003 | CHAR | 2 | 0 |
| `BLAUM` | Document type of revaluation document | BLAUM | T003 | CHAR | 2 | 0 |
| `BLDAT` | Document Date in Document | BLDAT | — | DATS | 8 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `CPUDT` | Day On Which Accounting Document Was Entered | CPUDT | — | DATS | 8 | 0 |
| `CPUTM` | Time of Entry | CPUTM | — | TIMS | 6 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `USNAM` | User name | USNAM | — | CHAR | 12 | 0 |
| `TCODE` | Not More Closely Defined Area, Possibly Used for Patchlevels | CHAR4 | — | CHAR | 4 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `BKTXT` | Document Header Text | BKTXT | — | CHAR | 25 | 0 |
| `FRATH` | Unplanned delivery costs | FRATH | — | CURR | 13 | 2 |
| `FRBNR` | Number of Bill of Lading at Time of Goods Receipt | FRBNR1 | — | CHAR | 16 | 0 |
| `WEVER` | Version for Printing GR/GI Slip | WEVER | — | CHAR | 1 | 0 |
| `XABLN` | Goods Receipt/Issue Slip Number | XABLN | — | CHAR | 10 | 0 |
| `AWSYS` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `BLA2D` | Doc. type for additional doc. in purchase account management | BLA2D | — | CHAR | 2 | 0 |
| `TCODE2` | Transaction Code | TCODE | — | CHAR | 20 | 0 |
| `BFWMS` | Control posting for external WMS | BFWMS | — | CHAR | 1 | 0 |
| `EXNUM` | Number of foreign trade data in MM and SD documents | EXNUM | — | CHAR | 10 | 0 |
| `SPE_BUDAT_UHR` | Time of Goods Issue (Local, Relating to a Plant) | WAUHR | — | TIMS | 6 | 0 |
| `SPE_BUDAT_ZONE` | Time Zone | TZNZONE | — | CHAR | 6 | 0 |
| `LE_VBELN` | Delivery | VBELN_VL | — | CHAR | 10 | 0 |
| `SPE_LOGSYS` | Logical System of EWM Material Document | /SPE/_LOGSYS_MD | — | CHAR | 10 | 0 |
| `SPE_MDNUM_EWM` | Number of Material Document in EWM | /SPE/MDNUM_EWM | — | CHAR | 16 | 0 |
| `GTS_CUSREF_NO` | Customs Reference Number for Scrapping | /SAPSLL/SCREF_SPI | — | CHAR | 35 | 0 |
| `FLS_RSTO` | Store Return with Inbound and Outbound Delivery | FLS_RSTO | — | CHAR | 1 | 0 |
| `MSR_ACTIVE` | Advanced Returns Management Active | MSR_ACTIVE | — | CHAR | 1 | 0 |
| `KNUMV` | Number of the document condition | KNUMV | — | CHAR | 10 | 0 |
| `LFSNR` | Number of External Delivery Note | LFSNR1 | — | CHAR | 16 | 0 |
| `OIB_BLTIME` | Posting time in the document | OIB_BLTIME | — | TIMS | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T003` | `BLART`, `BLAUM` |
| `T000` | `MANDT` |
| `T158V` | `VGART` |
