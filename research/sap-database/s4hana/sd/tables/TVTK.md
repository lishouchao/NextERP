# TVTK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVTK.

- **字段总数**: 69
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SHTYP` | Shipment type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SHTYP` | Shipment type | CHAR | 4 | 0 | — | SHTYP |
|  | `VBTYP` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `NUMKI` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `NUMKE` | Number Range of External Number Assignment | CHAR | 2 | 0 | — | NUMKE |
|  | `KOPGR` | Screen sequence group in doc. header | CHAR | 4 | 0 | — | KOPGR |
|  | `STERM` | Leg determination | CHAR | 1 | 0 | — | STERM |
|  | `ABFER` | Shipment completion type | CHAR | 1 | 0 | — | ABFER |
|  | `ABWST` | Processing control | CHAR | 1 | 0 | — | ABWST |
|  | `BFART` | Service Level | CHAR | 1 | 0 | — | BFART |
|  | `VSART` | Shipping Type | CHAR | 2 | 0 | T173 | VERSART |
|  | `VSAVL` | Shipping type of preliminary leg | CHAR | 2 | 0 | T173 | VSAVL |
|  | `VSANL` | Shipping type of subsequent leg | CHAR | 2 | 0 | T173 | VSANL |
|  | `LAUFK` | Leg Indicator | CHAR | 1 | 0 | — | LAUFK |
|  | `KALSM` | Output determination procedure | CHAR | 6 | 0 | T683 | KALSMB |
|  | `KAPPL` | Application for output conditions | CHAR | 2 | 0 | T681A | NA_KAPPL |
|  | `TXTGR` | Text Determination Procedure | CHAR | 2 | 0 | TTXG | TXTGR |
|  | `PARGR` | Partner Determination Procedure | CHAR | 4 | 0 | TVPG | PARGR |
|  | `SVTRA` | Selection variant for transportation planning | CHAR | 14 | 0 | — | SVTRA |
|  | `PROFIDNETZ` | Network Profile | CHAR | 7 | 0 | TCN41 | PROFIDNZPL |
|  | `DTMEG` | Unit of Weight for Transportation Planning | UNIT | 3 | 0 | * | DTMEG |
|  | `DTMEV` | Volume Unit for Transportation Planning | UNIT | 3 | 0 | * | DTMEV |
|  | `KSCHL` | Output Type | CHAR | 4 | 0 | * | NA_KSCHL |
|  | `ROUTE_VLF` | Indicator: Proposed route from delivery | CHAR | 1 | 0 | — | ROUTE_VLF |
|  | `SPEDI_VLF` | Indicator: Proposed forwarding agent from delivery | CHAR | 1 | 0 | — | SPEDI_VLF |
|  | `ABF_ACTPRF` | Actions to be carried out for completing a shipment | CHAR | 14 | 0 | — | ABF_ACTPRF |
|  | `FKART` | Shipment cost type | CHAR | 4 | 0 | TVTF | FKART_T |
|  | `STGTA` | Shipment: statistics group, shipment type | CHAR | 2 | 0 | VTSGT | STGTA |
|  | `FRKRL` | Proposal freight costs relevance, Shipment header | CHAR | 1 | 0 | — | FRKRL_KOP |
|  | `FRKRL_STR` | Proposal freight costs relevance, shipment leg | CHAR | 1 | 0 | — | FRKRL_STR |
|  | `FRKRL_UMP` | Proposal for shipment costs relevance - Load transfer point | CHAR | 1 | 0 | — | FRKRL_UMP |
|  | `FRKRL_GRP` | Proposal for freight costs relevance, Border cross.pt | CHAR | 1 | 0 | — | FRKRL_GRP |
|  | `ROUTE_STAG` | Adopt stages from route into shipment | CHAR | 1 | 0 | — | ROUTE_STAG |
|  | `CHGDOC_SHTYP` | Indicator: Change document shipment for shipment type | CHAR | 1 | 0 | — | CHGDOC_SHTYP |
|  | `DIS_ACTPRF` | Activities to be performed for planning a shipment | CHAR | 14 | 0 | — | DIS_ACTPRF |
|  | `REG_ACTPRF` | Activites to be carried out at shipment check-in | CHAR | 14 | 0 | — | REG_ACTPRF |
|  | `LBG_ACTPRF` | Activities to be performed at start of shipment loading | CHAR | 14 | 0 | — | LBG_ACTPRF |
|  | `LEN_ACTPRF` | Activities to be performed at loading finish of shipment | CHAR | 14 | 0 | — | LEN_ACTPRF |
|  | `TBG_ACTPRF` | Activites to be carried out at the beginning of a shipment | CHAR | 14 | 0 | — | TBG_ACTPRF |
|  | `TEN_ACTPRF` | Activities to be carried out at the end of a shipment | CHAR | 14 | 0 | — | TEN_ACTPRF |
|  | `PLANNING_PROFILE` | Planning profile for transportation planning | CHAR | 14 | 0 | — | PLANNING_PROFILE |
|  | `TSEGTP` | Time segment event group shipment header | CHAR | 10 | 0 | TTSEGTPLH | TSEGTPLVTT |
|  | `KOPRF` | Control Indicator for Pick Check in Shipment | CHAR | 1 | 0 | — | KOPRF |
|  | `TERMIN_VLF` | Indicator: Proposal for deadlines from deliveries | CHAR | 1 | 0 | — | TERMIN_VLF |
|  | `TRINF_UEB` | Data transfer | NUMC | 3 | 0 | * | TRINF_UEB |
|  | `PMODE_VD` | Delivery Split Profile Before Transportation Planning | CHAR | 4 | 0 | TVDSS | LEDSPD_PMODE_TRA1 |
|  | `PMODE_ND` | Delivery Split Profile after Transportation Planning | CHAR | 4 | 0 | TVDSS | LEDSPD_PMODE_TRA2 |
|  | `KZHULFR` | Indicator: HUs Relevant for Delivery Item Generation | CHAR | 1 | 0 | — | KZHULFR |
|  | `VTDWM` | Distribution Control: Decentralized WMS | CHAR | 1 | 0 | — | VTDWM |
|  | `BORGR_PROCTYP` | GR-Relevance Indicator | CHAR | 2 | 0 | — | BORGR_PROCTYP |
|  | `BORGR_AUTO_REG` | Automatic Registration for the Status of the Inb. Deliveries | CHAR | 1 | 0 | — | BORGR_AUTO_REG |
|  | `BORGR_AUTO_LEN` | Aut. "Loading end" From the Status of the Inb. Deliveries | CHAR | 1 | 0 | — | BORGR_AUTO_LEN |
|  | `BORGR_EXTI1_UNQ` | Uniqueness of the External ID | CHAR | 1 | 0 | — | BORGR_EXID_UNIQUE |
|  | `BORGR_EXTI1_MUST` | Required Entry | CHAR | 1 | 0 | — | BORGR_EXID_MUST |
|  | `BORGR_EXTI1_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERREDI |
|  | `BORGR_EXTI1_EDIA` | Type of Error Message when Online ID is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERRDIA |
|  | `BORGR_EXTI2_UNQ` | Uniqueness of the External ID | CHAR | 1 | 0 | — | BORGR_EXID_UNIQUE |
|  | `BORGR_EXTI2_MUST` | Required Entry | CHAR | 1 | 0 | — | BORGR_EXID_MUST |
|  | `BORGR_EXTI2_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERREDI |
|  | `BORGR_EXTI2_EDIA` | Type of Error Message when Online ID is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERRDIA |
|  | `BORGR_SIGNI_UNQ` | Uniqueness of the External ID | CHAR | 1 | 0 | — | BORGR_EXID_UNIQUE |
|  | `BORGR_SIGNI_MUST` | Required Entry | CHAR | 1 | 0 | — | BORGR_EXID_MUST |
|  | `BORGR_SIGNI_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERREDI |
|  | `BORGR_SIGNI_EDIA` | Type of Error Message when Online ID is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERRDIA |
|  | `BORGR_TPBEZ_UNQ` | Uniqueness of the External ID | CHAR | 1 | 0 | — | BORGR_EXID_UNIQUE |
|  | `BORGR_TPBEZ_MUST` | Required Entry | CHAR | 1 | 0 | — | BORGR_EXID_MUST |
|  | `BORGR_TPBEZ_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERREDI |
|  | `BORGR_TPBEZ_EDIA` | Type of Error Message when Online ID is not Unique | CHAR | 1 | 0 | — | BORGR_EXID_ERRDIA |
|  | `BORGR_ASN_NOT_EX` | Shipments for Non-Existing Inbound Deliveries Allowed | CHAR | 1 | 0 | — | BORGR_ASN_NOT_EXIST |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T173` | `VSART`, `VSAVL`, `VSANL` |
| `TVDSS` | `PMODE_VD`, `PMODE_ND` |
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
| `T683` | `KALSM` |
| `TCN41` | `PROFIDNETZ` |
| `TTSEGTPLH` | `TSEGTP` |
| `TTXG` | `TXTGR` |
| `TVPG` | `PARGR` |
| `TVTF` | `FKART` |
| `VTSGT` | `STGTA` |
