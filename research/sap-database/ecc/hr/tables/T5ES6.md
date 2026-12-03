# T5ES6 — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `FOBOI` | Formula for time-dependent allowances calculation | PES_FOBOI | — | CHAR | 4 | 0 |
| `TRAMO` | Sequence Number | SEQNO | — | CHAR | 3 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `DURTR` | Duration of allowance/reduction | PES_DURMO | — | DEC | 3 | 0 |
| `UNITR` | Time unit for duration | PES_UNIMO | — | NUMC | 1 | 0 |
| `IEMCC` | Monthly amount of non-industrial risks allowance | PES_IEMCC | — | CURR | 9 | 2 |
| `WAERS` | Currency Key | WAERS | — | CUKY | 5 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
