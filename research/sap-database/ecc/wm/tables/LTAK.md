# LTAK — SAP ECC 表结构

- **字段总数**: 65
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `TANUM` | Transfer Order Number | TANUM | — | NUMC | 10 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `BWLVS` | Movement Type for Warehouse Management | BWLVS | T333 | NUMC | 3 | 0 |
| `TBPRI` | Transfer Priority | TBPRI | — | CHAR | 1 | 0 |
| `TRART` | Shipment Type | LVS_TRART | T333A | CHAR | 1 | 0 |
| `BDATU` | Creation Date of Transfer Order | LTAK_BDATU | — | DATS | 8 | 0 |
| `BZEIT` | Creation time of transfer order | LTAK_BZEIT | — | TIMS | 6 | 0 |
| `BNAME` | User Name | LVS_BNAME | — | CHAR | 12 | 0 |
| `REFNR` | Group | LVS_REFNR | T311 | CHAR | 10 | 0 |
| `TBNUM` | Transfer Requirement Number | TBNUM | — | NUMC | 10 | 0 |
| `UBNUM` | Posting Change Number | UBNUM | — | NUMC | 10 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN | — | CHAR | 10 | 0 |
| `KQUIT` | Indicator: Confirmation | LTAK_KQUIT | — | CHAR | 1 | 0 |
| `QDATU` | Date of Confirmation | LTAK_QDATU | — | DATS | 8 | 0 |
| `MBLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `MJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `BETYP` | Requirement Type | LVS_BETYP | T308 | CHAR | 1 | 0 |
| `BENUM` | Requirement Number | LVS_BENUM | — | CHAR | 10 | 0 |
| `DRUKZ` | Indicator: form and sort code for printing transfer orders | LVS_DRUKZ | T329F | CHAR | 2 | 0 |
| `DRUCK` | Indicator: Transfer Order is Printed | LTAK_DRUCK | — | CHAR | 1 | 0 |
| `TEILK` | Ind.: partial supply for documents in multiple processing | LSAM_TEILK | — | CHAR | 1 | 0 |
| `KR2SO` | Indicator: Call up R/2 immediately (RM posting) | LTAK_KR2SO | — | CHAR | 1 | 0 |
| `KR2KU` | Indicator: R/2 control accumulated (RM posting) | LTAK_KR2KU | — | CHAR | 1 | 0 |
| `KDISO` | Indicator: Pass on diff. to R/2 immediately (RM posting) | LTAK_KDISO | — | CHAR | 1 | 0 |
| `KZPLA` | Indicator: preplanned transfer order | LVS_KZPLA | — | CHAR | 1 | 0 |
| `PLDAT` | Planned execution date for a transfer order | LVS_PLDAT | — | DATS | 8 | 0 |
| `RSNUM` | Number of Reservation/Dependent Requirement | RSNUM | — | NUMC | 10 | 0 |
| `LZNUM` | Additional Reference Number for Transport | LVS_LZNUM | — | CHAR | 20 | 0 |
| `BDART` | Requirement type | BDART | — | CHAR | 2 | 0 |
| `PKNUM` | Control cycle number | PKNUM | — | CHAR | 7 | 0 |
| `PKPOS` | Kanban item number / control cycle item | PKPOS | — | NUMC | 3 | 0 |
| `KZLEI` | Indicator for performance data | LVS_KZLEI | — | CHAR | 1 | 0 |
| `KISTZ` | Indicator: Actual time required in TO | LVS_KISTZ | — | CHAR | 1 | 0 |
| `KISTP` | Indicator: Input requirement for actual data | LVS_KISTP | — | CHAR | 1 | 0 |
| `PERNR` | Personnel Number of User | LTAK_PERNR | — | NUMC | 8 | 0 |
| `SOLWM` | Planned Transfer Order Processing Time From WM | LTAK_SOLWM | — | QUAN | 13 | 3 |
| `SOLEX` | Planned Transfer Order Processing Time from External System | LTAK_SOLEX | — | QUAN | 13 | 3 |
| `ISTWM` | Actual Time of the WM Transfer Order | LTAK_ISTWM | — | QUAN | 13 | 3 |
| `ZEIEI` | Time unit for performance data | LVS_ZEIEI | — | UNIT | 3 | 0 |
| `HRSTS` | Transfer Order Human Resources (HR) Status | LTAK_HRSTS | — | CHAR | 1 | 0 |
| `STDAT` | Start Date of the Transfer Order | LTAK_STDAT | — | DATS | 8 | 0 |
| `ENDAT` | Transfer Order End Date | LTAK_ENDAT | — | DATS | 8 | 0 |
| `STUZT` | Start time of the transfer order | LTAK_STUZT | — | TIMS | 6 | 0 |
| `ENUZT` | Transfer Order End Time | LTAK_ENUZT | — | TIMS | 6 | 0 |
| `L2SKA` | Transfer Order Type in 2-Step Picking | LTAK_L2SKA | — | CHAR | 1 | 0 |
| `MINWM` | Transfer order transfers no real storage bin stock | LTAK_MINWM | — | CHAR | 1 | 0 |
| `LGTOR` | Door for Warehouse Number | LGTOR | — | CHAR | 3 | 0 |
| `LGBZO` | Staging Area for Warehouse Complex | LGBZO | — | CHAR | 10 | 0 |
| `KZVEP` | Indicator: Connection to packaging in WM | LVS_KZVEP | — | CHAR | 1 | 0 |
| `SWABW` | Threshold value of planned/actual time deviation as percent | LVS_SWABW | — | NUMC | 4 | 0 |
| `AUSFB` | TO processing comment (code) | LVS_AUSFB | T339 | CHAR | 4 | 0 |
| `SPEZI` | Indicator special reference | LTAK_SPEZI | — | CHAR | 1 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `QUEUE` | Queue | LRF_QUEUE | — | CHAR | 10 | 0 |
| `KGVNQ` | Indicator: Separate confirmation possible | LVS_KGVNQ | — | CHAR | 1 | 0 |
| `TAPRI` | Transfer order priority | TAPRI | — | NUMC | 2 | 0 |
| `KVQUI` | Indicator: Material pick has been confirmed | LTAK_KVQUI | — | CHAR | 1 | 0 |
| `HUCON` | Indicator, confirm HU | LTAK_HUCON | — | CHAR | 1 | 0 |
| `NOITM` | Current number of items in TO | LTAK_CNTPS | — | NUMC | 4 | 0 |
| `KZTRM` | TRM Interface Active | LTAK_KZTRM | — | CHAR | 1 | 0 |
| `LATER` | Delayed Update of Outbound Delivery | LTAK_LATER | — | CHAR | 1 | 0 |
| `PASSD` | Confirmation Data Transferred To Delivery | LTAK_PASSD | — | CHAR | 1 | 0 |
| `MULTL` | Transfer Order for Multiple Deliveries | LVS_MULTL | — | CHAR | 1 | 0 |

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
