# CSKA — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KTOPL` | Chart of Accounts | KTOPL | T004 | CHAR | 4 | 0 |
| `KSTAR` | Cost Element | KSTAR | — | CHAR | 10 | 0 |
| `ERSDA` | Created on | ERFDT | — | DATS | 8 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `STEKZ` | Cost element is tax-relevant | STEUK | — | CHAR | 1 | 0 |
| `ZAHKZ` | Cost element affecting payment | KZZAH | — | CHAR | 1 | 0 |
| `KSTSN` | Cost element | KSTSN | — | CHAR | 10 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T004` | `KTOPL` |
| `TFKB` | `FUNC_AREA` |
