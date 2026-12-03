# JCDS — SAP ECC 表结构

- **字段总数**: 11
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJNR` | Object number | J_OBJNR | JEST | CHAR | 22 | 0 |
| `STAT` | Object status | J_STATUS | — | CHAR | 5 | 0 |
| `CHGNR` | Change number | J_CHGNR | — | NUMC | 3 | 0 |
| `USNAM` | User name of the person responsible in change document | CDUSERNAME | — | CHAR | 12 | 0 |
| `UDATE` | Creation date of the change document | CDDATUM | — | DATS | 8 | 0 |
| `UTIME` | Time changed | CDUZEIT | — | TIMS | 6 | 0 |
| `TCODE` | Transaction code | OLD_TCODE | — | CHAR | 4 | 0 |
| `CDTCODE` | Transaction in which a change was made | CDTCODE | TSTC | CHAR | 20 | 0 |
| `INACT` | Indicator: Status Is Inactive | J_INACT | — | CHAR | 1 | 0 |
| `CHIND` | Change Indicator | J_CHIND | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `JEST` | `OBJNR` |
| `T000` | `MANDT` |
| `TSTC` | `CDTCODE` |
