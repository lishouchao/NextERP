# T5D5C — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5C.

- **字段总数**: 24
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CAKEY` | Payroll Key | NUMC | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `CAKEY` | Payroll Key | NUMC | 2 | 0 | — | VCAKY |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `UMLA1` | Contribution Percentage (Standard Employer Contrib. Amount) | DEC | 4 | 2 | — | UMLA1 |
|  | `UMLA2` | Contribution Percentage for Additional Contribution Amount | DEC | 4 | 2 | — | UMLA2 |
|  | `UMLAS` | Percentage (Special Payment) | DEC | 4 | 2 | — | UMLAS |
|  | `GBAT1` | Limit for Additional Contributions for Compulsory Insurance | CURR | 9 | 2 | — | GBAT1 |
|  | `GBAT2` | Limit for Additional Contribution in Contribution Month | CURR | 9 | 2 | — | GBAT2 |
|  | `GB111` | Supplementary Pension Assessment Threshold | CURR | 9 | 2 | — | GB111 |
|  | `GB112` | Supp. Pension Assessment Threshold in Payment Month | CURR | 9 | 2 | — | GB112 |
|  | `ABRVF` | Payroll Procedure | CHAR | 2 | 0 | — | ABRVF |
|  | `VSVPR` | Percentage for Additional SI Amount | DEC | 4 | 2 | — | VSVPR |
|  | `EZALQ` | Indicator: Factor Non-Recurr. Payt Acc. to Contrib. Months? | CHAR | 1 | 0 | — | EZALQ |
|  | `ALKUM` | Perform Alternative Cumulation? (Feature DZV03) | CHAR | 1 | 0 | — | ALKUM |
|  | `FBALQ` | Indicator: Factor Dummy Gross Amount Mid-Month? | CHAR | 1 | 0 | — | FBALQ |
|  | `UMLA3` | Contribution Percentage (Standard Employee Contrib. Amt) | DEC | 4 | 2 | — | UMLA3 |
|  | `SANIE` | SP: Reorganization Amount (Public Sector Germany) | DEC | 4 | 2 | — | SANIE |
|  | `GBAT3` | BAT I Threshold for Voluntary Insurance | CURR | 9 | 2 | — | P01P_ZV_GBAT3 |
|  | `GBAT4` | BAT I Threshold for Voluntary Insurance in Contrib. Month | CURR | 9 | 2 | — | P01P_ZV_GBAT4 |
|  | `VTMOD` | Contract Model | CHAR | 4 | 0 | T5DR3 | P01_VTMOD |
|  | `VTMOD_ZUS` | Contract Model | CHAR | 4 | 0 | T5DR3 | P01_VTMOD |
|  | `VTMOD_AN` | Contract Model | CHAR | 4 | 0 | T5DR3 | P01_VTMOD |
|  | `AGZL_101` | AVmG: Do Not Add ER Supplementary Benefits to Tot. Gross Amt | CHAR | 1 | 0 | — | P01P_ZV_AGZL_101 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5DR3` | `VTMOD`, `VTMOD_ZUS`, `VTMOD_AN` |
