# TVRO — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ROUTE` | Route | ROUTE | — | CHAR | 6 | 0 |
| `TRAZT` | Outdated: Transit Time from GI to Ship-to Party (in Days) | TRAZT | — | DEC | 5 | 2 |
| `TRAZTD` | Transit duration in calendar days | TRAZTD | — | DEC | 11 | 0 |
| `TDVZT` | Outdated: Transportation-Planning Lead Time (in Days) | TDVZT | — | DEC | 5 | 2 |
| `TDVZTD` | Transportation lead time in calendar days | TDVZTD | — | DEC | 11 | 0 |
| `TDVZND` | Transportation lead time in hours/minutes work time | TDVZND | — | DEC | 11 | 0 |
| `SPFBK` | Factory calendar key | FABKL | TFACD | CHAR | 2 | 0 |
| `EXPVZ` | Mode of Transport for Foreign Trade | EXPVZ | T618 | CHAR | 1 | 0 |
| `TDIIX` | Relevance for transportation ID | TDIIX | — | CHAR | 1 | 0 |
| `SPZST` | Working time from sales view | TSTRIDSD | TTSTRSD | CHAR | 10 | 0 |
| `FAHZTD` | Travel duration as actual time (hours/minutes) | FAHZTD | — | DEC | 11 | 0 |
| `DISTZ` | Distance | DISTZ | — | QUAN | 13 | 3 |
| `MEDST` | Unit of measure for distance | MEDST | — | UNIT | 3 | 0 |
| `VSART` | Shipping type | VERSART | T173 | CHAR | 2 | 0 |
| `VSAVL` | Shipping type of preliminary leg | VERSARTVL | T173 | CHAR | 2 | 0 |
| `VSANL` | Shipping type of subsequent leg | VERSARTNL | T173 | CHAR | 2 | 0 |
| `TDLNR` | Number of forwarding agent | TDLNR | LFA1 | CHAR | 10 | 0 |
| `ROUTID` | Route identification | ROUTID | — | CHAR | 100 | 0 |
| `TCTAB` | Take Table for Transit Countries into Account | ADGE_TCTAB | — | CHAR | 1 | 0 |
| `ALLOWED_TWGT` | Allowed total weight of shipment | ALLOWED_TWGT | — | QUAN | 8 | 0 |
| `ALLOWED_UOM` | Unit of Measurement for Allowed Total Weight of Shipment | ALLOWED_UOM | — | UNIT | 3 | 0 |
| `OIG_GESZTD` | Total time for stage | OIG_GESZTD | — | QUAN | 13 | 2 |
| `OIG_FAHZTD` | Total travel time for stage | OIG_FAHZTD | — | QUAN | 13 | 2 |
| `OIG_MEIZT` | Unit of measure for travelling times | MEIZT | T006 | UNIT | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T173` | `VSART`, `VSAVL`, `VSANL` |
| `LFA1` | `TDLNR` |
| `T000` | `MANDT` |
| `T006` | `OIG_MEIZT` |
| `T618` | `EXPVZ` |
| `TFACD` | `SPFBK` |
| `TTSTRSD` | `SPZST` |
