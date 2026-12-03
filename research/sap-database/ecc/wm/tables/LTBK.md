# LTBK — SAP ECC 表结构

- **字段总数**: 38
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `TBNUM` | Transfer Requirement Number | TBNUM | — | NUMC | 10 | 0 |
| `STATU` | Header Status of Transfer Requirement | LTBK_STATU | — | CHAR | 1 | 0 |
| `TRART` | Shipment Type | LVS_TRART | T333A | CHAR | 1 | 0 |
| `TBPRI` | Transfer Priority | TBPRI | — | CHAR | 1 | 0 |
| `BNAME` | User Name | LVS_BNAME | — | CHAR | 12 | 0 |
| `BDATU` | Creation Date of Transfer Request | LTBK_BDATU | — | DATS | 8 | 0 |
| `BZEIT` | Creation time of transfer request | LTBK_BZEIT | — | TIMS | 6 | 0 |
| `TBKTX` | Header Text of Transfer Requirement | LTBK_TBKTX | — | CHAR | 40 | 0 |
| `BETYP` | Requirement Type | LVS_BETYP | T308 | CHAR | 1 | 0 |
| `BENUM` | Requirement Number | LVS_BENUM | — | CHAR | 10 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `BWLVS` | Movement Type for Warehouse Management | BWLVS | T333 | NUMC | 3 | 0 |
| `VLTYP` | Source Storage Type | T333_VLTYP | T301 | CHAR | 3 | 0 |
| `VLPLA` | Source storage bin | T333_VLPLA | — | CHAR | 10 | 0 |
| `VKDYN` | Indicator: dynamic source bin | T333_VKDYN | — | CHAR | 1 | 0 |
| `NLTYP` | Destination Storage Type | T333_NLTYP | T301 | CHAR | 3 | 0 |
| `NLPLA` | Destination Storage Bin | T333_NLPLA | — | CHAR | 10 | 0 |
| `NKDYN` | Indicator: dynamic destination bin | T333_NKDYN | — | CHAR | 1 | 0 |
| `PDATU` | Date of Planned Execution of Transfer Request | LTBK_PDATU | — | DATS | 8 | 0 |
| `PZEIT` | Time of Planned Execution of Transfer Requirement | LTBK_PZEIT | — | TIMS | 6 | 0 |
| `MBLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `MJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `ANZPS` | Number of Transfer Requirement Items | LTBK_ANZPS | — | DEC | 4 | 0 |
| `BRGEW` | Total Weight of Transfer Request | LTBK_BRGEW | — | DEC | 11 | 3 |
| `GEWEI` | Weight Unit | GEWEI | — | UNIT | 3 | 0 |
| `KLFR2` | Indicator: Delivery document from superior system (R/2) | LTBK_KLFR2 | — | CHAR | 1 | 0 |
| `KFAR2` | Indicator: Production order from superior system (R/2) | LTBK_KFAR2 | — | CHAR | 1 | 0 |
| `TBRUE` | Indicator: confirm transfer requriement | LTBK_TBRUE | — | CHAR | 1 | 0 |
| `RSNUM` | Number of Reservation/Dependent Requirement | RSNUM | — | NUMC | 10 | 0 |
| `LZNUM` | Additional Reference Number for Transport | LVS_LZNUM | — | CHAR | 20 | 0 |
| `AUTTA` | Automatic Transfer Order Creation | LVS_AUTTA | T333N | CHAR | 1 | 0 |
| `BDART` | Requirement type | BDART | — | CHAR | 2 | 0 |
| `PKNUM` | Control cycle number | PKNUM | — | CHAR | 7 | 0 |
| `PKPOS` | Kanban item number / control cycle item | PKPOS | — | NUMC | 3 | 0 |
| `DIRTA` | Automatic TO Creation Immediately After TR Generation | LVS_DIRTA | — | CHAR | 1 | 0 |
| `KBNKZ` | Kanban Indicator | KBNKZ | — | CHAR | 1 | 0 |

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
