# MLGN — SAP ECC 表结构

- **字段总数**: 26
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `LVORM` | Deletion flag for all material data of a warehouse number | LVOLN | — | CHAR | 1 | 0 |
| `LGBKZ` | Storage Section Indicators | LVS_LGBKZ | T304 | CHAR | 3 | 0 |
| `LTKZE` | Storage type indicator for stock placement | MLGN_LTKZE | T305 | CHAR | 3 | 0 |
| `LTKZA` | Storage type indicator for stock removal | MLGN_LTKZA | T305 | CHAR | 3 | 0 |
| `LHMG1` | Loading equipment quantity 1 | LVS_LHMNG1 | — | QUAN | 13 | 3 |
| `LHMG2` | Loading equipment quantity 2 | LVS_LHMNG2 | — | QUAN | 13 | 3 |
| `LHMG3` | Loading equipment quantity 3 | LVS_LHMNG3 | — | QUAN | 13 | 3 |
| `LHME1` | Unit of measure for loading equipment quantity 1 | LHMEH1 | T006 | UNIT | 3 | 0 |
| `LHME2` | Unit of measure for loading equipment quantity 2 | LHMEH2 | T006 | UNIT | 3 | 0 |
| `LHME3` | Unit of measure for loading equipment quantity 3 | LHMEH3 | T006 | UNIT | 3 | 0 |
| `LETY1` | 1st storage unit type | LVS_LETYP1 | T307 | CHAR | 3 | 0 |
| `LETY2` | 2nd storage unit type | LVS_LETYP2 | T307 | CHAR | 3 | 0 |
| `LETY3` | 3rd storage unit type | LVS_LETYP3 | T307 | CHAR | 3 | 0 |
| `LVSME` | Warehouse Management Unit of Measure | LVS_LVSME | T006 | UNIT | 3 | 0 |
| `KZZUL` | Indicator: Allow addition to existing stock | MLGN_KZZUL | — | CHAR | 1 | 0 |
| `BLOCK` | Bulk storage indicator | LVS_BLOCK2 | T338 | CHAR | 2 | 0 |
| `KZMBF` | Indicator: Message to inventory management | KZMBF | — | CHAR | 1 | 0 |
| `BSSKZ` | Special movement indicator for warehouse management | LVS_BSSKZ | T306 | CHAR | 1 | 0 |
| `MKAPV` | Capacity usage | MLGN_MKAPV | — | DEC | 11 | 3 |
| `BEZME` | Unit of measure for capacity consumption | MLGN_BEZME | T006 | UNIT | 3 | 0 |
| `PLKPT` | Picking storage type for rough-cut and detailed planning | MLGN_PLKPT | T301 | CHAR | 3 | 0 |
| `VOMEM` | Default for unit of measure from material master record | MLGN_VOMEM | — | CHAR | 1 | 0 |
| `L2SKR` | Material relevance for 2-step picking | MLGN_L2SKR | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `LHME1`, `LHME2`, `LHME3`, `LVSME`, `BEZME` |
| `T307` | `LETY1`, `LETY2`, `LETY3` |
| `T305` | `LTKZE`, `LTKZA` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T300` | `LGNUM` |
| `T301` | `PLKPT` |
| `T304` | `LGBKZ` |
| `T306` | `BSSKZ` |
| `T338` | `BLOCK` |
