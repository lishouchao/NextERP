# T5DR3 — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ANLAR` | Investment Type | P01_ANLAR | T5DR1 | CHAR | 4 | 0 |
| `VTMOD` | Contract Model | P01_VTMOD | — | CHAR | 4 | 0 |
| `ERGNZ` | AVmG: Contract Model Can Be Amended Manually | P01_ERGNZ | — | CHAR | 1 | 0 |
| `EINERGNZ` | AVmG: Restrict Enhanceability of Contract Model | P01_EINSCH_ERGNZ | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5DR1` | `ANLAR` |
