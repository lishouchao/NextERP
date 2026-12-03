# T5ES2 — SAP ECC 表结构

- **字段总数**: 21
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `FORBO` | Formula for calculating allowances | PES_FORBO | — | CHAR | 4 | 0 |
| `TRAMO` | Sequence Number | SEQNO | — | CHAR | 3 | 0 |
| `DURTR` | Duration of allowance/reduction | PES_DURMO | — | DEC | 3 | 0 |
| `UNITR` | Time unit for duration | PES_UNIMO | — | NUMC | 1 | 0 |
| `PBTCC` | Discount in employee cont. for non-industrial risks (%) | PES_PBTCC | — | DEC | 8 | 4 |
| `PBECC` | Discount in company contribution to non-industrial risks (%) | PES_PBECC | — | DEC | 8 | 4 |
| `PBEIT` | Discount in company cont. for temporary incapacity (%) | PES_PBEIT | — | DEC | 8 | 4 |
| `PBEIM` | Discount in company cont. to challenge and death fund (%) | PES_PBEIM | — | DEC | 8 | 4 |
| `PBTFG` | Discount in employee contributions to FOGASA fund (%) | PES_PBTFG | — | DEC | 8 | 4 |
| `PBEFG` | Discount in company contribution to FOGASA fund (%) | PES_PBEFG | — | DEC | 8 | 4 |
| `PBEDE` | Discount in company cont. to unemployment insurance fund | PES_PBEDE | — | DEC | 8 | 4 |
| `PBTDE` | Discount in EE cont. to unemployment insurance fund (%) | PES_PBTDE | — | DEC | 8 | 4 |
| `PBTFP` | Discount in employee cont. to occupational training fund (%) | PES_PBTFP | — | DEC | 8 | 4 |
| `PBEFP` | Discount in company cont. to occupational training fund (%) | PES_PBEFP | — | DEC | 8 | 4 |
| `PBTHE` | Discount in employee contributions to overtime fund (%) | PES_PBTHE | — | DEC | 8 | 4 |
| `PBEHE` | Discount in company contribution to overtime fund (%) | PES_PBEHE | — | DEC | 8 | 4 |
| `PBTHS` | Discount in employee cont. to structural overtime fund (%) | PES_PBTHS | — | DEC | 8 | 4 |
| `PBEHS` | Discount in company contributions to structural overtime (%) | PES_PBEHS | — | DEC | 8 | 4 |
| `PBTCI` | Discount in employee cont. for non-industrial risks (%) | PES_PBTCC | — | DEC | 8 | 4 |
| `PBECI` | Discount in company contribution to non-industrial risks (%) | PES_PBECC | — | DEC | 8 | 4 |
