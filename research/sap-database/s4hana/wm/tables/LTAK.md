# LTAK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table LTAK.

- **字段总数**: 67
- **主键字段**: 3
- **所属模块**: WM 仓库管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 |
| 3 | `TANUM` | Transfer Order Number | NUMC | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
| 🔑 | `TANUM` | Transfer Order Number | NUMC | 10 | 0 | — | TANUM |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `BWLVS` | Movement Type for Warehouse Management | NUMC | 3 | 0 | T333 | BWLVS |
|  | `TBPRI` | Transfer Priority | CHAR | 1 | 0 | — | TBPRI |
|  | `TRART` | Shipment Type | CHAR | 1 | 0 | T333A | LVS_TRART |
|  | `BDATU` | Creation Date of Transfer Order | DATS | 8 | 0 | — | LTAK_BDATU |
|  | `BZEIT` | Creation time of transfer order | TIMS | 6 | 0 | — | LTAK_BZEIT |
|  | `BNAME` | User Name | CHAR | 12 | 0 | — | LVS_BNAME |
|  | `REFNR` | Group | CHAR | 10 | 0 | T311 | LVS_REFNR |
|  | `TBNUM` | Transfer Requirement Number | NUMC | 10 | 0 | * | TBNUM |
|  | `UBNUM` | Posting Change Number | NUMC | 10 | 0 | — | UBNUM |
|  | `VBELN` | Sales and Distribution Document Number | CHAR | 10 | 0 | * | VBELN |
|  | `KQUIT` | Indicator: Confirmation | CHAR | 1 | 0 | — | LTAK_KQUIT |
|  | `QDATU` | Date of Confirmation | DATS | 8 | 0 | — | LTAK_QDATU |
|  | `MBLNR` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `MJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `BETYP` | Requirement Type | CHAR | 1 | 0 | T308 | LVS_BETYP |
|  | `BENUM` | Requirement Number | CHAR | 10 | 0 | — | LVS_BENUM |
|  | `DRUKZ` | Indicator: form and sort code for printing transfer orders | CHAR | 2 | 0 | T329F | LVS_DRUKZ |
|  | `DRUCK` | Indicator: Transfer Order is Printed | CHAR | 1 | 0 | — | LTAK_DRUCK |
|  | `TEILK` | Ind.: partial supply for documents in multiple processing | CHAR | 1 | 0 | — | LSAM_TEILK |
|  | `KR2SO` | Indicator: Call up R/2 immediately (RM posting) | CHAR | 1 | 0 | — | LTAK_KR2SO |
|  | `KR2KU` | Indicator: R/2 control accumulated (RM posting) | CHAR | 1 | 0 | — | LTAK_KR2KU |
|  | `KDISO` | Indicator: Pass on diff. to R/2 immediately (RM posting) | CHAR | 1 | 0 | — | LTAK_KDISO |
|  | `KZPLA` | Indicator: preplanned transfer order | CHAR | 1 | 0 | — | LVS_KZPLA |
|  | `PLDAT` | Planned execution date for a transfer order | DATS | 8 | 0 | — | LVS_PLDAT |
|  | `RSNUM` | Number of reservation/dependent requirements | NUMC | 10 | 0 | * | RSNUM |
|  | `LZNUM` | Additional Reference Number for Transport | CHAR | 20 | 0 | — | LVS_LZNUM |
|  | `BDART` | Requirement type | CHAR | 2 | 0 | — | BDART |
|  | `PKNUM` | Control Cycle | CHAR | 7 | 0 | * | PKNUM |
|  | `PKPOS` | Kanban Control Cycle Item | NUMC | 3 | 0 | — | PKPOS |
|  | `KZLEI` | Indicator for performance data | CHAR | 1 | 0 | — | LVS_KZLEI |
|  | `KISTZ` | Indicator: Actual time required in TO | CHAR | 1 | 0 | — | LVS_KISTZ |
|  | `KISTP` | Indicator: Input requirement for actual data | CHAR | 1 | 0 | — | LVS_KISTP |
|  | `PERNR` | Personnel Number of User | NUMC | 8 | 0 | — | LTAK_PERNR |
|  | `SOLWM` | Planned Transfer Order Processing Time From WM | QUAN | 13 | 3 | — | LTAK_SOLWM |
|  | `SOLEX` | Planned Transfer Order Processing Time from External System | QUAN | 13 | 3 | — | LTAK_SOLEX |
|  | `ISTWM` | Actual Time of the WM Transfer Order | QUAN | 13 | 3 | — | LTAK_ISTWM |
|  | `ZEIEI` | Time unit for performance data | UNIT | 3 | 0 | * | LVS_ZEIEI |
|  | `HRSTS` | Transfer Order Human Resources (HR) Status | CHAR | 1 | 0 | — | LTAK_HRSTS |
|  | `STDAT` | Start Date of the Transfer Order | DATS | 8 | 0 | — | LTAK_STDAT |
|  | `ENDAT` | Transfer Order End Date | DATS | 8 | 0 | — | LTAK_ENDAT |
|  | `STUZT` | Start time of the transfer order | TIMS | 6 | 0 | — | LTAK_STUZT |
|  | `ENUZT` | Transfer Order End Time | TIMS | 6 | 0 | — | LTAK_ENUZT |
|  | `L2SKA` | Transfer Order Type in 2-Step Picking | CHAR | 1 | 0 | — | LTAK_L2SKA |
|  | `MINWM` | Transfer order transfers no real storage bin stock | CHAR | 1 | 0 | — | LTAK_MINWM |
|  | `LGTOR` | Door for Warehouse Number | CHAR | 3 | 0 | * | LGTOR |
|  | `LGBZO` | Staging Area for Warehouse Complex | CHAR | 10 | 0 | * | LGBZO |
|  | `KZVEP` | Indicator: Connection to packaging in WM | CHAR | 1 | 0 | — | LVS_KZVEP |
|  | `SWABW` | Threshold value of planned/actual time deviation as percent | NUMC | 4 | 0 | — | LVS_SWABW |
|  | `AUSFB` | TO processing comment (code) | CHAR | 4 | 0 | T339 | LVS_AUSFB |
|  | `SPEZI` | Indicator special reference | CHAR | 1 | 0 | — | LTAK_SPEZI |
|  | `VBTYP` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `QUEUE` | Queue | CHAR | 10 | 0 | * | LRF_QUEUE |
|  | `KGVNQ` | Indicator: Separate confirmation possible | CHAR | 1 | 0 | — | LVS_KGVNQ |
|  | `TAPRI` | Transfer order priority | NUMC | 2 | 0 | * | TAPRI |
|  | `KVQUI` | Indicator: Material pick has been confirmed | CHAR | 1 | 0 | — | LTAK_KVQUI |
|  | `HUCON` | Indicator, confirm HU | CHAR | 1 | 0 | — | LTAK_HUCON |
|  | `NOITM` | Current number of items in TO | NUMC | 4 | 0 | — | LTAK_CNTPS |
|  | `KZTRM` | TRM Interface Active | CHAR | 1 | 0 | — | LTAK_KZTRM |
|  | `LATER` | Delayed Update of Outbound Delivery | CHAR | 1 | 0 | — | LTAK_LATER |
|  | `PASSD` | Confirmation Data Transferred To Delivery | CHAR | 1 | 0 | — | LTAK_PASSD |
|  | `MULTL` | Transfer Order for Multiple Deliveries | CHAR | 1 | 0 | — | LVS_MULTL |
|  | `LFDAT` | Delivery Date | DATS | 8 | 0 | — | LFDAT_V |
|  | `LFUHR` | Time of delivery | TIMS | 6 | 0 | — | LFUHR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T156` | `BWART` |
| `T300` | `LGNUM` |
| `T308` | `BETYP` |
| `T311` | `REFNR` |
| `T329F` | `DRUKZ` |
| `T333` | `BWLVS` |
| `T333A` | `TRART` |
| `T339` | `AUSFB` |
