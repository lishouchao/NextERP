# TVCAA — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `CCVOR` | Payment cards: Transaction | CCVOR | — | CHAR | 2 | 0 |
| `CCPGA` | Payment cards: Checking group - Sales document | CCPGA | — | CHAR | 2 | 0 |
| `AUTBE` | Payment cards: Requirement for authorization | AUTBE | TFRM | NUMC | 3 | 0 |
| `PREAU` | Payment cards: Carry out preauthorization | PREAU | — | CHAR | 1 | 0 |
| `TGAUT` | Payment cards: Authorization horizon | TGAUT | — | NUMC | 3 | 0 |
| `TGDAT` | Payment cards: Checking period for valid-to date | TGDAT | — | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFRM` | `AUTBE` |
