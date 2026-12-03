# TKEB — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ERKRS` | Operating concern | ERKRS | — | CHAR | 4 | 0 |
| `SAPRL` | SAP release when last generated | RKE_SAPRL | — | CHAR | 4 | 0 |
| `PVERS` | Program Version | RKE_PVERS | — | NUMC | 3 | 0 |
| `HITYP` | Customer hierarchy type | HITYP_KH | THIT | CHAR | 1 | 0 |
| `WAERS` | Operating concern currency | RKE_WAERS | TCURC | CUKY | 5 | 0 |
| `PERIV` | Fiscal Year Variant | PERIV | T009 | CHAR | 2 | 0 |
| `PERFLAG` | Period-type indicator | PERFLAG | — | CHAR | 1 | 0 |
| `PERIV2` | Fiscal year variant for alternative period type | PERIV2 | T009 | CHAR | 2 | 0 |
| `PERFLAG2` | Alternative period type indicator | PERFLAG2 | — | CHAR | 1 | 0 |
| `USEPER2I` | Indicator: Update actual data in the second period type | USEPER2I | — | CHAR | 1 | 0 |
| `USEPER2P` | Indicator: Update plan data in the 2nd period type | USEPER2P | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T009` | `PERIV`, `PERIV2` |
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
| `THIT` | `HITYP` |
