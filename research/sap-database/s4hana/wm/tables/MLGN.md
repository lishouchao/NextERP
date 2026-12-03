# MLGN — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MLGN.

- **字段总数**: 26
- **主键字段**: 3
- **所属模块**: WM 仓库管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
|  | `LVORM` | Deletion flag for all material data of a warehouse number | CHAR | 1 | 0 | — | LVOLN |
|  | `LGBKZ` | Storage Section Indicators | CHAR | 3 | 0 | T304 | LVS_LGBKZ |
|  | `LTKZE` | Storage type indicator for stock placement | CHAR | 3 | 0 | T305 | MLGN_LTKZE |
|  | `LTKZA` | Storage type indicator for stock removal | CHAR | 3 | 0 | T305 | MLGN_LTKZA |
|  | `LHMG1` | Loading equipment quantity 1 | QUAN | 13 | 3 | — | LVS_LHMNG1 |
|  | `LHMG2` | Loading equipment quantity 2 | QUAN | 13 | 3 | — | LVS_LHMNG2 |
|  | `LHMG3` | Loading equipment quantity 3 | QUAN | 13 | 3 | — | LVS_LHMNG3 |
|  | `LHME1` | Unit of measure for loading equipment quantity 1 | UNIT | 3 | 0 | T006 | LHMEH1 |
|  | `LHME2` | Unit of measure for loading equipment quantity 2 | UNIT | 3 | 0 | T006 | LHMEH2 |
|  | `LHME3` | Unit of measure for loading equipment quantity 3 | UNIT | 3 | 0 | T006 | LHMEH3 |
|  | `LETY1` | 1st storage unit type | CHAR | 3 | 0 | T307 | LVS_LETYP1 |
|  | `LETY2` | 2nd storage unit type | CHAR | 3 | 0 | T307 | LVS_LETYP2 |
|  | `LETY3` | 3rd storage unit type | CHAR | 3 | 0 | T307 | LVS_LETYP3 |
|  | `LVSME` | Warehouse Management Unit of Measure | UNIT | 3 | 0 | T006 | LVS_LVSME |
|  | `KZZUL` | Indicator: Allow addition to existing stock | CHAR | 1 | 0 | — | MLGN_KZZUL |
|  | `BLOCK` | Bulk Storage Indicators | CHAR | 2 | 0 | T338 | LVS_BLOCK2 |
|  | `KZMBF` | Indicator: Message to inventory management | CHAR | 1 | 0 | — | KZMBF |
|  | `BSSKZ` | Special movement indicator for warehouse management | CHAR | 1 | 0 | T306 | LVS_BSSKZ |
|  | `MKAPV` | Capacity usage | DEC | 11 | 3 | — | MLGN_MKAPV |
|  | `BEZME` | Unit of measure for capacity consumption | UNIT | 3 | 0 | T006 | MLGN_BEZME |
|  | `PLKPT` | Picking storage type for rough-cut and detailed planning | CHAR | 3 | 0 | T301 | MLGN_PLKPT |
|  | `VOMEM` | Default for unit of measure from material master record | CHAR | 1 | 0 | — | MLGN_VOMEM |
|  | `L2SKR` | Material relevance for 2-step picking | CHAR | 1 | 0 | — | MLGN_L2SKR |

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
