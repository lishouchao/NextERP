# TVRO — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVRO.

- **字段总数**: 22
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ROUTE` | Route | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ROUTE` | Route | CHAR | 6 | 0 | — | ROUTE |
|  | `TRAZT` | Outdated: Transit Time from GI to Ship-to Party (in Days) | DEC | 5 | 2 | — | TRAZT |
|  | `TRAZTD` | Transit Duration in Calendar Days | DEC | 11 | 0 | — | TRAZTD |
|  | `TDVZT` | Outdated: Transportation-Planning Lead Time (in Days) | DEC | 5 | 2 | — | TDVZT |
|  | `TDVZTD` | Transportation Lead Time in Calendar Days | DEC | 11 | 0 | — | TDVZTD |
|  | `TDVZND` | Transportation Lead Time in Hours/Minutes Work Time | DEC | 11 | 0 | — | TDVZND |
|  | `SPFBK` | Factory calendar key | CHAR | 2 | 0 | TFACD | FABKL |
|  | `EXPVZ` | Mode of Transport at the Border (Intrastat) | CHAR | 1 | 0 | T618 | EXPVZ |
|  | `TDIIX` | Relevance for transportation ID | CHAR | 1 | 0 | — | TDIIX |
|  | `SPZST` | Working time from sales view | CHAR | 10 | 0 | TTSTRSD | TSTRIDSD |
|  | `FAHZTD` | Travel Duration as Actual Time (Hours/Minutes) | DEC | 11 | 0 | — | FAHZTD |
|  | `DISTZ` | Distance | QUAN | 13 | 3 | — | DISTZ |
|  | `MEDST` | Distance Unit of Measure | UNIT | 3 | 0 | * | MEDST |
|  | `VSART` | Shipping Type | CHAR | 2 | 0 | T173 | VERSART |
|  | `VSAVL` | Shipping Type of Preliminary Leg | CHAR | 2 | 0 | T173 | VERSARTVL |
|  | `VSANL` | Shipping Type of Subsequent Leg | CHAR | 2 | 0 | T173 | VERSARTNL |
|  | `TDLNR` | Number of forwarding agent | CHAR | 10 | 0 | LFA1 | TDLNR |
|  | `ROUTID` | Route Identification | CHAR | 100 | 0 | — | ROUTID |
|  | `TCTAB` | Take Table for Transit Cntrs/Regs into Account | CHAR | 1 | 0 | — | ADGE_TCTAB |
|  | `ALLOWED_TWGT` | Allowed total weight of shipment | QUAN | 8 | 0 | — | ALLOWED_TWGT |
|  | `ALLOWED_UOM` | Unit of Measurement for Allowed Total Weight of Shipment | UNIT | 3 | 0 | * | ALLOWED_UOM |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T173` | `VSART`, `VSAVL`, `VSANL` |
| `LFA1` | `TDLNR` |
| `T000` | `MANDT` |
| `T618` | `EXPVZ` |
| `TFACD` | `SPFBK` |
| `TTSTRSD` | `SPZST` |
