# T51RK — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `RULNR` | Remittance rule | RULNR | — | NUMC | 5 | 0 |
| `DEPOS` | Transfer interval | DEPOS | — | CHAR | 1 | 0 |
| `DEPLT` | Postponement of transfer | DEPLT | — | NUMC | 3 | 0 |
| `GRANR` | Number of grace period | GRANR | — | NUMC | 3 | 0 |
| `GRATY` | Type of grace period | GRATY | — | CHAR | 1 | 0 |
| `LAND1` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `ZLSCH` | Payment Method | DZLSCH | T042Z | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `LAND1` |
| `T042Z` | `ZLSCH` |
