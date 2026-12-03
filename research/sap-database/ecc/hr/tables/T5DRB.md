# T5DRB — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ANLAR` | Investment Type | P01_ANLAR | T5DR1 | CHAR | 4 | 0 |
| `AINSL` | Key for Investment Institution | P01_AINSL | — | CHAR | 8 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `AINTX` | Text for Investment Institution | P01_AINTX | — | CHAR | 60 | 0 |
| `EMFSL` | Payee key for bank transfers | EMFSL_521B | T521B | CHAR | 8 | 0 |
| `EMFS2` | Payee key for bank transfers | EMFSL_521B | T521B | CHAR | 8 | 0 |
| `EUKNZ` | German Pension Reform: Indicator for Individual Transfer | P01_EUKNZ | — | CHAR | 1 | 0 |
| `ADRNR` | Address | ADRNR | — | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T521B` | `EMFSL`, `EMFS2` |
| `T000` | `MANDT` |
| `T5DR1` | `ANLAR` |
