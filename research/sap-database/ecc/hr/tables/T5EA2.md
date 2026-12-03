# T5EA2 — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `SIMBL` | Seniority: Payment symbol | PES_ASIMB | — | CHAR | 2 | 0 |
| `ANOS` | Length of seniority time period in years | PES_AANOS | — | NUMC | 2 | 0 |
| `DIAS` | Length of a seniority time period in days | PES_ADIAS | — | NUMC | 4 | 0 |
