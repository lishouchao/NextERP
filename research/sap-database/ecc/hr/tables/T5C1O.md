# T5C1O — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KANTO` | Canton Indicator | KANTO | — | CHAR | 2 | 0 |
| `PLZAR` | Municipality | GEMND | — | CHAR | 4 | 0 |
| `PLZTX` | Postal code text | PLZTX | — | CHAR | 4 | 0 |
| `RESRX` | Reserve Field for Postal Code | RESRX | — | CHAR | 3 | 0 |
| `GTEXT` | Municipality text | GETXT | — | CHAR | 30 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
