# T5D1K — SAP ECC 表结构

- **字段总数**: 26
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | KVSCH | T5D11 | CHAR | 8 | 0 |
| `KVGES` | HI Fund Branch Office | KVGST | — | CHAR | 6 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `TXT01` | Short text for branch office | TXTGS | — | CHAR | 20 | 0 |
| `KVPSK` | Payee Fund for Reporting | KVPSK | — | CHAR | 1 | 0 |
| `KZART` | Health Insurance Fund Category | KZART | T515A | CHAR | 2 | 0 |
| `TXT02` | Fund description | TXTKR | — | CHAR | 25 | 0 |
| `TXT03` | Fund description | TXTKR | — | CHAR | 25 | 0 |
| `TXT04` | House number and street | STRAS | — | CHAR | 30 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01 | — | CHAR | 25 | 0 |
| `TELNR` | Telephone Number | TELNR | — | CHAR | 14 | 0 |
| `BTRNR` | Company Number | BTRNR | — | CHAR | 8 | 0 |
| `BANKS` | Bank country key | BANKS | T005 | CHAR | 3 | 0 |
| `BLZZS` | Bank number | BANKL | — | CHAR | 15 | 0 |
| `KNRZS` | Account Number of Health Insurance Fund | KNRZS | — | CHAR | 10 | 0 |
| `KVBFE` | HI Contribution Deduction Voluntarily Reduced | KVBFE | — | CHAR | 1 | 0 |
| `KVBFR` | HI Contribution Deduction for Voluntarily Insured Person | KVBFR | — | CHAR | 1 | 0 |
| `WOKNZ` | West/East Indicator | WOKNZ | — | CHAR | 1 | 0 |
| `PVBFR` | CI Contribution Deductions for Voluntarily Insured Person | P011_PVBFR | — | CHAR | 1 | 0 |
| `PVBFE` | CI Contrib. Deductions for Voluntarily Reduced Ins. Persons | PVBFE | — | CHAR | 1 | 0 |
| `GSTYP` | Locked Branch Office | P01_GSTYP | — | CHAR | 1 | 0 |
| `ZLSCH` | Payment method | P01_ZLSCH | T042Z | CHAR | 1 | 0 |
| `IBAN` | IBAN (International Bank Account Number) | IBAN | — | CHAR | 34 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `BANKS` |
| `T042Z` | `ZLSCH` |
| `T515A` | `KZART` |
| `T5D11` | `KVSCH` |
