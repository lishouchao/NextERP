# CSKB — SAP ECC 表结构

- **字段总数**: 19
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `KSTAR` | Cost Element | KSTAR | CSKA | CHAR | 10 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `KATYP` | Cost element category | KATYP | — | CHAR | 2 | 0 |
| `ERSDA` | Created on | ERFDT | — | DATS | 8 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `EIGEN` | Cost element attributes | EIGEN | — | CHAR | 8 | 0 |
| `PLAZU` | Indicator for planning access | PLAZU | — | CHAR | 1 | 0 |
| `PLAOR` | Indicator for the planning location | PLAOR | — | CHAR | 1 | 0 |
| `PLAUS` | Indicators for planning user | PLAUS | — | CHAR | 2 | 0 |
| `KOSTL` | Cost Center | KOSTL | CSKS | CHAR | 10 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `MGEFL` | Indicator for Recording Consumption Quantities | MGEFL | — | CHAR | 1 | 0 |
| `MSEHI` | Unit of Measurement | MSEHI | T006 | UNIT | 3 | 0 |
| `DEAKT` | Indicator: Cost element deactivated | CO_DEAKT | — | CHAR | 1 | 0 |
| `LOEVM` | Indicator: Cost element is flagged for deletion | CO_LOEFL | — | CHAR | 1 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `AUFNR` |
| `CSKA` | `KSTAR` |
| `CSKS` | `KOSTL` |
| `T006` | `MSEHI` |
| `T8JJ` | `RECID` |
| `TKA01` | `KOKRS` |
