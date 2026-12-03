# TVAG — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ABGRU` | Reason for rejection of quotations and sales orders | ABGRU_VA | — | CHAR | 2 | 0 |
| `DRAGR` | Not relevant for printing | DRAGR | — | CHAR | 1 | 0 |
| `EP_OFF` | Resource Item Open Again | EP_OFF | — | CHAR | 1 | 0 |
| `FK_ERL` | Not relevant for billing | FK_ERL | — | CHAR | 1 | 0 |
| `KOWRR` | Statistical values | KOWRR | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
