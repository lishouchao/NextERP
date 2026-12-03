# T5D3B — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3B.

- **字段总数**: 13
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BRFGN` | Workers' Compensation Association | CHAR | 2 |
| 3 | `GFTST` | Hazard Pay Scale | CHAR | 2 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BRFGN` | Workers' Compensation Association | CHAR | 2 | 0 | T5D3A | P015_BRFGN |
| 🔑 | `GFTST` | Hazard Pay Scale | CHAR | 2 | 0 | — | P015_GFTST |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `GEFKL` | Hazard Class nnnn | NUMC | 4 | 0 | — | GEFKL |
|  | `BGGKL` | Hazard Class xx.xx (Obsolete) | DEC | 4 | 2 | — | P011_BGGKL |
|  | `GFTST_TXT` | Name of Hazard Pay Scale | CHAR | 5 | 0 | — | GFTST_TXT |
|  | `GFTST_NR` | Hazard Pay Scale: Number | NUMC | 3 | 0 | — | GFTST_NR |
|  | `GFTST_A` | Hazard Pay Scale: Derivation | CHAR | 2 | 0 | T5D3B | GFTST_AB |
|  | `GFTST_B` | Hazard Pay Scale: Derivation | CHAR | 2 | 0 | T5D3B | GFTST_AB |
|  | `RATIO_AB` | Hazard Pay Scale: % Ratio | DEC | 4 | 2 | — | GFTST_RATIO_AB |
|  | `GTSTL` | Hazard Pay Area for DEUEV Notification | CHAR | 8 | 0 | — | P01_D3_GFTST |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5D3B` | `GFTST_A`, `GFTST_B` |
| `T000` | `MANDT` |
| `T5D3A` | `BRFGN` |
