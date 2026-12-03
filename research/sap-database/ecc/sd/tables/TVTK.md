# TVTK — SAP ECC 表结构

- **字段总数**: 69
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SHTYP` | Shipment type | SHTYP | — | CHAR | 4 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `NUMKI` | Number range in the case of internal number assignment | NUMKI | — | CHAR | 2 | 0 |
| `NUMKE` | Number range in the case of external number assignment | NUMKE | — | CHAR | 2 | 0 |
| `KOPGR` | Screen sequence group in doc. header | KOPGR | — | CHAR | 4 | 0 |
| `STERM` | Leg determination | STERM | — | CHAR | 1 | 0 |
| `ABFER` | Shipment completion type | ABFER | — | CHAR | 1 | 0 |
| `ABWST` | Processing control | ABWST | — | CHAR | 1 | 0 |
| `BFART` | Service Level | BFART | — | CHAR | 1 | 0 |
| `VSART` | Shipping type | VERSART | T173 | CHAR | 2 | 0 |
| `VSAVL` | Shipping type of preliminary leg | VSAVL | T173 | CHAR | 2 | 0 |
| `VSANL` | Shipping type of subsequent leg | VSANL | T173 | CHAR | 2 | 0 |
| `LAUFK` | Leg Indicator | LAUFK | — | CHAR | 1 | 0 |
| `KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |
| `KAPPL` | Application for output conditions | NA_KAPPL | T681A | CHAR | 2 | 0 |
| `TXTGR` | Text determination procedure | TXTGR | TTXG | CHAR | 2 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | TVPG | CHAR | 4 | 0 |
| `SVTRA` | Selection variant for transportation planning | SVTRA | — | CHAR | 14 | 0 |
| `PROFIDNETZ` | Network profile | PROFIDNZPL | TCN41 | CHAR | 7 | 0 |
| `DTMEG` | Unit of Weight for Transportation Planning | DTMEG | — | UNIT | 3 | 0 |
| `DTMEV` | Volume Unit for Transportation Planning | DTMEV | — | UNIT | 3 | 0 |
| `KSCHL` | Output Type | NA_KSCHL | — | CHAR | 4 | 0 |
| `ROUTE_VLF` | Indicator: Proposed route from delivery | ROUTE_VLF | — | CHAR | 1 | 0 |
| `SPEDI_VLF` | Indicator: Proposed forwarding agent from delivery | SPEDI_VLF | — | CHAR | 1 | 0 |
| `ABF_ACTPRF` | Actions to be carried out for completing a shipment | ABF_ACTPRF | — | CHAR | 14 | 0 |
| `FKART` | Shipment cost type | FKART_T | TVTF | CHAR | 4 | 0 |
| `STGTA` | Shipment: statistics group, shipment type | STGTA | VTSGT | CHAR | 2 | 0 |
| `FRKRL` | Proposal freight costs relevance, Shipment header | FRKRL_KOP | — | CHAR | 1 | 0 |
| `FRKRL_STR` | Proposal freight costs relevance, shipment leg | FRKRL_STR | — | CHAR | 1 | 0 |
| `FRKRL_UMP` | Proposal for shipment costs relevance - Load transfer point | FRKRL_UMP | — | CHAR | 1 | 0 |
| `FRKRL_GRP` | Proposal for freight costs relevance, Border cross.pt | FRKRL_GRP | — | CHAR | 1 | 0 |
| `ROUTE_STAG` | Adopt stages from route into shipment | ROUTE_STAG | — | CHAR | 1 | 0 |
| `CHGDOC_SHTYP` | Indicator: Change document shipment for shipment type | CHGDOC_SHTYP | — | CHAR | 1 | 0 |
| `DIS_ACTPRF` | Activities to be performed for planning a shipment | DIS_ACTPRF | — | CHAR | 14 | 0 |
| `REG_ACTPRF` | Activites to be carried out at shipment check-in | REG_ACTPRF | — | CHAR | 14 | 0 |
| `LBG_ACTPRF` | Activities to be performed at start of shipment loading | LBG_ACTPRF | — | CHAR | 14 | 0 |
| `LEN_ACTPRF` | Activities to be performed at loading finish of shipment | LEN_ACTPRF | — | CHAR | 14 | 0 |
| `TBG_ACTPRF` | Activites to be carried out at the beginning of a shipment | TBG_ACTPRF | — | CHAR | 14 | 0 |
| `TEN_ACTPRF` | Activities to be carried out at the end of a shipment | TEN_ACTPRF | — | CHAR | 14 | 0 |
| `PLANNING_PROFILE` | Planning profile for transportation planning | PLANNING_PROFILE | — | CHAR | 14 | 0 |
| `TSEGTP` | Time segment event group shipment header | TSEGTPLVTT | TTSEGTPLH | CHAR | 10 | 0 |
| `KOPRF` | Control Indicator for Pick Check in Shipment | KOPRF | — | CHAR | 1 | 0 |
| `TERMIN_VLF` | Indicator: Proposal for deadlines from deliveries | TERMIN_VLF | — | CHAR | 1 | 0 |
| `TRINF_UEB` | Data transfer | TRINF_UEB | — | NUMC | 3 | 0 |
| `PMODE_VD` | Delivery Split Profile Before Transportation Planning | LEDSPD_PMODE_TRA1 | TVDSS | CHAR | 4 | 0 |
| `PMODE_ND` | Delivery Split Profile after Transportation Planning | LEDSPD_PMODE_TRA2 | TVDSS | CHAR | 4 | 0 |
| `KZHULFR` | Indicator: HUs Relevant for Delivery Item Generation | KZHULFR | — | CHAR | 1 | 0 |
| `VTDWM` | Distribution Control: Decentralized WMS | VTDWM | — | CHAR | 1 | 0 |
| `BORGR_PROCTYP` | GR-Relevance Indicator | BORGR_PROCTYP | — | CHAR | 2 | 0 |
| `BORGR_AUTO_REG` | Automatic Registration for the Status of the Inb. Deliveries | BORGR_AUTO_REG | — | CHAR | 1 | 0 |
| `BORGR_AUTO_LEN` | Aut. "Loading end" From the Status of the Inb. Deliveries | BORGR_AUTO_LEN | — | CHAR | 1 | 0 |
| `BORGR_EXTI1_UNQ` | Uniqueness of the External ID | BORGR_EXID_UNIQUE | — | CHAR | 1 | 0 |
| `BORGR_EXTI1_MUST` | Required Entry | BORGR_EXID_MUST | — | CHAR | 1 | 0 |
| `BORGR_EXTI1_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | BORGR_EXID_ERREDI | — | CHAR | 1 | 0 |
| `BORGR_EXTI1_EDIA` | Type of Error Message when Online ID is not Unique | BORGR_EXID_ERRDIA | — | CHAR | 1 | 0 |
| `BORGR_EXTI2_UNQ` | Uniqueness of the External ID | BORGR_EXID_UNIQUE | — | CHAR | 1 | 0 |
| `BORGR_EXTI2_MUST` | Required Entry | BORGR_EXID_MUST | — | CHAR | 1 | 0 |
| `BORGR_EXTI2_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | BORGR_EXID_ERREDI | — | CHAR | 1 | 0 |
| `BORGR_EXTI2_EDIA` | Type of Error Message when Online ID is not Unique | BORGR_EXID_ERRDIA | — | CHAR | 1 | 0 |
| `BORGR_SIGNI_UNQ` | Uniqueness of the External ID | BORGR_EXID_UNIQUE | — | CHAR | 1 | 0 |
| `BORGR_SIGNI_MUST` | Required Entry | BORGR_EXID_MUST | — | CHAR | 1 | 0 |
| `BORGR_SIGNI_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | BORGR_EXID_ERREDI | — | CHAR | 1 | 0 |
| `BORGR_SIGNI_EDIA` | Type of Error Message when Online ID is not Unique | BORGR_EXID_ERRDIA | — | CHAR | 1 | 0 |
| `BORGR_TPBEZ_UNQ` | Uniqueness of the External ID | BORGR_EXID_UNIQUE | — | CHAR | 1 | 0 |
| `BORGR_TPBEZ_MUST` | Required Entry | BORGR_EXID_MUST | — | CHAR | 1 | 0 |
| `BORGR_TPBEZ_EEDI` | Ty.of Error Message when ID Transferred by EDI is not Unique | BORGR_EXID_ERREDI | — | CHAR | 1 | 0 |
| `BORGR_TPBEZ_EDIA` | Type of Error Message when Online ID is not Unique | BORGR_EXID_ERRDIA | — | CHAR | 1 | 0 |
| `BORGR_ASN_NOT_EX` | Shipments for Non-Existing Inbound Deliveries Allowed | BORGR_ASN_NOT_EXIST | — | CHAR | 1 | 0 |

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
