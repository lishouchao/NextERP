# JEST — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `STAT` | Object status | J_STATUS | — | CHAR | 5 | 0 |
| `INACT` | Indicator: Status Is Inactive | J_INACT | — | CHAR | 1 | 0 |
| `CHGNR` | Change number | J_CHGNR | — | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
