# T5F1B — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `COTIS` | Tax and social insurance payroll costs | COTIS | — | CHAR | 4 | 0 |
| `STEXT` | Social insurance fund | SSTXT | — | CHAR | 15 | 0 |
| `ALTEX` | Insurance contributions: Long Text | ALTEX | — | CHAR | 25 | 0 |
| `ASMOD` | Contribution attributes for pension/insurance contract | P06_ASMOD | T5F1O | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5F1O` | `ASMOD` |
