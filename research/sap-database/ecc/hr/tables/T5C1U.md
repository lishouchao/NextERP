# T5C1U — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOSTA` | Statistic modifier CH | P02_MOST | — | NUMC | 2 | 0 |
| `BERKT` | Profession category according to ASM statistics | BERKT | — | CHAR | 3 | 0 |
| `BKBIG` | Structural category | BKBIG | — | CHAR | 4 | 0 |
| `BKZUS` | Combination group | BKZUS | — | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
