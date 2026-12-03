# T5D3A — SAP ECC 表结构

- **字段总数**: 13
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BRFGN` | Workers' Compensation Association | P015_BRFGN | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `BGGRE` | Max. Amount for Wage Statements from Workers' Comp. Assoc. | P015_BETRG | — | CURR | 9 | 2 |
| `KAPPU` | HR-DSV: Capping WCA Maximum for Mid-Year Entry | PC01_KAPPU | — | CHAR | 1 | 0 |
| `BGRGL` | Special Rule for Workers' Compensation Associations | BGRGL | — | CHAR | 2 | 0 |
| `BGAGS` | Clearing Record of a Workers' Comp. Assoc. (percen. rate 1) | P011_BGAGS | — | DEC | 5 | 3 |
| `BGAMD` | Percentage Rate - Works Medical Serv. (Percentage Rate 2) | P011_BGAMD | — | DEC | 5 | 3 |
| `BGHBS` | Deduction Rate of Workers' Compensation Association | P011_BGHBS | — | DEC | 5 | 3 |
| `BGKKA` | Bankruptcy Compensation Record - WCA (Percentage Rate 3) | P011_BGKKA | — | DEC | 5 | 3 |
| `BBNRUV` | Company Number of Main Workers' Compensation Association | P01_BG_BTRNR | — | CHAR | 8 | 0 |
| `BBNRHV` | Company Number of Workers' Compensation Assoc. Head Office | P01_BG_BTRNR_HV | — | CHAR | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
