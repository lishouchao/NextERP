# T5M7N — SAP ECC 表结构

- **字段总数**: 28
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PENSTYP` | Pension Categories | P09_PTYPE | — | NUMC | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `AMP` | Is this an AMP pension? | P09_AMP | — | CHAR | 1 | 0 |
| `AMP_INST` | Union Agreement Key <Overenskomstkode> | P09_AMPINS | — | CHAR | 5 | 0 |
| `T5M7N_WER` | Employer Wage Type | P09_LGER | T512W | CHAR | 4 | 0 |
| `T5M7N_WEE` | Employee Wage Type | P09_LGEE | T512W | CHAR | 4 | 0 |
| `POLICENR` | Insurance Policy Number | POLNR | — | CHAR | 15 | 0 |
| `GRUNDLAGE` | Wage Type | LGART | T512Z | CHAR | 4 | 0 |
| `ABGPENSALL` | Is employer contribution permitted? | P09_ALLOWP | — | CHAR | 1 | 0 |
| `KAPITALABG` | Capital (X) or Taxable Pension? | P09_KAPIT | — | CHAR | 1 | 0 |
| `PENSRZ_ABG` | Insurance return payment (X) or not ( ) | P09_ABZUG | — | CHAR | 1 | 0 |
| `PROZ_ABG` | Payroll percentage rate | P09_BRGPROZS | — | DEC | 5 | 2 |
| `BETRAG_ABG` | Amount | BETRG | — | CURR | 9 | 2 |
| `BETRG_ABGW` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `ABNPENSALL` | Display if permitted to enter employee contribution | P09_ALLOWA | — | CHAR | 1 | 0 |
| `KAPITALABN` | Capital (X) or Taxable Pension? | P09_KAPIT | — | CHAR | 1 | 0 |
| `PENSRZ_ABN` | Insurance return payment (X) or not ( ) | P09_ABZUG | — | CHAR | 1 | 0 |
| `PROZ_ABN` | Payroll percentage rate | P09_BRGPROZS | — | DEC | 5 | 2 |
| `BETRAG_ABN` | Amount | BETRG | — | CURR | 9 | 2 |
| `BETRG_ABNW` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `BMODT` | Payee key for bank transfers | EMFSL | — | CHAR | 8 | 0 |
| `INST` | Pension institutions | P09_INST | T5M8O | CHAR | 2 | 0 |
| `PENPR` | Processing Type for Danish Pension Processing | P09_PENPR | — | CHAR | 1 | 0 |
| `AFTLN` | Agreement Number <Aftalenummer> | P09_AFTNR | — | CHAR | 8 | 0 |
| `PADWT` | Additional Wage Type With Information Relevant to Pensions | P09_PADWT | T512W | CHAR | 4 | 0 |
| `PBSWT` | PBS wage type (DK) | P09_PBSWT | — | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T512W` | `T5M7N_WER`, `T5M7N_WEE`, `PADWT` |
| `TCURC` | `BETRG_ABGW`, `BETRG_ABNW` |
| `T000` | `MANDT` |
| `T512Z` | `GRUNDLAGE` |
| `T5M8O` | `INST` |
