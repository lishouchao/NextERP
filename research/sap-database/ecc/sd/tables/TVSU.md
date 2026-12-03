# TVSU — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SUGRD` | Reason for material substitution | SUGRD | — | CHAR | 4 | 0 |
| `SUDRU` | Original entry will be printed | SUDRU | — | CHAR | 1 | 0 |
| `SUDIA` | Display a warning before material is substituted | SUDIA | — | CHAR | 1 | 0 |
| `SUVFP` | Substitution dependent on the availability check | SUVFP | — | CHAR | 1 | 0 |
| `SUBAR` | Substitution strategy | SUBAR | — | CHAR | 1 | 0 |
| `SUERG` | Outcome of substitution | SUERG | — | CHAR | 1 | 0 |
| `SUTYP` | Substitution category | SUTYP | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
