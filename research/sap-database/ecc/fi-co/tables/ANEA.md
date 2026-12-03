# ANEA — SAP ECC 表结构

- **字段总数**: 27
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `LNRAN` | Sequence number of asset line items in fiscal year | LNRAN | ANEP | NUMC | 5 | 0 |
| `AFABE` | Real depreciation area | AFABE_D | T093 | NUMC | 2 | 0 |
| `ZUJHR` | Asset acquisition year (currently not used) | DZUJHR | — | NUMC | 4 | 0 |
| `ZUCOD` | Sub-classification of asset acquisitions(currently not used) | DZUCOD | — | NUMC | 4 | 0 |
| `AUFWV` | Proportional cumulative revaluation on replacement value | AUFWV | — | CURR | 13 | 2 |
| `INVZV` | Proportional cumulative investment grants | INVZV | — | CURR | 13 | 2 |
| `NAFAV` | Proportional accumulated ordinary depreciation | NAFAV | — | CURR | 13 | 2 |
| `SAFAV` | Proportional cumulative special depreciation | SAFAV | — | CURR | 13 | 2 |
| `AAFAV` | Proportional cumulative unplanned depreciation | AAFAV | — | CURR | 13 | 2 |
| `MAFAV` | Proportional cumulative transfer of reserves | MAFAV | — | CURR | 13 | 2 |
| `AUFNV` | Proportional cum. revaluation on ordinary depreciation | AUFNV | — | CURR | 13 | 2 |
| `AUFWL` | Proportional revaluation for the year on replacement value | AUFWL | — | CURR | 13 | 2 |
| `INVZL` | Proportional investment grant for the year | INVZL | — | CURR | 13 | 2 |
| `NAFAL` | Proportional ordinary depreciation for the year | NAFAL | — | CURR | 13 | 2 |
| `SAFAL` | Proportional special depreciation for the year | SAFAL | — | CURR | 13 | 2 |
| `AAFAL` | Proportional unplanned depreciation for the year | AAFAL | — | CURR | 13 | 2 |
| `MAFAL` | Proportional transfer of reserves for the year | MAFAL | — | CURR | 13 | 2 |
| `AUFNL` | Proportional revaluation of annual ordinary dep. | AUFNL | — | CURR | 13 | 2 |
| `ERLBT` | Revenue from asset sale | ERLBT | — | CURR | 13 | 2 |
| `ANUPD` | Indicator: Type of change to table | ANUPD | — | CHAR | 1 | 0 |
| `VERKO` | Costs from asset retirement | VERKO_D | — | CURR | 13 | 2 |
| `SANWV` | Prop. statistical acquisition value retired | SANWV | — | CURR | 13 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ANEP` | `LNRAN` |
| `ANLA` | `ANLN2` |
| `ANLH` | `ANLN1` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T093` | `AFABE` |
