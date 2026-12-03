# TVLS — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `LIFSP` | Default delivery block | LIFSP | — | CHAR | 2 | 0 |
| `SPELF` | Delivery block | SPELF | — | CHAR | 1 | 0 |
| `SPEKO` | Picking Block | SPEKO | — | CHAR | 1 | 0 |
| `SPEWA` | Goods Issue Block | SPEWA | — | CHAR | 1 | 0 |
| `SPEFT` | Block production | SPEFT | — | CHAR | 1 | 0 |
| `SPEBE` | Confirmation block | SPEBE | — | CHAR | 1 | 0 |
| `SPEAU` | Sales order block | SPEAU | — | CHAR | 1 | 0 |
| `SPEDR` | Printing block | SPEDR | — | CHAR | 1 | 0 |
| `SPEVI` | Delivery due list block | SPEVI | — | CHAR | 1 | 0 |
