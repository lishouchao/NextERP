# CDHDR — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJECTCLAS` | Object class | CDOBJECTCL | — | CHAR | 15 | 0 |
| `OBJECTID` | Object value | CDOBJECTV | — | CHAR | 90 | 0 |
| `CHANGENR` | Document change number | CDCHANGENR | — | CHAR | 10 | 0 |
| `USERNAME` | User name of the person responsible in change document | CDUSERNAME | — | CHAR | 12 | 0 |
| `UDATE` | Creation date of the change document | CDDATUM | — | DATS | 8 | 0 |
| `UTIME` | Time changed | CDUZEIT | — | TIMS | 6 | 0 |
| `TCODE` | Transaction in which a change was made | CDTCODE | TSTC | CHAR | 20 | 0 |
| `PLANCHNGNR` | Planned change number | PLANCHNGNR | — | CHAR | 12 | 0 |
| `ACT_CHNGNO` | Change number of the document created by this change | CD_CHNGNO | — | CHAR | 10 | 0 |
| `WAS_PLANND` | Flag that changes were generated from planned changes | CD_PLANNED | — | CHAR | 1 | 0 |
| `CHANGE_IND` | Application object change type (U, I, E, D) | CDCHNGINDH | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDANT` |
| `TSTC` | `TCODE` |
