# LAGP — SAP ECC 表结构

- **字段总数**: 47
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `LGTYP` | Storage Type | LGTYP | T301 | CHAR | 3 | 0 |
| `LGPLA` | Storage Bin | LGPLA | — | CHAR | 10 | 0 |
| `LGBER` | Storage Section | LGBER | T302 | CHAR | 3 | 0 |
| `LPTYP` | Storage bin type | LVS_LPTYP | T303 | CHAR | 2 | 0 |
| `PLAUF` | Section of a storage bin | LVS_PLAUF | — | CHAR | 1 | 0 |
| `SKZUA` | Blocking Indicator: For Stock Removals (User) | LAGP_SKZUA | — | CHAR | 1 | 0 |
| `SKZUE` | Blocking indicator: for putaways (user) | LAGP_SKZUE | — | CHAR | 1 | 0 |
| `SKZSA` | Blocking Indicator: Current Stock Removal (System) | LAGP_SKZSA | — | CHAR | 1 | 0 |
| `SKZSE` | Blocking indicator: current stock placement (system) | LAGP_SKZSE | — | CHAR | 1 | 0 |
| `SKZSI` | Blocking indicator: current inventory (system) | LAGP_SKZSI | — | CHAR | 1 | 0 |
| `SPGRU` | Blocking reason | LVS_SPGRU | T330 | CHAR | 1 | 0 |
| `ANZQU` | Number of quants in storage bin | LAGP_ANZQU | — | DEC | 7 | 0 |
| `MAXQU` | Maximum number of quants in storage bin | LAGP_MAXQU | — | DEC | 7 | 0 |
| `ANZLE` | Number of storage units in storage bin | LAGP_ANZLE | — | DEC | 9 | 3 |
| `MAXLE` | Maximum number of storage units in storage bin | LAGP_MAXLE | — | DEC | 5 | 0 |
| `KZDYN` | Indicator: dynamic storage bin | LVS_KZDYN | — | CHAR | 1 | 0 |
| `LGEWI` | Load Capacity of Storage Bin | LAGP_LGEWI | — | DEC | 11 | 3 |
| `GEWEI` | Weight Unit | GEWEI | T006 | UNIT | 3 | 0 |
| `MGEWI` | Weight of materials in storage bin | LAGP_MGEWI | — | DEC | 11 | 3 |
| `BDATU` | Date of last movement | LAGP_BDATU | — | DATS | 8 | 0 |
| `BZEIT` | Time of last movement | LAGP_BZEIT | — | TIMS | 6 | 0 |
| `BTANR` | Transfer order number of last stock transfer | LAGP_BTANR | — | NUMC | 10 | 0 |
| `BTAPS` | Item in transfer order of last stock transfer | LAGP_BTAPS | — | NUMC | 4 | 0 |
| `RDATU` | Date of last bin clearing | LAGP_RDATU | — | DATS | 8 | 0 |
| `RZEIT` | Time of last clearing | LAGP_RZEIT | — | TIMS | 6 | 0 |
| `KZINV` | Inventory method | LVS_KZINV | — | CHAR | 2 | 0 |
| `IDATU` | Date of last inventory for this storage bin | LAGP_IDATU | — | DATS | 8 | 0 |
| `IVNUM` | Number of system inventory record | LVS_IVNUM | — | CHAR | 10 | 0 |
| `IVPOS` | Item number in inventory document | LVS_IVPOS | — | NUMC | 4 | 0 |
| `IVIVO` | Inventory in preparation | LVS_IVIVO | — | CHAR | 1 | 0 |
| `KZLER` | Indicator whether storage bin is empty | LAGP_KZLER | — | CHAR | 1 | 0 |
| `KZVOL` | Indicator whether storage bin is full | LAGP_KZVOL | — | CHAR | 1 | 0 |
| `SORLP` | Sort field for storage bin (cross-line storage) | LAGP_SORLP | — | CHAR | 6 | 0 |
| `BRAND` | Fire-containment section | LVS_BRAND | T309 | CHAR | 2 | 0 |
| `UNAME` | Last changed by | LAGP_UNAME | — | CHAR | 12 | 0 |
| `LAEDT` | Date of last change | LAGP_LAEDT | — | DATS | 8 | 0 |
| `LKAPV` | Total capacity of storage bin | LAGP_LKAPV | — | DEC | 11 | 3 |
| `RKAPV` | Available capacity in storage bin | LAGP_RKAPV | — | DEC | 11 | 3 |
| `KOBER` | Picking Area | KOBER | T30A | CHAR | 3 | 0 |
| `REIHF` | Sort field for storage bin (TO items, picking) | LAGP_REIHF | — | CHAR | 6 | 0 |
| `VERIF` | Verification Field for Mobile Data Entry | LAGP_VERIF | — | CHAR | 10 | 0 |
| `LZONE` | Zone | LAGP_LZONE | — | CHAR | 10 | 0 |
| `XCORD` | X Coordinate | LAGP_XCORD | — | QUAN | 10 | 3 |
| `YCORD` | Y Coordinate | LAGP_YCORD | — | QUAN | 10 | 3 |
| `ZCORD` | Z Coordinate | LAGP_ZCORD | — | QUAN | 10 | 3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `GEWEI` |
| `T300` | `LGNUM` |
| `T301` | `LGTYP` |
| `T302` | `LGBER` |
| `T303` | `LPTYP` |
| `T309` | `BRAND` |
| `T30A` | `KOBER` |
| `T330` | `SPGRU` |
