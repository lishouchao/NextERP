# MARCH — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | — | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | — | CHAR | 4 | 0 |
| `LFGJA` | Fiscal Year of Current Period | LFGJA | — | NUMC | 4 | 0 |
| `LFMON` | Current period (posting period) | LFMON | — | NUMC | 2 | 0 |
| `UMLMC` | Stock in Transfer (Plant to Plant) | UMLME | — | QUAN | 13 | 3 |
| `TRAME` | Stock in Transit | TRAME | — | QUAN | 13 | 3 |
| `VKUMC` | Stock transfer sales value (plant to plant) for VO material | VKUMC | — | CURR | 13 | 2 |
| `VKTRW` | Transit value at sales price for value-only material | VKTRW | — | CURR | 13 | 2 |
| `GLGMG` | Tied Empties Stock | GLGMG | — | QUAN | 13 | 3 |
| `VKGLG` | Sales value of tied empties stock | VKGLG | — | CURR | 13 | 2 |
| `BWESB` | Valuated Goods Receipt Blocked Stock | BWESB | — | QUAN | 13 | 3 |
