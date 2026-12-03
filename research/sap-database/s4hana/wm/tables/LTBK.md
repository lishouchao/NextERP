# LTBK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table LTBK.

- **字段总数**: 38
- **主键字段**: 3
- **所属模块**: WM 仓库管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 |
| 3 | `TBNUM` | Transfer Requirement Number | NUMC | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
| 🔑 | `TBNUM` | Transfer Requirement Number | NUMC | 10 | 0 | — | TBNUM |
|  | `STATU` | Header Status of Transfer Requirement | CHAR | 1 | 0 | — | LTBK_STATU |
|  | `TRART` | Shipment Type | CHAR | 1 | 0 | T333A | LVS_TRART |
|  | `TBPRI` | Transfer Priority | CHAR | 1 | 0 | — | TBPRI |
|  | `BNAME` | User Name | CHAR | 12 | 0 | — | LVS_BNAME |
|  | `BDATU` | Creation Date of Transfer Request | DATS | 8 | 0 | — | LTBK_BDATU |
|  | `BZEIT` | Creation time of transfer request | TIMS | 6 | 0 | — | LTBK_BZEIT |
|  | `TBKTX` | Header Text of Transfer Requirement | CHAR | 40 | 0 | — | LTBK_TBKTX |
|  | `BETYP` | Requirement Type | CHAR | 1 | 0 | T308 | LVS_BETYP |
|  | `BENUM` | Requirement Number | CHAR | 10 | 0 | — | LVS_BENUM |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `BWLVS` | Movement Type for Warehouse Management | NUMC | 3 | 0 | T333 | BWLVS |
|  | `VLTYP` | Source Storage Type | CHAR | 3 | 0 | T301 | T333_VLTYP |
|  | `VLPLA` | Source storage bin | CHAR | 10 | 0 | — | T333_VLPLA |
|  | `VKDYN` | Indicator: dynamic source bin | CHAR | 1 | 0 | — | T333_VKDYN |
|  | `NLTYP` | Destination Storage Type | CHAR | 3 | 0 | T301 | T333_NLTYP |
|  | `NLPLA` | Destination Storage Bin | CHAR | 10 | 0 | — | T333_NLPLA |
|  | `NKDYN` | Indicator: dynamic destination bin | CHAR | 1 | 0 | — | T333_NKDYN |
|  | `PDATU` | Date of Planned Execution of Transfer Request | DATS | 8 | 0 | — | LTBK_PDATU |
|  | `PZEIT` | Time of Planned Execution of Transfer Requirement | TIMS | 6 | 0 | — | LTBK_PZEIT |
|  | `MBLNR` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `MJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `ANZPS` | Number of Transfer Requirement Items | DEC | 4 | 0 | — | LTBK_ANZPS |
|  | `BRGEW` | Total Weight of Transfer Request | DEC | 11 | 3 | — | LTBK_BRGEW |
|  | `GEWEI` | Weight Unit | UNIT | 3 | 0 | — | GEWEI |
|  | `KLFR2` | Indicator: Delivery document from superior system (R/2) | CHAR | 1 | 0 | — | LTBK_KLFR2 |
|  | `KFAR2` | Indicator: Production order from superior system (R/2) | CHAR | 1 | 0 | — | LTBK_KFAR2 |
|  | `TBRUE` | Indicator: confirm transfer requriement | CHAR | 1 | 0 | — | LTBK_TBRUE |
|  | `RSNUM` | Number of reservation/dependent requirements | NUMC | 10 | 0 | — | RSNUM |
|  | `LZNUM` | Additional Reference Number for Transport | CHAR | 20 | 0 | — | LVS_LZNUM |
|  | `AUTTA` | Automatic Transfer Order Creation | CHAR | 1 | 0 | T333N | LVS_AUTTA |
|  | `BDART` | Requirement type | CHAR | 2 | 0 | — | BDART |
|  | `PKNUM` | Control Cycle | CHAR | 7 | 0 | — | PKNUM |
|  | `PKPOS` | Kanban Control Cycle Item | NUMC | 3 | 0 | — | PKPOS |
|  | `DIRTA` | Automatic TO Creation Immediately After TR Generation | CHAR | 1 | 0 | — | LVS_DIRTA |
|  | `KBNKZ` | Kanban Indicator | CHAR | 1 | 0 | — | KBNKZ |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T301` | `VLTYP`, `NLTYP` |
| `T156` | `BWART` |
| `T300` | `LGNUM` |
| `T308` | `BETYP` |
| `T333` | `BWLVS` |
| `T333A` | `TRART` |
| `T333N` | `AUTTA` |
