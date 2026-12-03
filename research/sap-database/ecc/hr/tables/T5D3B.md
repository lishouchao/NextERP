# T5D3B — SAP ECC 表结构

- **字段总数**: 13
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BRFGN` | Workers' Compensation Association | P015_BRFGN | T5D3A | CHAR | 2 | 0 |
| `GFTST` | Hazard Pay Scale | P015_GFTST | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `GEFKL` | Hazard Class nnnn | GEFKL | — | NUMC | 4 | 0 |
| `BGGKL` | Hazard Class xx.xx | P011_BGGKL | — | DEC | 4 | 2 |
| `GFTST_TXT` | Name of Hazard Pay Scale | GFTST_TXT | — | CHAR | 5 | 0 |
| `GFTST_NR` | Hazard Pay Scale: Number | GFTST_NR | — | NUMC | 3 | 0 |
| `GFTST_A` | Hazard Pay Scale: Derivation | GFTST_AB | T5D3B | CHAR | 2 | 0 |
| `GFTST_B` | Hazard Pay Scale: Derivation | GFTST_AB | T5D3B | CHAR | 2 | 0 |
| `RATIO_AB` | Hazard Pay Scale: % Ratio | GFTST_RATIO_AB | — | DEC | 4 | 2 |
| `GTSTL` | Hazard Pay Area for DEUEV Notification | P01_D3_GFTST | — | CHAR | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5D3B` | `GFTST_A`, `GFTST_B` |
| `T000` | `MANDT` |
| `T5D3A` | `BRFGN` |
