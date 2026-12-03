# T5A1C — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ASVGR` | SI group | ASVGR | T5A1A | CHAR | 1 | 0 |
| `AUSVA` | Social Insurance Body | AUSVA | T5A1T | CHAR | 2 | 0 |
| `ZWEIG` | Contribution Type | P03_DZWEIG | — | CHAR | 1 | 0 |
| `STAFF` | Progressive rates | STAF2 | — | CHAR | 1 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `DNBET` | Employee percentage | DNPZ1 | — | NUMC | 4 | 0 |
| `DGBET` | Employer Percentage | DGPZ1 | — | NUMC | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1A` | `ASVGR` |
| `T5A1T` | `AUSVA` |
