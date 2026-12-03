# T5A1T — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ASVGR` | SI group | ASVGR | T5A1A | CHAR | 1 | 0 |
| `AUSVA` | Social Insurance Body | AUSVA | — | CHAR | 2 | 0 |
| `ATEXT` | Name of SI Body | SVANT | — | CHAR | 20 | 0 |
| `BETNR` | Company/account number | BETNR | — | CHAR | 20 | 0 |
| `STRAS` | House number and street | STRAS | — | CHAR | 30 | 0 |
| `PSTLZ` | Postal Code | PSTLZ_HR | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01 | — | CHAR | 25 | 0 |
| `TELNR` | Telephone Number | TELNR | — | CHAR | 14 | 0 |
| `DTAID` | Indicator: Data Medium Format (Continued Pay) | DTAID | — | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1A` | `ASVGR` |
