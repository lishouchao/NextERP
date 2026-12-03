# T5D1K — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1K.

- **字段总数**: 27
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 |
| 3 | `KVGES` | HI Fund Branch Office | CHAR | 6 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 | 0 | T5D11 | KVSCH |
| 🔑 | `KVGES` | HI Fund Branch Office | CHAR | 6 | 0 | — | KVGST |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `TXT01` | Short text for branch office | CHAR | 20 | 0 | — | TXTGS |
|  | `KVPSK` | Payee Fund for Reporting | CHAR | 1 | 0 | — | KVPSK |
|  | `KZART` | Health Insurance Fund Category | CHAR | 2 | 0 | T515A | KZART |
|  | `TXT02` | Fund description | CHAR | 25 | 0 | — | TXTKR |
|  | `TXT03` | Fund description | CHAR | 25 | 0 | — | TXTKR |
|  | `TXT04` | Street and House Number | CHAR | 30 | 0 | — | STRAS |
|  | `PSTLZ` | Postal Code | CHAR | 10 | 0 | — | PSTLZ |
|  | `ORT01` | City | CHAR | 25 | 0 | — | ORT01 |
|  | `TELNR` | Telephone number (Long form) | CHAR | 30 | 0 | — | TELNR_EXT |
|  | `BTRNR` | Company Number | CHAR | 8 | 0 | — | BTRNR |
|  | `BANKS` | Country/Region Key of Bank | CHAR | 3 | 0 | T005 | BANKS |
|  | `BLZZS` | Bank Number | CHAR | 15 | 0 | — | BANKL |
|  | `KNRZS` | Account Number of Health Insurance Fund | CHAR | 10 | 0 | — | KNRZS |
|  | `KVBFE` | HI Contribution Deduction Voluntarily Reduced | CHAR | 1 | 0 | — | KVBFE |
|  | `KVBFR` | HI Contribution Deduction for Voluntarily Insured Person | CHAR | 1 | 0 | — | KVBFR |
|  | `WOKNZ` | West/East Indicator | CHAR | 1 | 0 | — | WOKNZ |
|  | `PVBFR` | CI Contribution Deductions for Voluntarily Insured Person | CHAR | 1 | 0 | — | P011_PVBFR |
|  | `PVBFE` | CI Contrib. Deductions for Voluntarily Reduced Ins. Persons | CHAR | 1 | 0 | — | PVBFE |
|  | `GSTYP` | Locked Branch Office | CHAR | 1 | 0 | — | P01_GSTYP |
|  | `ZLSCH` | Payment method | CHAR | 1 | 0 | T042Z | P01_ZLSCH |
|  | `IBAN` | IBAN (International Bank Account Number) | CHAR | 34 | 0 | — | IBAN |
|  | `LFDNR` | Account Data Key | NUMC | 4 | 0 | T5D1KK | P01_KDLFD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `BANKS` |
| `T042Z` | `ZLSCH` |
| `T515A` | `KZART` |
| `T5D11` | `KVSCH` |
| `T5D1KK` | `LFDNR` |
