# FAGLFLEXT — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `RCLNT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `RYEAR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `OBJNR00` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR01` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR02` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR03` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR04` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR05` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR06` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR07` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `OBJNR08` | Object number for table group | G_OBJNR | — | INT4 | 10 | 0 |
| `DRCRK` | Debit/Credit Indicator | SHKZG | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `RCLNT` |
