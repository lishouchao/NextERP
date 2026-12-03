# SKAT — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `KTOPL` | Chart of Accounts | KTOPL | T004 | CHAR | 4 | 0 |
| `SAKNR` | G/L Account Number | SAKNR | SKA1 | CHAR | 10 | 0 |
| `TXT20` | G/L account short text | TXT20_SKAT | — | CHAR | 20 | 0 |
| `TXT50` | G/L Account Long Text | TXT50_SKAT | — | CHAR | 50 | 0 |
| `MCOD1` | Search Term for Matchcode Search | MCDS1 | — | CHAR | 25 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKA1` | `SAKNR` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
| `T004` | `KTOPL` |
