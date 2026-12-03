# T5F3B — SAP ECC 表结构

- **字段总数**: 21
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOPAR` | Profit sharing modifier | P06_MOPAR | — | CHAR | 2 | 0 |
| `AATTR` | Fiscal year | ANNEE | — | NUMC | 4 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `TOTAL` | Profit sharing reserve | P06_PTOT | — | CURR | 15 | 2 |
| `PFIXE` | Fixed amount | P06_PFIXE | — | CURR | 9 | 2 |
| `PLREP` | Minimum distribution | P06_PLREP | — | CURR | 9 | 2 |
| `PLPER` | Minimum cash-in amount | P06_PLPER | — | CURR | 9 | 2 |
| `PFREP` | Maximum distribution | P06_PFREP | — | CURR | 9 | 2 |
| `PFPER` | Max. cash-in amt. | P06_PFPER | — | CURR | 9 | 2 |
| `VAMIN` | Minimum threshold for profit sharing entitlemt (days) | P06_VAMIN | — | CURR | 9 | 2 |
| `TAUXI` | Interest rate (profit sharing) | P06_TAUXI | — | DEC | 6 | 3 |
| `TAUXP` | Distribution rate (in proportion to pay) | TAUXP | — | DEC | 10 | 7 |
| `TAUXPT` | Distribution rate (for length of presence) | P06_TAUXPT | — | DEC | 10 | 7 |
| `DATEDEBLOC` | Profit sharing release date | P06_DADEBL | — | DATS | 8 | 0 |
| `PTIME` | Part of distrib. profit sharing reserve / length of time | P06_PTIME | — | CURR | 15 | 2 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `BEGEX` | Start of reference fiscal year (profit sharing) | P06_BEGEX | — | DATS | 8 | 0 |
| `ENDEX` | End of reference fiscal year (profit sharing) | P06_ENDEX | — | DATS | 8 | 0 |
| `PUNIF` | Part of evenly distrib. profit sharing | P06_PUNIF | — | CURR | 15 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
