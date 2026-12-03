# T5M7N — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5M7N.

- **字段总数**: 28
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PENSTYP` | Pension Categories | NUMC | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PENSTYP` | Pension Categories | NUMC | 2 | 0 | — | P09_PTYPE |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `AMP` | Is this an AMP pension? | CHAR | 1 | 0 | — | P09_AMP |
|  | `AMP_INST` | Union Agreement Key <Overenskomstkode> | CHAR | 5 | 0 | — | P09_AMPINS |
|  | `T5M7N_WER` | Employer Wage Type | CHAR | 4 | 0 | T512W | P09_LGER |
|  | `T5M7N_WEE` | Employee Wage Type | CHAR | 4 | 0 | T512W | P09_LGEE |
|  | `POLICENR` | Insurance Policy Number | CHAR | 15 | 0 | — | POLNR |
|  | `GRUNDLAGE` | Wage Type | CHAR | 4 | 0 | T512Z | LGART |
|  | `ABGPENSALL` | Is employer contribution permitted? | CHAR | 1 | 0 | — | P09_ALLOWP |
|  | `KAPITALABG` | Capital (X) or Taxable Pension? | CHAR | 1 | 0 | — | P09_KAPIT |
|  | `PENSRZ_ABG` | Insurance return payment (X) or not ( ) | CHAR | 1 | 0 | — | P09_ABZUG |
|  | `PROZ_ABG` | Payroll percentage rate | DEC | 5 | 2 | — | P09_BRGPROZS |
|  | `BETRAG_ABG` | Amount | CURR | 9 | 2 | — | BETRG |
|  | `BETRG_ABGW` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `ABNPENSALL` | Display if permitted to enter employee contribution | CHAR | 1 | 0 | — | P09_ALLOWA |
|  | `KAPITALABN` | Capital (X) or Taxable Pension? | CHAR | 1 | 0 | — | P09_KAPIT |
|  | `PENSRZ_ABN` | Insurance return payment (X) or not ( ) | CHAR | 1 | 0 | — | P09_ABZUG |
|  | `PROZ_ABN` | Payroll percentage rate | DEC | 5 | 2 | — | P09_BRGPROZS |
|  | `BETRAG_ABN` | Amount | CURR | 9 | 2 | — | BETRG |
|  | `BETRG_ABNW` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `BMODT` | Payee key for bank transfers | CHAR | 8 | 0 | — | EMFSL |
|  | `INST` | Pension institutions | CHAR | 2 | 0 | T5M8O | P09_INST |
|  | `PENPR` | Processing Type for Danish Pension Processing | CHAR | 1 | 0 | — | P09_PENPR |
|  | `AFTLN` | Agreement Number <Aftalenummer> | CHAR | 8 | 0 | — | P09_AFTNR |
|  | `PADWT` | Additional Wage Type With Information Relevant to Pensions | CHAR | 4 | 0 | T512W | P09_PADWT |
|  | `PBSWT` | PBS wage type                                         (DK) | CHAR | 4 | 0 | — | P09_PBSWT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T512W` | `T5M7N_WER`, `T5M7N_WEE`, `PADWT` |
| `TCURC` | `BETRG_ABGW`, `BETRG_ABNW` |
| `T000` | `MANDT` |
| `T512Z` | `GRUNDLAGE` |
| `T5M8O` | `INST` |
