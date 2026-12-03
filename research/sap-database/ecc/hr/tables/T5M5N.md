# T5M5N — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SEKEY` | SE# key DK | P09_SEKEY | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `SENUM` | SE number | SENUM | — | NUMC | 8 | 0 |
| `HAUPTSENUM` | Is specified SE number the main SE no. (X) or a sub-number? | HAUPTSENUM | — | CHAR | 1 | 0 |
| `COL43` | DA agreement code, FORM 20A1 rec.7 col 43-47 (DK) | P09_COL43 | — | CHAR | 5 | 0 |
| `ERORG` | Employer Organization | P09_ERORG | — | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
