# T5D5C — SAP ECC 表结构

- **字段总数**: 24
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `CAKEY` | Payroll Key | VCAKY | — | NUMC | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `UMLA1` | Contribution Percentage (Standard Employer Contrib. Amount) | UMLA1 | — | DEC | 4 | 2 |
| `UMLA2` | Contribution Percentage for Additional Contribution Amount | UMLA2 | — | DEC | 4 | 2 |
| `UMLAS` | Percentage (Special Payment) | UMLAS | — | DEC | 4 | 2 |
| `GBAT1` | Limit for Additional Contributions for Compulsory Insurance | GBAT1 | — | CURR | 9 | 2 |
| `GBAT2` | Limit for Additional Contribution in Contribution Month | GBAT2 | — | CURR | 9 | 2 |
| `GB111` | Supplementary Pension Assessment Threshold | GB111 | — | CURR | 9 | 2 |
| `GB112` | Supp. Pension Assessment Threshold in Payment Month | GB112 | — | CURR | 9 | 2 |
| `ABRVF` | Payroll Procedure | ABRVF | — | CHAR | 2 | 0 |
| `VSVPR` | Percentage for Additional SI Amount | VSVPR | — | DEC | 4 | 2 |
| `EZALQ` | Indicator: Factor Non-Recurr. Payt Acc. to Contrib. Months? | EZALQ | — | CHAR | 1 | 0 |
| `ALKUM` | Perform Alternative Cumulation? (Feature DZV03) | ALKUM | — | CHAR | 1 | 0 |
| `FBALQ` | Indicator: Factor Dummy Gross Amount Mid-Month? | FBALQ | — | CHAR | 1 | 0 |
| `UMLA3` | Contribution Percentage (Standard Employee Contrib. Amt) | UMLA3 | — | DEC | 4 | 2 |
| `SANIE` | SP: Reorganization Amount (Public Sector Germany) | SANIE | — | DEC | 4 | 2 |
| `GBAT3` | BAT I Threshold for Voluntary Insurance | P01P_ZV_GBAT3 | — | CURR | 9 | 2 |
| `GBAT4` | BAT I Threshold for Voluntary Insurance in Contrib. Month | P01P_ZV_GBAT4 | — | CURR | 9 | 2 |
| `VTMOD` | Contract Model | P01_VTMOD | T5DR3 | CHAR | 4 | 0 |
| `VTMOD_ZUS` | Contract Model | P01_VTMOD | T5DR3 | CHAR | 4 | 0 |
| `VTMOD_AN` | Contract Model | P01_VTMOD | T5DR3 | CHAR | 4 | 0 |
| `AGZL_101` | AVmG: Do Not Add ER Supplementary Benefits to Tot. Gross Amt | P01P_ZV_AGZL_101 | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5DR3` | `VTMOD`, `VTMOD_ZUS`, `VTMOD_AN` |
